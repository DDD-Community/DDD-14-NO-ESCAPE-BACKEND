package com.native2.unknown.external.claude;

import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import java.util.List;
import java.util.function.Supplier;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.session.CreateSessionRequest;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Component;

/**
 * Claude API 호출 클라이언트
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ClaudeClient {

    private static final String REFUSAL = "refusal";

    private final ChatClient chatClient;
    private final SessionService sessionService;

    /**
     * system 은 캐시하는 앞부분(공통 지시문 + 작품 블록), protagonist 는 유저마다 다른 뒷부분(주인공 블록)
     */
    public String ask(String conversationId, String system, String protagonist, String userMessage,
                      Supplier<List<Message>> history) {
        if (sessionService.getActiveMessages(conversationId).isEmpty()) {
            rollback(conversationId, history.get());
        }

        List<Message> before = List.copyOf(sessionService.getActiveMessages(conversationId));

        ChatResponse response;
        try {
            response = chatClient.prompt()
                .system(system)
                .messages(new SystemMessage(protagonist))
                .user(userMessage)
                .advisors(SessionAdvisors.session(conversationId))
                .call()
                .chatResponse();
        } catch (RuntimeException e) {
            rollback(conversationId, before);
            log.error("Claude API call failed", e);
            throw new BusinessException(ErrorCode.AI_API_ERROR);
        }

        if (response == null || response.getResult() == null) {
            rollback(conversationId, before);
            throw new BusinessException(ErrorCode.AI_EMPTY_RESPONSE);
        }

        log.info("Claude usage: {}", response.getMetadata().getUsage());

        // 답을 거절할때
        if (REFUSAL.equalsIgnoreCase(response.getResult().getMetadata().getFinishReason())) {
            rollback(conversationId, before);
            throw new BusinessException(ErrorCode.AI_REFUSED);
        }

        String text = response.getResult().getOutput().getText();

        if (text == null || text.isBlank()) {
            rollback(conversationId, before);
            throw new BusinessException(ErrorCode.AI_EMPTY_RESPONSE);
        }

        stripThinking(conversationId);
        return text;
    }

    //기억에 남은 AI 답에서 thinking 블록을 빼고 글만 남김
    private void stripThinking(String conversationId) {
        List<Message> textOnly = sessionService.getActiveMessages(conversationId).stream()
            .map(message -> message instanceof AssistantMessage assistant
                ? new AssistantMessage(assistant.getText())
                : message)
            .toList();
        rollback(conversationId, textOnly);
    }

    // 기억 전 상태로 백업
    private void rollback(String conversationId, List<Message> before) {
        sessionService.delete(conversationId);
        if (!before.isEmpty()) {
            sessionService.findOrCreate(CreateSessionRequest.builder().id(conversationId).build());
            before.forEach(message -> sessionService.appendMessage(conversationId, message));
        }
    }
}

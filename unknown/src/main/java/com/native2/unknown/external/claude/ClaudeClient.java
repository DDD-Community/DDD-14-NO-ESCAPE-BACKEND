package com.native2.unknown.external.claude;

import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.model.ChatResponse;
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
    private final ChatMemory chatMemory;

    public String ask(String conversationId, String system, String userMessage) {
        List<Message> before = List.copyOf(chatMemory.get(conversationId));

        ChatResponse response;
        try {
            response = chatClient.prompt()
                .system(system)
                .user(userMessage)
                .advisors(advisor -> advisor.param(ChatMemory.CONVERSATION_ID, conversationId))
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
        return text;
    }

    // 기억 전 상태로 백업
    private void rollback(String conversationId, List<Message> before) {
        chatMemory.clear(conversationId);
        if (!before.isEmpty()) {
            chatMemory.add(conversationId, before);
        }
    }
}

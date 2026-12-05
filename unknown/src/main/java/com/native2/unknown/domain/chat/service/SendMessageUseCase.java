package com.native2.unknown.domain.chat.service;

import com.native2.unknown.domain.chat.dto.request.SendMessageRequest;
import com.native2.unknown.domain.chat.dto.response.SendMessageResponse;
import com.native2.unknown.domain.chat.entity.ChatRoom;
import com.native2.unknown.domain.chat.entity.Message;
import com.native2.unknown.domain.chat.entity.MessageRole;
import com.native2.unknown.domain.chat.prompt.StoryPromptBuilder;
import com.native2.unknown.domain.chat.repository.ChatRoomRepository;
import com.native2.unknown.domain.chat.repository.MessageRepository;
import com.native2.unknown.domain.story.entity.Story;
import com.native2.unknown.domain.story.repository.StoryRepository;
import com.native2.unknown.domain.user.entity.User;
import com.native2.unknown.domain.user.repository.UserRepository;
import com.native2.unknown.domain.wallet.entity.CoinWallet;
import com.native2.unknown.domain.wallet.repository.CoinWalletRepository;
import com.native2.unknown.external.claude.ClaudeClient;
import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SendMessageUseCase {

    private static final Pattern NARRATION = Pattern.compile("^\\*+(.+?)\\*+$");
    private static final int MESSAGE_COST = 1;

    private final UserRepository userRepository;
    private final StoryRepository storyRepository;
    private final ChatRoomRepository chatRoomRepository;
    private final MessageRepository messageRepository;
    private final StoryPromptBuilder promptBuilder;
    private final ClaudeClient claudeClient;
    private final CoinWalletRepository coinWalletRepository;

    public SendMessageResponse execute(Long userId, Long storyId, SendMessageRequest request) {

        User user = userRepository.findById(userId)
            .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        if (user.getName() == null) {
            throw new BusinessException(ErrorCode.PROFILE_NOT_COMPLETED);
        }
        Story story = storyRepository.findById(storyId)
            .orElseThrow(() -> new BusinessException(ErrorCode.STORY_NOT_FOUND));
        CoinWallet coin = coinWalletRepository.findById(userId)
            .orElseThrow(() -> new BusinessException(ErrorCode.INSUFFICIENT_COIN));

        if (coin.getBalance() < MESSAGE_COST) {
            throw new BusinessException(ErrorCode.INSUFFICIENT_COIN);
        }

        // key : 유저 + 작품
        String conversationId = userId + ":" + storyId;

        String answer = claudeClient.ask(conversationId,
            promptBuilder.buildSystem(story, user.getName(), user.getGender()),
            request.getMessage(),
            () -> loadRecentHistory(userId, storyId));

        ChatRoom chatRoom = chatRoomRepository.findByUserIdAndStoryId(userId, storyId)
            .orElseGet(() -> chatRoomRepository.save(ChatRoom.builder().user(user).story(story).build()));

        // 유저 메시지와 AI 답은 한 번에 저장한다 (둘 중 하나만 저장되지 않게)
        List<Message> saved = messageRepository.saveAll(List.of(
            Message.builder()
                .chatRoom(chatRoom)
                .role(MessageRole.USER)
                .content(request.getMessage())
                .build(),
            Message.builder()
                .chatRoom(chatRoom)
                .role(MessageRole.ASSISTANT)
                .content(answer)
                .build()));

        coin.use(MESSAGE_COST);
        coinWalletRepository.save(coin);

        return parse(saved.getLast().getId(), answer, coin.getBalance());
    }

    // 답 파싱
    private SendMessageResponse parse(Long messageId, String answer, int coin) {
        List<String> rows = answer.lines()
            .map(String::strip)
            .filter(row -> !row.isEmpty())
            .toList();

        Matcher narration = NARRATION.matcher(rows.getFirst());
        if (narration.matches()) {
            return SendMessageResponse.from(messageId, narration.group(1).strip(),
                List.copyOf(rows.subList(1, rows.size())), coin);
        }
        return SendMessageResponse.from(messageId, null, rows, coin);
    }

    // 대화 기억이 비어 있을 때(만료, 서버 재시작) 다시 채울 DB 최근 20턴
    private List<org.springframework.ai.chat.messages.Message> loadRecentHistory(Long userId, Long storyId) {
        return messageRepository.findTop40ByChatRoomUserIdAndChatRoomStoryIdOrderByIdDesc(userId, storyId)
            .reversed()   // 최신 순으로 꺼낸 걸 오래된 순으로
            .stream()
            .<org.springframework.ai.chat.messages.Message>map(message -> message.getRole() == MessageRole.USER
                ? new UserMessage(message.getContent())
                : new AssistantMessage(message.getContent()))
            .toList();
    }
}

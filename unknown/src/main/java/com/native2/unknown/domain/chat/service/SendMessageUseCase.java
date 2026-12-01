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
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SendMessageUseCase {

    private static final Pattern NARRATION = Pattern.compile("^\\*+(.+?)\\*+$");

    // 메시지 한 번에 드는 코인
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
            request.getMessage());

        ChatRoom chatRoom = chatRoomRepository.findByUserIdAndStoryId(userId, storyId)
            .orElseGet(() -> chatRoomRepository.save(ChatRoom.builder().user(user).story(story).build()));

        messageRepository.save(Message.builder()
            .chatRoom(chatRoom)
            .role(MessageRole.USER)
            .content(request.getMessage())
            .build());
        messageRepository.save(Message.builder()
            .chatRoom(chatRoom)
            .role(MessageRole.ASSISTANT)
            .content(answer)
            .build());

        coin.use(MESSAGE_COST);
        coinWalletRepository.save(coin);

        return parse(answer, coin.getBalance());
    }

    // 답 파싱
    private SendMessageResponse parse(String answer, int coin) {
        List<String> rows = answer.lines()
            .map(String::strip)
            .filter(row -> !row.isEmpty())
            .toList();

        Matcher narration = NARRATION.matcher(rows.getFirst());
        if (narration.matches()) {
            return SendMessageResponse.from(narration.group(1).strip(),
                List.copyOf(rows.subList(1, rows.size())), coin);
        }
        return SendMessageResponse.from(null, rows, coin);
    }
}

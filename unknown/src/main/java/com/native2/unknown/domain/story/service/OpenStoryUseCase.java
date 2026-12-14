package com.native2.unknown.domain.story.service;

import com.native2.unknown.domain.chat.dto.response.MessageResponse;
import com.native2.unknown.domain.chat.entity.MessageRole;
import com.native2.unknown.domain.chat.repository.MessageRepository;
import com.native2.unknown.domain.story.dto.response.OpenStoryResponse;
import com.native2.unknown.domain.story.entity.Story;
import com.native2.unknown.domain.story.repository.StoryRepository;
import com.native2.unknown.domain.user.entity.User;
import com.native2.unknown.domain.user.repository.UserRepository;
import com.native2.unknown.domain.wallet.entity.CoinWallet;
import com.native2.unknown.domain.wallet.repository.CoinWalletRepository;
import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OpenStoryUseCase {

    private static final Pattern NARRATION = Pattern.compile("\\*+([^*]+?)\\*+");
    private static final String NAME_PLACEHOLDER = "{이름}";

    private final StoryRepository storyRepository;
    private final UserRepository userRepository;
    private final CoinWalletRepository coinWalletRepository;
    private final MessageRepository messageRepository;

    public OpenStoryResponse execute(Long userId, Long storyId) {

        Story story = storyRepository.findById(storyId)
            .orElseThrow(() -> new BusinessException(ErrorCode.STORY_NOT_FOUND));

        String username = "유저";
        int coin = 0;
        List<MessageResponse> messages = List.of();

        if (userId != null) {

            User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
            CoinWallet wallet = coinWalletRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.WALLET_NOT_FOUND));

            if (user.getName() == null) {
                throw new BusinessException(ErrorCode.PROFILE_NOT_COMPLETED);
            }

            username = user.getName();
            coin = wallet.getBalance();

            messages = messageRepository.findAllByChatRoomUserIdAndChatRoomStoryIdOrderByIdAsc(userId, storyId)
                .stream()
                .map(message -> parse(message.getId(), message.getRole(), message.getContent()))
                .toList();
        }

        String name = username;
        return OpenStoryResponse.from(
            story.getTitle(),
            coin,
            story.getOpeningNarration(),
            story.getOpeningLines().stream()
                .map(line -> line.replace(NAME_PLACEHOLDER, name))
                .toList(),
            story.getOpeningChoices(),
            messages);
    }

    // 메시지 파싱: 줄 어디에 있든 *...* 는 나레이션, 남은 글은 대사 (유저는 "ㅇㅇ*무표정*" 처럼 한 줄에 섞어 쓴다)
    private MessageResponse parse(Long messageId, MessageRole role, String content) {
        List<String> narrations = new ArrayList<>();
        List<String> rows = new ArrayList<>();

        content.lines().forEach(line -> {
            Matcher matcher = NARRATION.matcher(line);
            while (matcher.find()) {
                narrations.add(matcher.group(1).strip());
            }
            String row = matcher.replaceAll(" ").replaceAll("\\s{2,}", " ").strip();
            if (!row.isEmpty()) {
                rows.add(row);
            }
        });

        String narration = narrations.isEmpty() ? null : String.join(" ", narrations);
        return MessageResponse.from(messageId, role, narration, List.copyOf(rows));
    }
}

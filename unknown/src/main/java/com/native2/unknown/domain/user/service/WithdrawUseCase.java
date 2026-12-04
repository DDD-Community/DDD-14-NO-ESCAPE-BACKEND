package com.native2.unknown.domain.user.service;

import com.native2.unknown.domain.auth.repository.LoginSessionRepository;
import com.native2.unknown.domain.chat.repository.ChatRoomRepository;
import com.native2.unknown.domain.chat.repository.MessageRepository;
import com.native2.unknown.domain.report.repository.ReportRepository;
import com.native2.unknown.domain.story.entity.Story;
import com.native2.unknown.domain.story.repository.StoryRepository;
import com.native2.unknown.domain.user.repository.UserRepository;
import com.native2.unknown.domain.wallet.repository.CoinWalletRepository;
import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.session.SessionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 회원 탈퇴
 * 사용자의 모든 데이터를 바로 삭제 (신고 → 메시지 → 채팅방 → 코인 지갑 → 사용자)
 */
@Service
@RequiredArgsConstructor
public class WithdrawUseCase {

    private final UserRepository userRepository;
    private final CoinWalletRepository coinWalletRepository;
    private final ChatRoomRepository chatRoomRepository;
    private final MessageRepository messageRepository;
    private final ReportRepository reportRepository;
    private final StoryRepository storyRepository;
    private final LoginSessionRepository loginSessionRepository;
    private final SessionService sessionService;

    @Transactional
    public void execute(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED);
        }

        reportRepository.deleteAllByUserId(userId);
        messageRepository.deleteAllByUserId(userId);
        chatRoomRepository.deleteAllByUserId(userId);
        coinWalletRepository.deleteAllByUserId(userId);
        userRepository.deleteAllByUserId(userId);

        // AI 대화 기억 (conversationId = userId:storyId)
        storyRepository.findAll().stream()
                .map(Story::getId)
                .forEach(storyId -> sessionService.delete(userId + ":" + storyId));

        loginSessionRepository.delete(userId);
    }
}

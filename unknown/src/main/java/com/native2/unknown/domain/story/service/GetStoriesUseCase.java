package com.native2.unknown.domain.story.service;

import com.native2.unknown.domain.story.dto.response.StoryHomeResponse;
import com.native2.unknown.domain.story.dto.response.StoryListResponse;
import com.native2.unknown.domain.story.repository.StoryRepository;
import com.native2.unknown.domain.wallet.entity.CoinWallet;
import com.native2.unknown.domain.wallet.repository.CoinWalletRepository;
import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * 홈 작품 목록 (팀이 정한 고정 순서, 게스트도 조회 가능)
 */
@Service
@RequiredArgsConstructor
public class GetStoriesUseCase {

    private final StoryRepository storyRepository;
    private final CoinWalletRepository coinWalletRepository;

    // 표지 이미지 주소 앞부분 (R2 공개 URL)
    @Value("${image.base-url}")
    private String imageBaseUrl;

    public StoryHomeResponse execute(Long userId) {

        // 게스트면 0, 로그인했으면 지갑 잔액
        int coin = 0;
        if (userId != null) {
            CoinWallet wallet = coinWalletRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.WALLET_NOT_FOUND));
            coin = wallet.getBalance();
        }

        List<StoryListResponse> stories = storyRepository.findAllByOrderByDisplayOrderAsc().stream()
            .map(story -> StoryListResponse.from(
                story.getId(), story.getTitle(), story.getIntro(),
                imageBaseUrl + "/" + story.getCoverImage()))
            .toList();

        return StoryHomeResponse.from(coin, stories);
    }
}

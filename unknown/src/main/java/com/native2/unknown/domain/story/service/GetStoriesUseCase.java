package com.native2.unknown.domain.story.service;

import com.native2.unknown.domain.story.dto.response.StoryHomeResponse;
import com.native2.unknown.domain.story.dto.response.StoryListResponse;
import com.native2.unknown.domain.story.repository.StoryRepository;
import com.native2.unknown.domain.wallet.entity.CoinWallet;
import com.native2.unknown.domain.wallet.repository.CoinWalletRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * 홈 작품 목록 (팀이 정한 고정 순서, 게스트도 조회 가능)
 */
@Slf4j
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
        // 지갑이 없으면 (가입 시 함께 생성되므로 데이터 이상) 작품 목록은 보여주고 코인만 null
        Integer coin = 0;
        if (userId != null) {
            coin = coinWalletRepository.findById(userId)
                .map(CoinWallet::getBalance)
                .orElse(null);
            if (coin == null) {
                log.warn("코인 지갑 없음 userId={}", userId);
            }
        }

        List<StoryListResponse> stories = storyRepository.findAllByOrderByDisplayOrderAsc().stream()
            .map(story -> StoryListResponse.from(
                story.getId(), story.getTitle(), story.getIntro(),
                imageBaseUrl + "/" + story.getCoverImage()))
            .toList();

        return StoryHomeResponse.from(coin, stories);
    }
}

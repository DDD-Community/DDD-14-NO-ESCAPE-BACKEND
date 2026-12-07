package com.native2.unknown.domain.story.dto.response;

import java.util.List;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

/**
 * 홈 화면 (보유 코인 + 작품 목록)
 */
@Getter
@Builder(access = AccessLevel.PRIVATE)
public class StoryHomeResponse {

    // 지갑 조회 실패 시 null (클라이언트에서 ? 등으로 표시)
    private final Integer coin;

    private final List<StoryListResponse> stories;

    public static StoryHomeResponse from(Integer coin, List<StoryListResponse> stories) {
        return StoryHomeResponse.builder()
            .coin(coin)
            .stories(stories)
            .build();
    }
}

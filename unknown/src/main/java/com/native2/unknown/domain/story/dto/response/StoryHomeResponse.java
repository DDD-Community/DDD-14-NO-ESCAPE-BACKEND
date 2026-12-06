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

    private final int coin;

    private final List<StoryListResponse> stories;

    public static StoryHomeResponse from(int coin, List<StoryListResponse> stories) {
        return StoryHomeResponse.builder()
            .coin(coin)
            .stories(stories)
            .build();
    }
}

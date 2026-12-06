package com.native2.unknown.domain.story.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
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

    @Schema(description = "보유 코인 (게스트면 0)", example = "27")
    private final int coin;

    @Schema(description = "작품 목록 (홈 노출 순서)")
    private final List<StoryListResponse> stories;

    public static StoryHomeResponse from(int coin, List<StoryListResponse> stories) {
        return StoryHomeResponse.builder()
            .coin(coin)
            .stories(stories)
            .build();
    }
}

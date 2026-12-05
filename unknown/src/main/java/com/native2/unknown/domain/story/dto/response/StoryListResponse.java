package com.native2.unknown.domain.story.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

/**
 * 홈 작품 카드 하나
 */
@Getter
@Builder(access = AccessLevel.PRIVATE)
public class StoryListResponse {

    @Schema(description = "작품 id", example = "1")
    private final Long id;

    @Schema(description = "제목", example = "403호")
    private final String title;

    @Schema(description = "한 줄 소개", example = "비어 있다던 옆집에서 매일 새벽 3시, 노크 소리가 나요.")
    private final String intro;

    @Schema(description = "표지 이미지 URL", example = "https://pub-9532daed430f4935b59ee4d76448c18a.r2.dev/w01_403.png")
    private final String coverImage;

    public static StoryListResponse from(Long id, String title, String intro, String coverImage) {
        return StoryListResponse.builder()
            .id(id)
            .title(title)
            .intro(intro)
            .coverImage(coverImage)
            .build();
    }
}

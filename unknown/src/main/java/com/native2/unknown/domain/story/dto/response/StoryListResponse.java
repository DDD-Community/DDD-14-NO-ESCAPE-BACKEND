package com.native2.unknown.domain.story.dto.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

/**
 * 홈 작품 카드 하나
 */
@Getter
@Builder(access = AccessLevel.PRIVATE)
public class StoryListResponse {

    private final Long id;

    private final String title;

    private final String intro;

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

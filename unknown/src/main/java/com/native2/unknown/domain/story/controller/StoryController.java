package com.native2.unknown.domain.story.controller;

import com.native2.unknown.domain.story.dto.response.OpenStoryResponse;
import com.native2.unknown.domain.story.dto.response.StoryListResponse;
import com.native2.unknown.domain.story.service.GetStoriesUseCase;
import com.native2.unknown.domain.story.service.OpenStoryUseCase;
import com.native2.unknown.global.response.ApiResponse;
import com.native2.unknown.global.security.UserPrincipal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 작품 API
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/stories")
public class StoryController {

    private final OpenStoryUseCase openStoryUseCase;
    private final GetStoriesUseCase getStoriesUseCase;

    @GetMapping
    public ApiResponse<List<StoryListResponse>> getStories() {
        return ApiResponse.success(getStoriesUseCase.execute());
    }

    @GetMapping("/{storyId}")
    public ApiResponse<OpenStoryResponse> openStory(
        @PathVariable Long storyId,
        @AuthenticationPrincipal UserPrincipal principal
    ) {

        Long userId = principal == null ? null : principal.userId();

        return ApiResponse.success(openStoryUseCase.execute(userId, storyId));
    }
}

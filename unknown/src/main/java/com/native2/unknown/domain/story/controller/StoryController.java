package com.native2.unknown.domain.story.controller;

import com.native2.unknown.domain.story.dto.response.OpenStoryResponse;
import com.native2.unknown.domain.story.dto.response.StoryHomeResponse;
import com.native2.unknown.domain.story.service.GetStoriesUseCase;
import com.native2.unknown.domain.story.service.OpenStoryUseCase;
import com.native2.unknown.global.documentation.StoryApiDocumentation;
import com.native2.unknown.global.response.ApiResponse;
import com.native2.unknown.global.security.UserPrincipal;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 작품 API
 */
@Tag(name = "Story", description = "홈 작품 목록, 작품 열기")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/stories")
public class StoryController {

    private final OpenStoryUseCase openStoryUseCase;
    private final GetStoriesUseCase getStoriesUseCase;

    @StoryApiDocumentation.GetStoriesDoc
    @GetMapping
    public ApiResponse<StoryHomeResponse> getStories(@AuthenticationPrincipal UserPrincipal principal) {

        Long userId = principal == null ? null : principal.userId();

        return ApiResponse.success(getStoriesUseCase.execute(userId));
    }

    @StoryApiDocumentation.OpenStoryDoc
    @GetMapping("/{storyId}")
    public ApiResponse<OpenStoryResponse> openStory(
        @Parameter(description = "작품 id", example = "1") @PathVariable Long storyId,
        @AuthenticationPrincipal UserPrincipal principal
    ) {

        Long userId = principal == null ? null : principal.userId();

        return ApiResponse.success(openStoryUseCase.execute(userId, storyId));
    }
}

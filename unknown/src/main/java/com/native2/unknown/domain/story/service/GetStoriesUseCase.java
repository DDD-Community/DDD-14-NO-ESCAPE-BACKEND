package com.native2.unknown.domain.story.service;

import com.native2.unknown.domain.story.dto.response.StoryListResponse;
import com.native2.unknown.domain.story.repository.StoryRepository;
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

    // 표지 이미지 주소 앞부분 (R2 공개 URL)
    @Value("${image.base-url}")
    private String imageBaseUrl;

    public List<StoryListResponse> execute() {
        return storyRepository.findAllByOrderByDisplayOrderAsc().stream()
            .map(story -> StoryListResponse.from(
                story.getId(), story.getTitle(), story.getIntro(),
                imageBaseUrl + "/" + story.getCoverImage()))
            .toList();
    }
}

package com.native2.unknown.domain.story.repository;

import com.native2.unknown.domain.story.entity.Story;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StoryRepository extends JpaRepository<Story, Long> {

    boolean existsByStoryKey(String storyKey);

    /**
     * 홈 노출 순서대로 전체 작품
     */
    List<Story> findAllByOrderByDisplayOrderAsc();
}

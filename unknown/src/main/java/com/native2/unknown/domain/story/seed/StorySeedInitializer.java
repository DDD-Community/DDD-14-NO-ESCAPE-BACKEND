package com.native2.unknown.domain.story.seed;

import com.native2.unknown.domain.story.entity.Story;
import com.native2.unknown.domain.story.repository.StoryRepository;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

/**
 * 서버가 뜰 때 works_5.json 의 작품 중 DB 에 없는 것을 넣는다
 * 이미 있는 작품(story_key 기준)은 건드리지 않는다
 * DB 의 id 는 자동 증가라서 JSON 에 적힌 순서대로 번호가 붙는다 (JSON 은 id 순서대로 적을 것)
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class StorySeedInitializer implements ApplicationRunner {

    private static final String SEED_PATH = "stories/works_5.json";

    private final StoryRepository storyRepository;
    private final JsonMapper jsonMapper;

    @Override
    @Transactional
    public void run(ApplicationArguments args) throws IOException {
        List<StorySeed> seeds;
        try (InputStream input = new ClassPathResource(SEED_PATH).getInputStream()) {
            seeds = jsonMapper.readValue(input, new TypeReference<>() {
            });
        }

        List<Story> newStories = seeds.stream()
            .filter(seed -> !storyRepository.existsByStoryKey(seed.getStoryKey()))
            .map(StorySeed::toEntity)
            .toList();

        storyRepository.saveAll(newStories);
        log.info("Story seed loaded: {} new / {} total", newStories.size(), seeds.size());
    }
}

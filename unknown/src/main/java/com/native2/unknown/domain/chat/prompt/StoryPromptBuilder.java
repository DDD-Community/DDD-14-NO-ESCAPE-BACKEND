package com.native2.unknown.domain.chat.prompt;

import com.native2.unknown.domain.story.entity.Story;
import com.native2.unknown.domain.user.entity.Gender;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.template.st.StTemplateRenderer;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

/**
 * system 프롬프트 조립 (기획서 3절 공통 지시문 + 4절 작품 블록)
 * 공통 지시문은 prompts/common.txt, 작품 블록과 주인공 블록의 뼈대는 prompts/story-system.st 에 있다.
 * 작품 데이터 안의 {이름} 은 유저의 실제 이름으로 바꿔서 넣는다.
 * 그래서 이 프롬프트는 유저마다 내용이 달라지고, 캐시도 같은 유저끼리만 공유된다.
 */
@Component
public class StoryPromptBuilder {

    private static final String COMMON_PROMPT_PATH = "prompts/common.txt";
    private static final String STORY_TEMPLATE_PATH = "prompts/story-system.st";

    /**
     * 작품 데이터 안에서 유저 이름 자리를 나타내는 표시
     */
    private static final String NAME_PLACEHOLDER = "{이름}";

    private final String commonPrompt;
    private final PromptTemplate storyTemplate;

    public StoryPromptBuilder() {
        this.commonPrompt = load(COMMON_PROMPT_PATH);
        // 템플릿 변수는 <변수> 로 쓴다. 작품 데이터의 {이름} 과 겹치지 않게 하기 위해서다
        this.storyTemplate = PromptTemplate.builder()
            .renderer(StTemplateRenderer.builder()
                .startDelimiterToken('<')
                .endDelimiterToken('>')
                .build())
            .template(load(STORY_TEMPLATE_PATH))
            .build();
    }

    /**
     * system 프롬프트 전체: 공통 지시문 + 작품 블록({이름} 은 userName 으로 바뀐다) + 주인공 블록
     */
    public String buildSystem(Story story, String userName, Gender gender) {
        String genderLabel = gender == null ? Gender.UNDISCLOSED.getLabel() : gender.getLabel();

        // 템플릿은 변수에 넣는 값을 다시 해석하지 않으므로, {이름} 은 값에 넣기 전에 바꾼다
        String storyBlock = storyTemplate.render(Map.ofEntries(
            Map.entry("title", fill(story.getTitle(), userName)),
            Map.entry("genre", fill(story.getGenre(), userName)),
            Map.entry("characterName", fill(story.getCharacterName(), userName)),
            Map.entry("characterIdentity", fill(story.getCharacterIdentity(), userName)),
            Map.entry("characterPersonality", fill(story.getCharacterPersonality(), userName)),
            Map.entry("characterAttitude", fill(story.getCharacterAttitude(), userName)),
            Map.entry("speechExamples", fillList(story.getCharacterSpeechExamples(), "- ", userName)),
            Map.entry("taboos", fillList(story.getTaboos(), "- ", userName)),
            Map.entry("openingNarration", fill(story.getOpeningNarration(), userName)),
            Map.entry("openingLines", fillList(story.getOpeningLines(), "", userName)),
            Map.entry("userName", userName),
            Map.entry("gender", genderLabel)));

        return commonPrompt + "\n\n" + storyBlock.strip();
    }

    /**
     * 값 안의 {이름} 을 유저 이름으로 바꾼다 (장르처럼 비어 있을 수 있는 값은 빈 문자열로)
     */
    private String fill(String value, String userName) {
        return value == null ? "" : value.replace(NAME_PLACEHOLDER, userName);
    }

    private String fillList(List<String> values, String prefix, String userName) {
        return values.stream()
            .map(value -> prefix + fill(value, userName))
            .collect(Collectors.joining("\n"));
    }

    private String load(String path) {
        try (InputStream input = new ClassPathResource(path).getInputStream()) {
            return new String(input.readAllBytes(), StandardCharsets.UTF_8).strip();
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to load " + path, e);
        }
    }
}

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
 * system 프롬프트 조립 (기획서 3절 공통 지시문 + 4절 작품 블록 + 주인공 블록)
 * 공통 지시문은 prompts/common.txt, 작품 블록의 뼈대는 prompts/story-system.st 에 있다.
 * 작품 블록 안의 {이름} 은 바꾸지 않고 그대로 둔다. 그래야 공통 지시문 + 작품 블록이 모든 유저에게 똑같아서 캐시를 같이 쓴다.
 * 실제 이름은 주인공 블록에만 넣는다 (기획서 2절).
 */
@Component
public class StoryPromptBuilder {

    private static final String COMMON_PROMPT_PATH = "prompts/common.txt";
    private static final String STORY_TEMPLATE_PATH = "prompts/story-system.st";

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
     * 캐시하는 system: 공통 지시문 + 작품 블록 ({이름} 은 그대로, 유저와 상관없이 작품마다 똑같다)
     */
    public String buildSystem(Story story) {
        String storyBlock = storyTemplate.render(Map.ofEntries(
            Map.entry("title", story.getTitle()),
            Map.entry("genre", story.getGenre()),
            Map.entry("characterName", story.getCharacterName()),
            Map.entry("characterIdentity", story.getCharacterIdentity()),
            Map.entry("characterPersonality", story.getCharacterPersonality()),
            Map.entry("characterAttitude", story.getCharacterAttitude()),
            Map.entry("speechExamples", join(story.getCharacterSpeechExamples(), "- ")),
            Map.entry("taboos", join(story.getTaboos(), "- ")),
            Map.entry("openingNarration", story.getOpeningNarration()),
            Map.entry("openingLines", join(story.getOpeningLines(), ""))));

        return commonPrompt + "\n\n" + storyBlock.strip();
    }

    /**
     * 캐시하지 않는 system: 주인공 블록 (유저마다 다르다)
     */
    public String buildProtagonist(String userName, Gender gender) {
        String genderLabel = gender == null ? Gender.UNDISCLOSED.getLabel() : gender.getLabel();
        return "# 주인공\n"
            + "이름: " + userName + " (위 작품 설정과 첫 장면에 나오는 {이름}은 모두 이 이름이다)\n"
            + "성별: " + genderLabel;
    }

    private String join(List<String> values, String prefix) {
        return values.stream()
            .map(value -> prefix + value)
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

package com.native2.unknown.domain.chat.prompt;

import com.native2.unknown.domain.story.entity.Story;
import com.native2.unknown.domain.user.entity.Gender;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

/**
 * system 프롬프트 조립 (기획서 3절 공통 지시문 + 4절 작품 블록)
 * 작품 블록 안의 {이름} 은 유저의 실제 이름으로 바꿔서 넣는다.
 * 그래서 이 블록은 유저마다 내용이 달라지고, 캐시도 같은 유저끼리만 공유된다.
 */
@Component
public class StoryPromptBuilder {

    private static final String COMMON_PROMPT_PATH = "prompts/common.txt";

    /**
     * 작품 데이터 안에서 유저 이름 자리를 나타내는 표시
     */
    private static final String NAME_PLACEHOLDER = "{이름}";

    private final String commonPrompt;

    public StoryPromptBuilder() {
        try (InputStream input = new ClassPathResource(COMMON_PROMPT_PATH).getInputStream()) {
            this.commonPrompt = new String(input.readAllBytes(), StandardCharsets.UTF_8).strip();
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to load " + COMMON_PROMPT_PATH, e);
        }
    }

    /**
     * system 프롬프트 전체: 공통 지시문 + 작품 블록({이름} 은 userName 으로 바뀐다) + 주인공 블록
     */
    public String buildSystem(Story story, String userName, Gender gender) {
        StringBuilder sb = new StringBuilder(commonPrompt).append("\n\n");
        sb.append("# 작품\n");
        sb.append("제목: ").append(story.getTitle()).append('\n');
        sb.append("장르: ").append(story.getGenre()).append("\n\n");

        sb.append("# 캐릭터\n");
        sb.append("이름: ").append(story.getCharacterName()).append('\n');
        sb.append("정체 (유저에게 바로 밝히지 않음): ").append(story.getCharacterIdentity()).append('\n');
        sb.append("성격: ").append(story.getCharacterPersonality()).append('\n');
        sb.append("주인공을 대하는 태도: ").append(story.getCharacterAttitude()).append('\n');
        sb.append("말투 예시:\n");
        story.getCharacterSpeechExamples().forEach(example -> sb.append("- ").append(example).append('\n'));
        sb.append('\n');

        sb.append("# 이 작품만의 금칙\n");
        story.getTaboos().forEach(taboo -> sb.append("- ").append(taboo).append('\n'));
        sb.append('\n');

        sb.append("# 이미 유저에게 보여 준 첫 장면 (선택지는 앱이 첫 장면에만 보여 준 것. 너의 답에는 선택지를 쓰지 않는다)\n");
        sb.append('*').append(story.getOpeningNarration()).append("*\n");
        story.getOpeningLines().forEach(line -> sb.append(line).append('\n'));

        // 작품 블록의 {이름} 을 실제 이름으로 바꾼 뒤에 주인공 블록을 붙인다 (주인공 블록 안의 {이름} 은 설명 문구라 바꾸면 안 됨)
        String workBlock = sb.toString().strip().replace(NAME_PLACEHOLDER, userName);

        String genderLabel = gender == null ? Gender.UNDISCLOSED.getLabel() : gender.getLabel();
        return workBlock + "\n\n"
            + "# 주인공\n"
            + "이름: " + userName + " (위 작품 설정과 첫 장면에 나오는 " + NAME_PLACEHOLDER + "은 모두 이 이름이다)\n"
            + "성별: " + genderLabel;
    }
}

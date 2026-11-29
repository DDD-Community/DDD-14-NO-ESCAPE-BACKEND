package com.native2.unknown.domain.story.seed;

import com.native2.unknown.domain.story.entity.Story;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * works_5.json 한 항목
 * JSON 칸 이름 = 이 변수 이름, DB 컬럼은 스프링이 snake_case 로 자동 변환
 */
@Getter
@NoArgsConstructor
public class StorySeed {

    private int id;
    private String storyKey;
    private int order;
    private String title;
    private String intro;
    private String genre;
    private String coverImage;
    private String openingNarration;
    private List<String> openingLines;
    private List<String> openingChoices;
    private String characterName;
    private String characterIdentity;
    private String characterPersonality;
    private String characterAttitude;
    private List<String> characterSpeechExamples;
    private List<String> taboos;

    public Story toEntity() {
        return Story.builder()
            .storyKey(storyKey)
            .displayOrder(order)
            .title(title)
            .intro(intro)
            .genre(genre)
            .coverImage(coverImage)
            .openingNarration(openingNarration)
            .openingLines(openingLines)
            .openingChoices(openingChoices)
            .characterName(characterName)
            .characterIdentity(characterIdentity)
            .characterPersonality(characterPersonality)
            .characterAttitude(characterAttitude)
            .characterSpeechExamples(characterSpeechExamples)
            .taboos(taboos)
            .build();
    }
}

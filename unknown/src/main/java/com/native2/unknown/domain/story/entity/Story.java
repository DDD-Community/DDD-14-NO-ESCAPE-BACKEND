package com.native2.unknown.domain.story.entity;

import com.native2.unknown.global.entity.CreatedAtEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.List;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * 스토리 (작품)
 * 원본 데이터는 resources/stories/works_5.json
 */
@Getter
@Entity
@Table(name = "stories")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Story extends CreatedAtEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 작품 데이터의 id (예: w01_403)
     */
    @Column(name = "story_key", nullable = false, unique = true, length = 50)
    private String storyKey;

    /**
     * 홈 화면 노출 순서
     */
    @Column(name = "display_order", nullable = false)
    private int displayOrder;

    /**
     * 타이틀
     */
    @Column(nullable = false, length = 100)
    private String title;

    /**
     * 작품 한 줄 소개
     */
    @Column(length = 255)
    private String intro;

    /**
     * 장르 (AI 에게 분위기를 알려 주는 용도)
     */
    @Column(length = 50)
    private String genre;

    /**
     * 표지 이미지 파일 이름
     */
    @Column(name = "cover_image", length = 255)
    private String coverImage;

    /**
     * 첫 장면 상황 묘사
     */
    @Column(name = "opening_narration", nullable = false, columnDefinition = "TEXT")
    private String openingNarration;

    /**
     * 첫 장면 대사 (말풍선 1-2개)
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "opening_lines", nullable = false)
    private List<String> openingLines;

    /**
     * 첫 선택지 3개
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "opening_choices", nullable = false)
    private List<String> openingChoices;

    /**
     * 캐릭터 이름
     */
    @Column(name = "character_name", nullable = false, length = 50)
    private String characterName;

    /**
     * 캐릭터 정체 (AI 만 아는 비밀)
     */
    @Column(name = "character_identity", nullable = false, columnDefinition = "TEXT")
    private String characterIdentity;

    /**
     * 캐릭터 성격
     */
    @Column(name = "character_personality", nullable = false, columnDefinition = "TEXT")
    private String characterPersonality;

    /**
     * 캐릭터가 주인공을 대하는 태도
     */
    @Column(name = "character_attitude", nullable = false, columnDefinition = "TEXT")
    private String characterAttitude;

    /**
     * 캐릭터 말투 예시 5개
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "character_speech_examples", nullable = false)
    private List<String> characterSpeechExamples;

    /**
     * 이 작품만의 금칙
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false)
    private List<String> taboos;

    @Builder
    private Story(String storyKey, int displayOrder, String title, String intro, String genre, String coverImage,
                  String openingNarration, List<String> openingLines, List<String> openingChoices,
                  String characterName, String characterIdentity, String characterPersonality,
                  String characterAttitude, List<String> characterSpeechExamples,
                  List<String> taboos) {
        this.storyKey = storyKey;
        this.displayOrder = displayOrder;
        this.title = title;
        this.intro = intro;
        this.genre = genre;
        this.coverImage = coverImage;
        this.openingNarration = openingNarration;
        this.openingLines = openingLines;
        this.openingChoices = openingChoices;
        this.characterName = characterName;
        this.characterIdentity = characterIdentity;
        this.characterPersonality = characterPersonality;
        this.characterAttitude = characterAttitude;
        this.characterSpeechExamples = characterSpeechExamples;
        this.taboos = taboos;
    }
}

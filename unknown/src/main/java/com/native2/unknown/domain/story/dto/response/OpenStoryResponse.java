package com.native2.unknown.domain.story.dto.response;

import com.native2.unknown.domain.chat.dto.response.MessageResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

/**
 * 작품 열기 (홈 → 채팅 화면)
 */
@Getter
@Builder(access = AccessLevel.PRIVATE)
public class OpenStoryResponse {

    @Schema(description = "작품 제목")
    private final String title;

    @Schema(description = "보유 코인 (게스트면 0)")
    private final int coin;

    @Schema(description = "첫 장면 상황 묘사")
    private final String firstNarration;

    @Schema(description = "첫 장면 대사")
    private final List<String> firstLines;

    @Schema(description = "첫 선택지 3개 (대화 기록이 있으면 빈 배열)")
    private final List<String> choices;

    @Schema(description = "대화 기록 (오래된 순, 없으면 빈 배열)")
    private final List<MessageResponse> messages;

    public static OpenStoryResponse from(String title, int coin, String narration,
                                         List<String> lines, List<String> choices, List<MessageResponse> messages) {
        return OpenStoryResponse.builder()
            .title(title)
            .coin(coin)
            .firstNarration(narration)
            .firstLines(lines)
            .choices(choices)
            .messages(messages)
            .build();
    }
}

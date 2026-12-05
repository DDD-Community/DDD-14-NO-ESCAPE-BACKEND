package com.native2.unknown.domain.chat.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(access = AccessLevel.PRIVATE)
public class SendMessageResponse {

    @Schema(description = "AI 답 메시지 id (신고할 때 사용)", example = "12")
    private final Long messageId;

    @Schema(description = "상황 묘사 (말풍선 없이 지문으로 보여 줌, 형식이 맞지 않으면 null)",
        example = "벽시계 초침이 3시 정각에서 떨고 있다. 현관 너머에서 낮은 숨소리가 들려온다.")
    private final String narration;

    @Schema(description = "캐릭터 대사 (말풍선)",
        example = "[\"3시요, 서윤 씨.\", \"식기 전에 먹어요. 나는 기다릴 수 있으니까.\"]")
    private final List<String> lines;

    @Schema(description = "남은 코인 (이번 메시지 차감 후)", example = "29")
    private final int coin;

    public static SendMessageResponse from(Long messageId, String narration, List<String> lines, int coin) {
        return SendMessageResponse.builder()
            .messageId(messageId)
            .narration(narration)
            .lines(lines)
            .coin(coin)
            .build();
    }
}

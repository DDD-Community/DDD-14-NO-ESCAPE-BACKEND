package com.native2.unknown.domain.chat.dto.response;

import com.native2.unknown.domain.chat.entity.MessageRole;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

/**
 * 대화 기록의 메시지 하나
 */
@Getter
@Builder(access = AccessLevel.PRIVATE)
public class MessageResponse {

    @Schema(description = "메시지 id (ASSISTANT 면 신고할 때 사용)")
    private final Long messageId;

    @Schema(description = "USER / ASSISTANT")
    private final MessageRole role;

    @Schema(description = "상황 묘사 (USER 면 null)")
    private final String narration;

    @Schema(description = "대사 (USER 면 내가 보낸 문장 한 줄)")
    private final List<String> lines;

    public static MessageResponse from(Long messageId, MessageRole role, String narration, List<String> lines) {
        return MessageResponse.builder()
            .messageId(messageId)
            .role(role)
            .narration(narration)
            .lines(lines)
            .build();
    }
}

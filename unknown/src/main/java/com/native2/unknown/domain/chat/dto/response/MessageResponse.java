package com.native2.unknown.domain.chat.dto.response;

import com.native2.unknown.domain.chat.entity.MessageRole;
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

    private final Long messageId;

    private final MessageRole role;

    private final String narration;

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

package com.native2.unknown.domain.chat.dto.response;

import java.util.List;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(access = AccessLevel.PRIVATE)
public class SendMessageResponse {

    private final Long messageId;

    private final String narration;

    private final List<String> lines;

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

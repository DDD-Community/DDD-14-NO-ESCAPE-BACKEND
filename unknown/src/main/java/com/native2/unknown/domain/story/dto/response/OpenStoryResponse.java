package com.native2.unknown.domain.story.dto.response;

import com.native2.unknown.domain.chat.dto.response.MessageResponse;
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

    private final String title;

    private final int coin;

    private final String firstNarration;

    private final List<String> firstLines;

    private final List<String> choices;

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

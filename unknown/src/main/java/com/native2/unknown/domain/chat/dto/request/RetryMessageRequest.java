package com.native2.unknown.domain.chat.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class RetryMessageRequest {

    /**
     * 실패 전에 마지막으로 받은 메시지 id (받은 메시지가 없으면 null)
     */
    private Long lastMessageId;

    @NotBlank(message = "메시지를 입력해주세요.")
    private String message;
}

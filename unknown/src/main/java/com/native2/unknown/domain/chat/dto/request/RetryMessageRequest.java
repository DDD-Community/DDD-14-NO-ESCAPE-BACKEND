package com.native2.unknown.domain.chat.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class RetryMessageRequest {

    private Long lastMessageId;

    @NotBlank(message = "메시지를 입력해주세요.")
    @Size(max = 200, message = "메시지는 200자 이하로 입력해주세요.")
    private String message;
}

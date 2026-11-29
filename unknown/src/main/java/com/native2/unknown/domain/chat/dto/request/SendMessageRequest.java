package com.native2.unknown.domain.chat.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

/**
 * 채팅 메시지 전송 요청 DTO
 */
@Getter
public class SendMessageRequest {

    @NotBlank(message = "메시지를 입력해주세요.")
    private String message;
}

package com.native2.unknown.domain.chat.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class SendMessageRequest {

    @Schema(description = "보낼 메시지 (1~200자). 행동은 *...* 로 감싼다", example = "관리실에 전화를 건다",
        requiredMode = RequiredMode.REQUIRED)
    @NotBlank(message = "메시지를 입력해주세요.")
    @Size(max = 200, message = "메시지는 200자 이하로 입력해주세요.")
    private String message;
}

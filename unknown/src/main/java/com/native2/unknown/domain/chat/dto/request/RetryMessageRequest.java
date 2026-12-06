package com.native2.unknown.domain.chat.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class RetryMessageRequest {

    @Schema(description = "마지막으로 받은 AI 답의 messageId. 받은 답이 하나도 없으면(첫 메시지 실패) null",
        example = "12", nullable = true)
    private Long lastMessageId;

    @Schema(description = "실패했던 메시지 그대로 (1~200자)", example = "관리실에 전화를 건다",
        requiredMode = RequiredMode.REQUIRED)
    @NotBlank(message = "메시지를 입력해주세요.")
    @Size(max = 200, message = "메시지는 200자 이하로 입력해주세요.")
    private String message;
}

package com.native2.unknown.domain.auth.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

/**
 * 토큰 재발급 요청 DTO
 */
@Getter
public class ReissueTokenRequest {

    @Schema(description = "로그인 또는 이전 재발급에서 받은 Refresh Token",
        example = "7090fdcc-1b2a-4c3d-9e8f-0a1b2c3d4e5f", requiredMode = RequiredMode.REQUIRED)
    @NotBlank(message = "refreshToken 을 입력해주세요.")
    private String refreshToken;
}

package com.native2.unknown.swagger.auth.schema;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * 토큰 재발급 요청 Swagger 문서
 */
public interface ReissueTokenRequestSchema {

    @Schema(
        description = "로그인 또는 이전 재발급에서 받은 Refresh Token",
        example = "7090fdcc-1b2a-4c3d-9e8f-0a1b2c3d4e5f",
        requiredMode = RequiredMode.REQUIRED
    )
    String getRefreshToken();
}

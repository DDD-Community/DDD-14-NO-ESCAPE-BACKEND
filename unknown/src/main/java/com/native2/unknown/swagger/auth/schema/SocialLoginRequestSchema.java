package com.native2.unknown.swagger.auth.schema;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * 소셜 로그인 요청 Swagger 문서
 */
public interface SocialLoginRequestSchema {

    @Schema(
        description = "소셜 SDK 에서 받은 idToken",
        example = "eyJhbGciOiJSUzI1NiIsImtpZCI6Ij...",
        requiredMode = RequiredMode.REQUIRED
    )
    String getIdToken();
}

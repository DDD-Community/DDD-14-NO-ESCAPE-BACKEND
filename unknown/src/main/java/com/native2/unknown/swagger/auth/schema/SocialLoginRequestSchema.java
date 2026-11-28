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

    @Schema(
        description = "만 14세 이상 및 이용약관, 개인정보처리방침 동의 여부. 처음 가입할 때만 저장된다",
        example = "true",
        requiredMode = RequiredMode.NOT_REQUIRED
    )
    Boolean getTermsAgreed();
}

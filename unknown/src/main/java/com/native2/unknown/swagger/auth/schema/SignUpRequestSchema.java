package com.native2.unknown.swagger.auth.schema;

import com.native2.unknown.domain.user.entity.Gender;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * 회원가입 요청 Swagger 문서
 */
public interface SignUpRequestSchema {

    @Schema(description = "로그인 응답의 signupToken (1시간 유효, 한 번만 사용 가능)",
        example = "3f1c9a2e-5b7d-4e8f-a1b2-c3d4e5f6a7b8", requiredMode = RequiredMode.REQUIRED)
    String getSignupToken();

    @Schema(description = "이름 (앞뒤 공백 제거, 1~10자)", example = "서윤", requiredMode = RequiredMode.REQUIRED)
    String getName();

    @Schema(description = "성별", example = "FEMALE", requiredMode = RequiredMode.REQUIRED)
    Gender getGender();
}

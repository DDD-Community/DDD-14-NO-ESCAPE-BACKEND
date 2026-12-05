package com.native2.unknown.swagger.auth.schema;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 로그인 응답 Swagger 문서
 */
public interface LoginResponseSchema {

    @Schema(description = "가입이 필요한지. true 면 내 설정(이름, 성별) 화면 → 회원가입 API 호출. false 면 토큰 저장 후 메인", example = "false")
    boolean isSignupRequired();

    @Schema(description = "회원가입 API 에 보낼 토큰 (1시간 유효). signupRequired 가 false 면 null",
        example = "3f1c9a2e-5b7d-4e8f-a1b2-c3d4e5f6a7b8", nullable = true)
    String getSignupToken();

    @Schema(description = "사용자 ID. 앱에서 사용자 구분용. signupRequired 가 true 면 null", example = "1", nullable = true)
    Long getUserId();

    @Schema(description = "Access Token. Authorization: Bearer {accessToken} 으로 사용 (1시간). signupRequired 가 true 면 null", nullable = true)
    String getAccessToken();

    @Schema(description = "Refresh Token. Access Token 재발급에 사용 (60일). signupRequired 가 true 면 null", nullable = true)
    String getRefreshToken();
}

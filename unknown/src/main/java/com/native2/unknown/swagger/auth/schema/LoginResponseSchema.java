package com.native2.unknown.swagger.auth.schema;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 로그인 응답 Swagger 문서
 */
public interface LoginResponseSchema {

    @Schema(description = "사용자 ID. 앱에서 사용자 구분용", example = "1")
    Long getUserId();

    @Schema(description = "Access Token. Authorization: Bearer {accessToken} 으로 사용 (1시간)")
    String getAccessToken();

    @Schema(description = "Refresh Token. Access Token 재발급에 사용 (60일)")
    String getRefreshToken();

    @Schema(description = "이번 요청으로 새로 가입했는지", example = "true")
    boolean isNewUser();

    @Schema(description = "내 설정(이름, 성별)을 마쳤는지. false 면 내 설정 화면으로", example = "false")
    boolean isProfileCompleted();
}

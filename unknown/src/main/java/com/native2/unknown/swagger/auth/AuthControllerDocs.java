package com.native2.unknown.swagger.auth;

import com.native2.unknown.domain.auth.dto.request.SocialLoginRequest;
import com.native2.unknown.domain.auth.dto.response.LoginResponse;
import com.native2.unknown.global.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * 인증 API Swagger 문서
 */
@Tag(name = "Auth", description = "로그인, 토큰 재발급")
public interface AuthControllerDocs {

    @Operation(
        summary = "구글 로그인",
        description = "구글 SDK 에서 받은 idToken 을 보내면 자체 토큰을 발급한다. 처음 로그인하면 가입되고 무료 코인이 지급된다"
    )
    ApiResponse<LoginResponse> loginWithGoogle(SocialLoginRequest request);
}

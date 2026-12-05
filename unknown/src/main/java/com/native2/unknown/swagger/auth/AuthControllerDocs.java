package com.native2.unknown.swagger.auth;

import com.native2.unknown.domain.auth.dto.request.ReissueTokenRequest;
import com.native2.unknown.domain.auth.dto.request.SignUpRequest;
import com.native2.unknown.domain.auth.dto.request.SocialLoginRequest;
import com.native2.unknown.domain.auth.dto.response.LoginResponse;
import com.native2.unknown.domain.auth.dto.response.TokenResponse;
import com.native2.unknown.global.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * 인증 API Swagger 문서
 */
@Tag(name = "Auth", description = "로그인, 회원가입, 토큰 재발급")
public interface AuthControllerDocs {

    @Operation(
        summary = "구글 로그인",
        description = "구글 SDK 에서 받은 idToken 을 보낸다. 가입된 사용자면 자체 토큰을 발급하고, 다른 기기에 로그인돼 있었다면 그 기기는 로그아웃된다 (동시 로그인 불가). "
            + "처음 온 사용자면 아무것도 저장하지 않고 signupRequired=true 와 signupToken 을 준다. 내 설정(이름, 성별) 후 회원가입 API 를 호출해야 가입된다"
    )
    ApiResponse<LoginResponse> loginWithGoogle(SocialLoginRequest request);

    @Operation(
        summary = "애플 로그인",
        description = "애플 SDK 에서 받은 idToken(identityToken) 을 보낸다. 응답은 구글 로그인과 같다"
    )
    ApiResponse<LoginResponse> loginWithApple(SocialLoginRequest request);

    @Operation(
        summary = "회원가입",
        description = "로그인 응답의 signupToken 과 내 설정(이름, 성별)을 보내면 가입하고 무료 코인을 지급한 뒤 자체 토큰을 발급한다. 응답은 로그인과 같다 (signupRequired=false). "
            + "signupToken 이 만료(1시간)됐거나 이미 사용했으면 401(INVALID_SIGNUP_TOKEN) → 소셜 로그인부터 다시"
    )
    ApiResponse<LoginResponse> signUp(SignUpRequest request);

    @Operation(
        summary = "토큰 재발급",
        description = "Refresh Token 으로 새 Access Token, Refresh Token 을 발급한다. 보낸 Refresh Token 은 삭제되므로 응답의 새 토큰으로 교체해야 한다. 실패(INVALID_REFRESH_TOKEN)하면 다시 로그인. 다른 기기에서 로그인한 경우에도 실패한다"
    )
    ApiResponse<TokenResponse> reissue(ReissueTokenRequest request);
}

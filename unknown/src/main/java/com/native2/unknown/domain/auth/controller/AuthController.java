package com.native2.unknown.domain.auth.controller;

import com.native2.unknown.domain.auth.dto.request.ReissueTokenRequest;
import com.native2.unknown.domain.auth.dto.request.SignUpRequest;
import com.native2.unknown.domain.auth.dto.request.SocialLoginRequest;
import com.native2.unknown.domain.auth.dto.response.LoginResponse;
import com.native2.unknown.domain.auth.dto.response.TokenResponse;
import com.native2.unknown.domain.auth.service.ReissueTokenUseCase;
import com.native2.unknown.domain.auth.service.SignUpWithSocialUseCase;
import com.native2.unknown.domain.auth.service.SocialLoginUseCase;
import com.native2.unknown.domain.user.entity.LoginType;
import com.native2.unknown.global.documentation.AuthApiDocumentation;
import com.native2.unknown.global.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Tag(name = "Auth", description = "로그인, 회원가입, 토큰 재발급")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final SocialLoginUseCase socialLoginUseCase;
    private final SignUpWithSocialUseCase signUpWithSocialUseCase;
    private final ReissueTokenUseCase reissueTokenUseCase;

    @AuthApiDocumentation.LoginWithGoogleDoc
    @PostMapping("/login/google")
    public ApiResponse<LoginResponse> loginWithGoogle(@Valid @RequestBody SocialLoginRequest request) {
        return ApiResponse.success(socialLoginUseCase.execute(LoginType.GOOGLE, request));
    }

    @AuthApiDocumentation.LoginWithAppleDoc
    @PostMapping("/login/apple")
    public ApiResponse<LoginResponse> loginWithApple(@Valid @RequestBody SocialLoginRequest request) {
        return ApiResponse.success(socialLoginUseCase.execute(LoginType.APPLE, request));
    }

    @AuthApiDocumentation.SignUpDoc
    @PostMapping("/signup")
    public ApiResponse<LoginResponse> signUp(@Valid @RequestBody SignUpRequest request) {
        return ApiResponse.success(signUpWithSocialUseCase.execute(request));
    }

    @AuthApiDocumentation.ReissueDoc
    @PostMapping("/reissue")
    public ApiResponse<TokenResponse> reissue(@Valid @RequestBody ReissueTokenRequest request) {
        return ApiResponse.success(reissueTokenUseCase.execute(request));
    }
}

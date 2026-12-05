package com.native2.unknown.domain.auth.controller;

import com.native2.unknown.domain.auth.dto.request.ReissueTokenRequest;
import com.native2.unknown.domain.auth.dto.request.SignUpRequest;
import com.native2.unknown.domain.auth.dto.request.SocialLoginRequest;
import com.native2.unknown.domain.auth.dto.response.LoginResponse;
import com.native2.unknown.domain.auth.dto.response.TokenResponse;
import com.native2.unknown.domain.auth.service.ReissueTokenUseCase;
import com.native2.unknown.domain.auth.service.SignUpWithSocialUseCase;
import com.native2.unknown.domain.auth.service.SocialLoginUseCase;
import com.native2.unknown.swagger.auth.AuthControllerDocs;
import com.native2.unknown.domain.user.entity.LoginType;
import com.native2.unknown.global.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController implements AuthControllerDocs {

    private final SocialLoginUseCase socialLoginUseCase;
    private final SignUpWithSocialUseCase signUpWithSocialUseCase;
    private final ReissueTokenUseCase reissueTokenUseCase;

    @Override
    @PostMapping("/login/google")
    public ApiResponse<LoginResponse> loginWithGoogle(@Valid @RequestBody SocialLoginRequest request) {
        return ApiResponse.success(socialLoginUseCase.execute(LoginType.GOOGLE, request));
    }

    @Override
    @PostMapping("/login/apple")
    public ApiResponse<LoginResponse> loginWithApple(@Valid @RequestBody SocialLoginRequest request) {
        return ApiResponse.success(socialLoginUseCase.execute(LoginType.APPLE, request));
    }

    @Override
    @PostMapping("/signup")
    public ApiResponse<LoginResponse> signUp(@Valid @RequestBody SignUpRequest request) {
        return ApiResponse.success(signUpWithSocialUseCase.execute(request));
    }

    @Override
    @PostMapping("/reissue")
    public ApiResponse<TokenResponse> reissue(@Valid @RequestBody ReissueTokenRequest request) {
        return ApiResponse.success(reissueTokenUseCase.execute(request));
    }
}

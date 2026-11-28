package com.native2.unknown.domain.auth.controller;

import com.native2.unknown.domain.auth.dto.request.SocialLoginRequest;
import com.native2.unknown.domain.auth.dto.response.LoginResponse;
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

    @Override
    @PostMapping("/login/google")
    public ApiResponse<LoginResponse> loginWithGoogle(@Valid @RequestBody SocialLoginRequest request) {
        return ApiResponse.success(socialLoginUseCase.execute(LoginType.GOOGLE, request));
    }
}

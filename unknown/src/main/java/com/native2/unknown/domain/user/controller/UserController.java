package com.native2.unknown.domain.user.controller;

import com.native2.unknown.domain.user.dto.request.UpdateProfileRequest;
import com.native2.unknown.domain.user.dto.response.MyInfoResponse;
import com.native2.unknown.domain.user.service.GetMyInfoUseCase;
import com.native2.unknown.domain.user.service.UpdateProfileUseCase;
import com.native2.unknown.domain.user.service.WithdrawUseCase;
import com.native2.unknown.global.documentation.UserApiDocumentation;
import com.native2.unknown.global.response.ApiResponse;
import com.native2.unknown.global.security.UserPrincipal;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Tag(name = "User", description = "내 정보, 내 설정, 회원 탈퇴")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {

    private final GetMyInfoUseCase getMyInfoUseCase;
    private final UpdateProfileUseCase updateProfileUseCase;
    private final WithdrawUseCase withdrawUseCase;

    @UserApiDocumentation.GetMyInfoDoc
    @GetMapping("/me")
    public ApiResponse<MyInfoResponse> getMyInfo(@AuthenticationPrincipal UserPrincipal principal) {
        return ApiResponse.success(getMyInfoUseCase.execute(principal.userId()));
    }

    @UserApiDocumentation.UpdateProfileDoc
    @PatchMapping("/me/profile")
    public ApiResponse<MyInfoResponse> updateProfile(@AuthenticationPrincipal UserPrincipal principal,
                                                     @Valid @RequestBody UpdateProfileRequest request) {
        return ApiResponse.success(updateProfileUseCase.execute(principal.userId(), request));
    }

    @UserApiDocumentation.WithdrawDoc
    @DeleteMapping("/me")
    public ApiResponse<Void> withdraw(@AuthenticationPrincipal UserPrincipal principal) {
        withdrawUseCase.execute(principal.userId());
        return ApiResponse.success();
    }
}

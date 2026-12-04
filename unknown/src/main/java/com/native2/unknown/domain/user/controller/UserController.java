package com.native2.unknown.domain.user.controller;

import com.native2.unknown.domain.user.dto.request.UpdateProfileRequest;
import com.native2.unknown.domain.user.dto.response.MyInfoResponse;
import com.native2.unknown.domain.user.service.GetMyInfoUseCase;
import com.native2.unknown.domain.user.service.UpdateProfileUseCase;
import com.native2.unknown.domain.user.service.WithdrawUseCase;
import com.native2.unknown.global.response.ApiResponse;
import com.native2.unknown.global.security.UserPrincipal;
import com.native2.unknown.swagger.user.UserControllerDocs;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController implements UserControllerDocs {

    private final GetMyInfoUseCase getMyInfoUseCase;
    private final UpdateProfileUseCase updateProfileUseCase;
    private final WithdrawUseCase withdrawUseCase;

    @Override
    @GetMapping("/me")
    public ApiResponse<MyInfoResponse> getMyInfo(@AuthenticationPrincipal UserPrincipal principal) {
        return ApiResponse.success(getMyInfoUseCase.execute(principal.userId()));
    }

    @Override
    @PatchMapping("/me/profile")
    public ApiResponse<MyInfoResponse> updateProfile(@AuthenticationPrincipal UserPrincipal principal,
                                                     @Valid @RequestBody UpdateProfileRequest request) {
        return ApiResponse.success(updateProfileUseCase.execute(principal.userId(), request));
    }

    @Override
    @DeleteMapping("/me")
    public ApiResponse<Void> withdraw(@AuthenticationPrincipal UserPrincipal principal) {
        withdrawUseCase.execute(principal.userId());
        return ApiResponse.success();
    }
}

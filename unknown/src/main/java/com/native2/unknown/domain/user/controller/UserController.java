package com.native2.unknown.domain.user.controller;

import com.native2.unknown.domain.user.dto.response.MyInfoResponse;
import com.native2.unknown.domain.user.service.GetMyInfoUseCase;
import com.native2.unknown.global.response.ApiResponse;
import com.native2.unknown.global.security.UserPrincipal;
import com.native2.unknown.swagger.user.UserControllerDocs;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController implements UserControllerDocs {

    private final GetMyInfoUseCase getMyInfoUseCase;

    @Override
    @GetMapping("/me")
    public ApiResponse<MyInfoResponse> getMyInfo(@AuthenticationPrincipal UserPrincipal principal) {
        return ApiResponse.success(getMyInfoUseCase.execute(principal.userId()));
    }
}

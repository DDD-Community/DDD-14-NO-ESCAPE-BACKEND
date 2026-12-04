package com.native2.unknown.swagger.user;

import com.native2.unknown.domain.user.dto.request.UpdateProfileRequest;
import com.native2.unknown.domain.user.dto.response.MyInfoResponse;
import com.native2.unknown.global.response.ApiResponse;
import com.native2.unknown.global.security.UserPrincipal;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "User", description = "내 정보")
@SecurityRequirement(name = "bearerAuth")
public interface UserControllerDocs {

    @Operation(summary = "내 정보 조회", description = "Access Token 의 사용자 정보를 조회한다. 토큰이 없거나 만료됐거나, 다른 기기에서 로그인했으면 401(UNAUTHORIZED)")
    ApiResponse<MyInfoResponse> getMyInfo(@Parameter(hidden = true) UserPrincipal principal);

    @Operation(summary = "내 설정 저장", description = "이름과 성별을 저장한다. 첫 설정과 수정 모두 이 API 를 쓴다. 저장 후 내 정보를 응답한다. "
        + "이름이 비었거나 10자를 넘거나 성별이 없으면 400(VALIDATION_ERROR)")
    ApiResponse<MyInfoResponse> updateProfile(@Parameter(hidden = true) UserPrincipal principal, UpdateProfileRequest request);
}

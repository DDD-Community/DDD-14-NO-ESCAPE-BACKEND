package com.native2.unknown.swagger.user;

import com.native2.unknown.domain.user.dto.response.MyInfoResponse;
import com.native2.unknown.global.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.native2.unknown.global.security.UserPrincipal;

@Tag(name = "User", description = "내 정보")
@SecurityRequirement(name = "bearerAuth")
public interface UserControllerDocs {

    @Operation(summary = "내 정보 조회", description = "Access Token 의 사용자 정보를 조회한다. 토큰이 없거나 만료됐거나, 다른 기기에서 로그인했으면 401(UNAUTHORIZED)")
    ApiResponse<MyInfoResponse> getMyInfo(@Parameter(hidden = true) UserPrincipal principal);
}

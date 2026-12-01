package com.native2.unknown.swagger.auth.schema;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 토큰 재발급 응답 Swagger 문서
 */
public interface TokenResponseSchema {

    @Schema(description = "새 Access Token (1시간)")
    String getAccessToken();

    @Schema(description = "새 Refresh Token (60일). 보낸 Refresh Token 은 더 이상 쓸 수 없으니 이걸로 교체해서 저장")
    String getRefreshToken();
}

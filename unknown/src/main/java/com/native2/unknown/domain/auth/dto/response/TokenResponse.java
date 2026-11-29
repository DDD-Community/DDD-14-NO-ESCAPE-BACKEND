package com.native2.unknown.domain.auth.dto.response;

import com.native2.unknown.swagger.auth.schema.TokenResponseSchema;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

/**
 * 토큰 재발급 응답 DTO
 */
@Getter
@Builder(access = AccessLevel.PRIVATE)
public class TokenResponse implements TokenResponseSchema {

    private final String accessToken;

    private final String refreshToken;

    public static TokenResponse of(String accessToken, String refreshToken) {
        return TokenResponse.builder()
            .accessToken(accessToken)
            .refreshToken(refreshToken)
            .build();
    }
}

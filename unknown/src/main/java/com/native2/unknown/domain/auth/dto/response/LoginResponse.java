package com.native2.unknown.domain.auth.dto.response;

import com.native2.unknown.swagger.auth.schema.LoginResponseSchema;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;


@Getter
@Builder(access = AccessLevel.PRIVATE)
public class LoginResponse implements LoginResponseSchema {
    private final boolean signupRequired;
    private final String signupToken;
    private final Long userId;
    private final String accessToken;
    private final String refreshToken;


    public static LoginResponse loggedIn(Long userId, String accessToken, String refreshToken) {
        return LoginResponse.builder()
            .signupRequired(false)
            .userId(userId)
            .accessToken(accessToken)
            .refreshToken(refreshToken)
            .build();
    }


    public static LoginResponse signupRequired(String signupToken) {
        return LoginResponse.builder()
            .signupRequired(true)
            .signupToken(signupToken)
            .build();
    }
}

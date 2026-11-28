package com.native2.unknown.domain.auth.dto.response;

import com.native2.unknown.swagger.auth.schema.LoginResponseSchema;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;


@Getter
@Builder(access = AccessLevel.PRIVATE)
public class LoginResponse implements LoginResponseSchema {
    private final String accessToken;
    private final String refreshToken;
    private final boolean newUser;
    private final boolean profileCompleted;

    public static LoginResponse of(String accessToken, String refreshToken, boolean newUser, boolean profileCompleted) {
        return LoginResponse.builder()
            .accessToken(accessToken)
            .refreshToken(refreshToken)
            .newUser(newUser)
            .profileCompleted(profileCompleted)
            .build();
    }
}

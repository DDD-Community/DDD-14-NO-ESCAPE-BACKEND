package com.native2.unknown.domain.auth.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;


@Getter
public class SocialLoginRequest {

    @Schema(description = "소셜 SDK 에서 받은 idToken (애플은 identityToken)",
        example = "eyJhbGciOiJSUzI1NiIsImtpZCI6Ij...", requiredMode = RequiredMode.REQUIRED)
    @NotBlank(message = "idToken 을 입력해주세요.")
    private String idToken;
}

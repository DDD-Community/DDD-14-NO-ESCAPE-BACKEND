package com.native2.unknown.domain.auth.dto.request;

import com.native2.unknown.swagger.auth.schema.SocialLoginRequestSchema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;


@Getter
public class SocialLoginRequest implements SocialLoginRequestSchema {
    @NotBlank(message = "idToken 을 입력해주세요.")
    private String idToken;
    private Boolean termsAgreed;
}

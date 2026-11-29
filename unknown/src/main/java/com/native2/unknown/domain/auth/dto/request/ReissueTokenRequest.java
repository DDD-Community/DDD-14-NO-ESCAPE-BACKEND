package com.native2.unknown.domain.auth.dto.request;

import com.native2.unknown.swagger.auth.schema.ReissueTokenRequestSchema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

/**
 * 토큰 재발급 요청 DTO
 */
@Getter
public class ReissueTokenRequest implements ReissueTokenRequestSchema {

    @NotBlank(message = "refreshToken 을 입력해주세요.")
    private String refreshToken;
}

package com.native2.unknown.domain.auth.dto.request;

import com.native2.unknown.domain.user.dto.request.UpdateProfileRequest;
import com.native2.unknown.domain.user.entity.Gender;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;


@Getter
public class SignUpRequest {

    @Schema(description = "로그인 응답의 signupToken (1시간 유효, 한 번만 사용 가능)",
        example = "3f1c9a2e-5b7d-4e8f-a1b2-c3d4e5f6a7b8", requiredMode = RequiredMode.REQUIRED)
    @NotBlank(message = "signupToken 을 입력해주세요.")
    private String signupToken;

    @Schema(description = "이름 (앞뒤 공백 제거, 1~10자)", example = "서윤", requiredMode = RequiredMode.REQUIRED)
    @NotBlank(message = "이름을 입력해주세요.")
    @Size(max = UpdateProfileRequest.NAME_MAX_LENGTH, message = "이름은 " + UpdateProfileRequest.NAME_MAX_LENGTH + "자 이하로 입력해주세요.")
    private String name;

    @Schema(description = "성별", example = "FEMALE", requiredMode = RequiredMode.REQUIRED)
    @NotNull(message = "성별을 선택해주세요.")
    private Gender gender;
}

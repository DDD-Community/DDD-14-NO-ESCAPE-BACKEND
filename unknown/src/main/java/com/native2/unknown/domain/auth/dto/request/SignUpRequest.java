package com.native2.unknown.domain.auth.dto.request;

import com.native2.unknown.domain.user.dto.request.UpdateProfileRequest;
import com.native2.unknown.domain.user.entity.Gender;
import com.native2.unknown.swagger.auth.schema.SignUpRequestSchema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;


@Getter
public class SignUpRequest implements SignUpRequestSchema {

    @NotBlank(message = "signupToken 을 입력해주세요.")
    private String signupToken;

    @NotBlank(message = "이름을 입력해주세요.")
    @Size(max = UpdateProfileRequest.NAME_MAX_LENGTH, message = "이름은 " + UpdateProfileRequest.NAME_MAX_LENGTH + "자 이하로 입력해주세요.")
    private String name;

    @NotNull(message = "성별을 선택해주세요.")
    private Gender gender;
}

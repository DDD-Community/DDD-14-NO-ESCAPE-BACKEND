package com.native2.unknown.domain.user.dto.request;

import com.native2.unknown.domain.user.entity.Gender;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;


@Getter
public class UpdateProfileRequest {

    public static final int NAME_MAX_LENGTH = 10;

    @Schema(description = "이름 (앞뒤 공백 제거, 1~10자)", example = "서윤", requiredMode = RequiredMode.REQUIRED)
    @NotBlank(message = "이름을 입력해주세요.")
    @Size(max = NAME_MAX_LENGTH, message = "이름은 " + NAME_MAX_LENGTH + "자 이하로 입력해주세요.")
    private String name;

    @Schema(description = "성별", example = "FEMALE", requiredMode = RequiredMode.REQUIRED)
    @NotNull(message = "성별을 선택해주세요.")
    private Gender gender;
}

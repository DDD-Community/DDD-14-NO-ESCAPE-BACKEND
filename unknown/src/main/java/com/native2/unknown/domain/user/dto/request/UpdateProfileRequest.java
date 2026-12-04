package com.native2.unknown.domain.user.dto.request;

import com.native2.unknown.domain.user.entity.Gender;
import com.native2.unknown.swagger.user.schema.UpdateProfileRequestSchema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;


@Getter
public class UpdateProfileRequest implements UpdateProfileRequestSchema {

    public static final int NAME_MAX_LENGTH = 10;

    @NotBlank(message = "이름을 입력해주세요.")
    @Size(max = NAME_MAX_LENGTH, message = "이름은 " + NAME_MAX_LENGTH + "자 이하로 입력해주세요.")
    private String name;

    @NotNull(message = "성별을 선택해주세요.")
    private Gender gender;
}

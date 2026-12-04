package com.native2.unknown.swagger.user.schema;

import com.native2.unknown.domain.user.entity.Gender;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * 내 설정 저장 요청 Swagger 문서
 */
public interface UpdateProfileRequestSchema {

    @Schema(description = "이름 (앞뒤 공백 제거, 1~10자)", example = "서윤", requiredMode = RequiredMode.REQUIRED)
    String getName();

    @Schema(description = "성별", example = "FEMALE", requiredMode = RequiredMode.REQUIRED)
    Gender getGender();
}

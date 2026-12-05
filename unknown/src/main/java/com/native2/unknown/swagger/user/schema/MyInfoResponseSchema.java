package com.native2.unknown.swagger.user.schema;

import com.native2.unknown.domain.user.entity.Gender;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 내 정보 응답 Swagger 문서
 */
public interface MyInfoResponseSchema {

    @Schema(description = "사용자 ID. 앱에서 사용자 구분용", example = "1")
    Long getUserId();

    @Schema(description = "이름. 가입 시 필수라 보통 값이 있지만 예외 상황 대비 null 가능", example = "서윤", nullable = true)
    String getName();

    @Schema(description = "성별. 가입 시 필수라 보통 값이 있지만 예외 상황 대비 null 가능", example = "FEMALE", nullable = true)
    Gender getGender();
}

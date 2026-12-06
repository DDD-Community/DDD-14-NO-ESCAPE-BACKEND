package com.native2.unknown.global.documentation;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 유저 API Swagger 문서
 */
public class UserApiDocumentation {

    /**
     * 내 정보 조회 API 문서
     */
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @Operation(
        summary = "내 정보 조회",
        description = """
            Access Token 의 사용자 정보를 조회한다. 토큰이 없거나 만료됐거나, 다른 기기에서 로그인했거나, 사용자가 없으면 401(UNAUTHORIZED)

            - name, gender 는 가입 시 필수라 보통 값이 있지만, 예외 상황 대비 null 일 수 있다
            """,
        security = @SecurityRequirement(name = "bearerAuth")
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "조회 성공",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "SUCCESS",
                    value = """
                        {
                          "success": true,
                          "data": {
                            "userId": 1,
                            "name": "서윤",
                            "gender": "FEMALE"
                          },
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "401",
            description = "AT 문제 또는 사용자 없음",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "UNAUTHORIZED",
                    value = """
                        {
                          "success": false,
                          "code": "UNAUTHORIZED",
                          "message": "인증이 필요합니다.",
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "존재하지 않는 요청 경로 (인증 필터 통과 시)",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "NOT_FOUND",
                    value = """
                        {
                          "success": false,
                          "code": "NOT_FOUND",
                          "message": "요청한 리소스를 찾을 수 없습니다.",
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "405",
            description = "지원하지 않는 HTTP 메서드 (Allow 헤더 포함)",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "METHOD_NOT_ALLOWED",
                    value = """
                        {
                          "success": false,
                          "code": "METHOD_NOT_ALLOWED",
                          "message": "지원하지 않는 HTTP 메서드입니다.",
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "예상하지 못한 서버 오류",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "INTERNAL_SERVER_ERROR",
                    value = """
                        {
                          "success": false,
                          "code": "INTERNAL_SERVER_ERROR",
                          "message": "서버 내부 오류가 발생했습니다.",
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        )
    })
    public @interface GetMyInfoDoc {}

    /**
     * 내 설정 수정 API 문서
     */
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @Operation(
        summary = "내 설정 수정",
        description = "이름과 성별을 저장하고 내 정보를 응답한다. 이름, 성별 모두 필수이며 검증 조건은 회원가입과 같다 (이름 앞뒤 공백 제거, 1~10자)",
        security = @SecurityRequirement(name = "bearerAuth")
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "수정 성공",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "SUCCESS",
                    value = """
                        {
                          "success": true,
                          "data": {
                            "userId": 1,
                            "name": "서윤",
                            "gender": "FEMALE"
                          },
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "잘못된 요청",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(
                        name = "VALIDATION_ERROR_NAME",
                        description = "이름 누락 또는 공백",
                        value = """
                            {
                              "success": false,
                              "code": "VALIDATION_ERROR",
                              "message": "이름을 입력해주세요.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "VALIDATION_ERROR_NAME_LENGTH",
                        description = "이름 10자 초과",
                        value = """
                            {
                              "success": false,
                              "code": "VALIDATION_ERROR",
                              "message": "이름은 10자 이하로 입력해주세요.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "VALIDATION_ERROR_GENDER",
                        description = "성별 누락",
                        value = """
                            {
                              "success": false,
                              "code": "VALIDATION_ERROR",
                              "message": "성별을 선택해주세요.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "BAD_REQUEST",
                        description = "JSON 형식 오류, Body 누락, 잘못된 enum 값",
                        value = """
                            {
                              "success": false,
                              "code": "BAD_REQUEST",
                              "message": "잘못된 요청입니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    )
                }
            )
        ),
        @ApiResponse(
            responseCode = "401",
            description = "AT 문제 또는 사용자 없음",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "UNAUTHORIZED",
                    value = """
                        {
                          "success": false,
                          "code": "UNAUTHORIZED",
                          "message": "인증이 필요합니다.",
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "존재하지 않는 요청 경로 (인증 필터 통과 시)",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "NOT_FOUND",
                    value = """
                        {
                          "success": false,
                          "code": "NOT_FOUND",
                          "message": "요청한 리소스를 찾을 수 없습니다.",
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "405",
            description = "지원하지 않는 HTTP 메서드 (Allow 헤더 포함)",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "METHOD_NOT_ALLOWED",
                    value = """
                        {
                          "success": false,
                          "code": "METHOD_NOT_ALLOWED",
                          "message": "지원하지 않는 HTTP 메서드입니다.",
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "415",
            description = "지원하지 않는 Content-Type",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "UNSUPPORTED_MEDIA_TYPE",
                    value = """
                        {
                          "success": false,
                          "code": "UNSUPPORTED_MEDIA_TYPE",
                          "message": "지원하지 않는 Content-Type 입니다.",
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "예상하지 못한 서버 오류",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "INTERNAL_SERVER_ERROR",
                    value = """
                        {
                          "success": false,
                          "code": "INTERNAL_SERVER_ERROR",
                          "message": "서버 내부 오류가 발생했습니다.",
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        )
    })
    public @interface UpdateProfileDoc {}

    /**
     * 회원 탈퇴 API 문서
     */
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @Operation(
        summary = "회원 탈퇴",
        description = """
            회원 정보, 대화 내역, 신고, 코인 정보를 바로 삭제한다. 되돌릴 수 없다.

            - 탈퇴 후 기존 AT/RT 는 바로 401 이 된다
            - 같은 소셜 계정으로 다시 로그인하면 신규 회원으로 처리되고 코인도 다시 지급된다 (재가입 정책 논의 중)
            """,
        security = @SecurityRequirement(name = "bearerAuth")
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "탈퇴 성공",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "SUCCESS",
                    value = """
                        {
                          "success": true,
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "401",
            description = "AT 문제, 이미 탈퇴 또는 사용자 없음",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "UNAUTHORIZED",
                    value = """
                        {
                          "success": false,
                          "code": "UNAUTHORIZED",
                          "message": "인증이 필요합니다.",
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "존재하지 않는 요청 경로 (인증 필터 통과 시)",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "NOT_FOUND",
                    value = """
                        {
                          "success": false,
                          "code": "NOT_FOUND",
                          "message": "요청한 리소스를 찾을 수 없습니다.",
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "405",
            description = "지원하지 않는 HTTP 메서드 (Allow 헤더 포함)",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "METHOD_NOT_ALLOWED",
                    value = """
                        {
                          "success": false,
                          "code": "METHOD_NOT_ALLOWED",
                          "message": "지원하지 않는 HTTP 메서드입니다.",
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "예상하지 못한 서버 오류",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "INTERNAL_SERVER_ERROR",
                    value = """
                        {
                          "success": false,
                          "code": "INTERNAL_SERVER_ERROR",
                          "message": "서버 내부 오류가 발생했습니다.",
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        )
    })
    public @interface WithdrawDoc {}
}

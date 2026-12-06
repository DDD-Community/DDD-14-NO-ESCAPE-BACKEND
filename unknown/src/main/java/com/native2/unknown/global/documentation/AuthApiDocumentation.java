package com.native2.unknown.global.documentation;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 인증 API Swagger 문서
 */
public class AuthApiDocumentation {

    /**
     * 구글 로그인 API 문서
     */
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @Operation(
        summary = "구글 로그인",
        description = """
            구글 SDK 에서 받은 idToken 을 보낸다. AT 를 붙이지 않는다.

            - 기존 회원: 토큰을 발급하고, 다른 기기의 기존 AT/RT 는 바로 무효화된다 (동시 로그인 불가)
            - 신규 회원: 아무것도 저장하지 않고 signupRequired=true 와 signupToken 을 준다. 내 설정(이름, 성별) 후 1시간 안에 회원가입 API 를 호출해야 가입된다
            """
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "로그인 성공",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(
                        name = "기존 회원",
                        description = "토큰 발급",
                        value = """
                            {
                              "success": true,
                              "data": {
                                "signupRequired": false,
                                "signupToken": null,
                                "userId": 1,
                                "accessToken": "eyJhbGciOiJIUzI1NiJ9...",
                                "refreshToken": "7090fdcc-1b2a-4c3d-9e8f-0a1b2c3d4e5f"
                              },
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "신규 회원",
                        description = "회원가입 필요",
                        value = """
                            {
                              "success": true,
                              "data": {
                                "signupRequired": true,
                                "signupToken": "3f1c9a2e-5b7d-4e8f-a1b2-c3d4e5f6a7b8",
                                "userId": null,
                                "accessToken": null,
                                "refreshToken": null
                              },
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    )
                }
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "잘못된 요청",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(
                        name = "VALIDATION_ERROR",
                        description = "idToken 누락 또는 빈 값",
                        value = """
                            {
                              "success": false,
                              "code": "VALIDATION_ERROR",
                              "message": "idToken 을 입력해주세요.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "BAD_REQUEST",
                        description = "JSON 형식 오류 또는 Body 누락",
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
            description = "인증 실패",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(
                        name = "INVALID_ID_TOKEN",
                        description = "소셜 토큰 만료, 위조, aud/iss 불일치",
                        value = """
                            {
                              "success": false,
                              "code": "INVALID_ID_TOKEN",
                              "message": "유효하지 않은 소셜 로그인 토큰입니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "UNAUTHORIZED",
                        description = "잘못된 AT 헤더를 붙인 경우",
                        value = """
                            {
                              "success": false,
                              "code": "UNAUTHORIZED",
                              "message": "인증이 필요합니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    )
                }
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
    public @interface LoginWithGoogleDoc {}

    /**
     * 애플 로그인 API 문서
     */
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @Operation(
        summary = "애플 로그인",
        description = """
            애플 SDK 에서 받은 identityToken 을 idToken 으로 보낸다. AT 를 붙이지 않는다. 응답은 구글 로그인과 같다.

            - 기존 회원: 토큰을 발급하고, 다른 기기의 기존 AT/RT 는 바로 무효화된다 (동시 로그인 불가)
            - 신규 회원: 아무것도 저장하지 않고 signupRequired=true 와 signupToken 을 준다. 내 설정(이름, 성별) 후 1시간 안에 회원가입 API 를 호출해야 가입된다
            """
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "로그인 성공",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(
                        name = "기존 회원",
                        description = "토큰 발급",
                        value = """
                            {
                              "success": true,
                              "data": {
                                "signupRequired": false,
                                "signupToken": null,
                                "userId": 1,
                                "accessToken": "eyJhbGciOiJIUzI1NiJ9...",
                                "refreshToken": "7090fdcc-1b2a-4c3d-9e8f-0a1b2c3d4e5f"
                              },
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "신규 회원",
                        description = "회원가입 필요",
                        value = """
                            {
                              "success": true,
                              "data": {
                                "signupRequired": true,
                                "signupToken": "3f1c9a2e-5b7d-4e8f-a1b2-c3d4e5f6a7b8",
                                "userId": null,
                                "accessToken": null,
                                "refreshToken": null
                              },
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    )
                }
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "잘못된 요청",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(
                        name = "VALIDATION_ERROR",
                        description = "idToken 누락 또는 빈 값",
                        value = """
                            {
                              "success": false,
                              "code": "VALIDATION_ERROR",
                              "message": "idToken 을 입력해주세요.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "BAD_REQUEST",
                        description = "JSON 형식 오류 또는 Body 누락",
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
            description = "인증 실패",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(
                        name = "INVALID_ID_TOKEN",
                        description = "소셜 토큰 만료, 위조, aud/iss 불일치",
                        value = """
                            {
                              "success": false,
                              "code": "INVALID_ID_TOKEN",
                              "message": "유효하지 않은 소셜 로그인 토큰입니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "UNAUTHORIZED",
                        description = "잘못된 AT 헤더를 붙인 경우",
                        value = """
                            {
                              "success": false,
                              "code": "UNAUTHORIZED",
                              "message": "인증이 필요합니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    )
                }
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
    public @interface LoginWithAppleDoc {}

    /**
     * 회원가입 API 문서
     */
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @Operation(
        summary = "회원가입",
        description = """
            로그인 응답의 signupToken 과 내 설정(이름, 성별)을 보내면 가입하고 토큰을 발급한다. AT 를 붙이지 않는다. 응답은 기존 회원 로그인과 같다 (signupRequired=false).

            - 가입 시 코인 30개 지급, 이름 앞뒤 공백 제거
            - 400 응답이면 signupToken 은 소모되지 않는다 (고쳐서 다시 보내면 된다)
            - 같은 소셜 계정으로 중복 가입 요청이 오면 기존 회원으로 로그인 처리하고 코인은 한 번만 지급한다
            - signupToken 이 만료(1시간)됐거나 이미 사용했으면 401(INVALID_SIGNUP_TOKEN) → 소셜 로그인부터 다시
            """
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "가입 성공",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "SUCCESS",
                    value = """
                        {
                          "success": true,
                          "data": {
                            "signupRequired": false,
                            "signupToken": null,
                            "userId": 1,
                            "accessToken": "eyJhbGciOiJIUzI1NiJ9...",
                            "refreshToken": "7090fdcc-1b2a-4c3d-9e8f-0a1b2c3d4e5f"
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
                        name = "VALIDATION_ERROR_SIGNUP_TOKEN",
                        description = "signupToken 누락 또는 빈 값",
                        value = """
                            {
                              "success": false,
                              "code": "VALIDATION_ERROR",
                              "message": "signupToken 을 입력해주세요.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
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
            description = "인증 실패",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(
                        name = "INVALID_SIGNUP_TOKEN",
                        description = "가입 토큰 만료, 사용 완료, 존재하지 않음",
                        value = """
                            {
                              "success": false,
                              "code": "INVALID_SIGNUP_TOKEN",
                              "message": "가입 시간이 만료됐습니다. 다시 로그인해주세요.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "UNAUTHORIZED",
                        description = "잘못된 AT 헤더를 붙인 경우",
                        value = """
                            {
                              "success": false,
                              "code": "UNAUTHORIZED",
                              "message": "인증이 필요합니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    )
                }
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
    public @interface SignUpDoc {}

    /**
     * 토큰 재발급 API 문서
     */
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @Operation(
        summary = "토큰 재발급",
        description = """
            Refresh Token 으로 새 Access Token, Refresh Token 을 발급한다. AT 를 붙이지 않는다.

            - 보낸 Refresh Token 은 삭제되므로 응답의 새 토큰으로 교체해서 저장해야 한다
            - 로그인 세션은 유지되고 만료가 60일 연장된다 (새 RT 도 60일)
            - 여러 API 가 동시에 401 을 받아도 재발급은 한 번만 호출해야 한다
            - 실패(INVALID_REFRESH_TOKEN)하면 다시 로그인. 다른 기기에서 로그인했거나 탈퇴한 경우에도 실패한다
            """
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "재발급 성공",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "SUCCESS",
                    value = """
                        {
                          "success": true,
                          "data": {
                            "accessToken": "eyJhbGciOiJIUzI1NiJ9...",
                            "refreshToken": "b2c3d4e5-f6a7-4b8c-9d0e-1f2a3b4c5d6e"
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
                        name = "VALIDATION_ERROR",
                        description = "refreshToken 누락 또는 빈 값",
                        value = """
                            {
                              "success": false,
                              "code": "VALIDATION_ERROR",
                              "message": "refreshToken 을 입력해주세요.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "BAD_REQUEST",
                        description = "JSON 형식 오류 또는 Body 누락",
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
            description = "인증 실패",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(
                        name = "INVALID_REFRESH_TOKEN",
                        description = "RT 만료, 없음, 이미 사용, 다른 기기 로그인, 탈퇴",
                        value = """
                            {
                              "success": false,
                              "code": "INVALID_REFRESH_TOKEN",
                              "message": "유효하지 않은 Refresh Token 입니다. 다시 로그인해주세요.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "UNAUTHORIZED",
                        description = "잘못된 AT 헤더를 붙인 경우",
                        value = """
                            {
                              "success": false,
                              "code": "UNAUTHORIZED",
                              "message": "인증이 필요합니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    )
                }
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
    public @interface ReissueDoc {}
}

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
 * 신고 API Swagger 문서
 */
public class ReportApiDocumentation {

    /**
     * AI 답 신고 API 문서
     */
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @Operation(
        summary = "AI 답 신고",
        description = "AI 답 메시지를 신고한다. messageId 는 메시지 보내기 응답 또는 작품 열기의 messages[].messageId (ASSISTANT) 를 쓴다. Body 는 없다",
        security = @SecurityRequirement(name = "bearerAuth")
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "신고 성공",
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
            responseCode = "400",
            description = "잘못된 요청",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "BAD_REQUEST",
                    description = "messageId 가 숫자가 아님",
                    value = """
                        {
                          "success": false,
                          "code": "BAD_REQUEST",
                          "message": "잘못된 요청입니다.",
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "401",
            description = "AT 없음, 만료, 다른 기기 로그인",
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
            description = "리소스 없음",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(
                        name = "MESSAGE_NOT_FOUND",
                        description = "존재하지 않는 메시지",
                        value = """
                            {
                              "success": false,
                              "code": "MESSAGE_NOT_FOUND",
                              "message": "메시지를 찾을 수 없습니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "NOT_FOUND",
                        description = "존재하지 않는 요청 경로 (인증 필터 통과 시)",
                        value = """
                            {
                              "success": false,
                              "code": "NOT_FOUND",
                              "message": "요청한 리소스를 찾을 수 없습니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    )
                }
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
    public @interface ReportMessageDoc {}
}

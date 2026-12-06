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
 * 채팅 API Swagger 문서
 */
public class ChatApiDocumentation {

    /**
     * 메시지 보내기 API 문서
     */
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @Operation(
        summary = "메시지 보내기",
        description = """
            작품 캐릭터에게 메시지를 보내고 AI 답을 받는다. 메시지 1개당 코인 1개를 쓴다.

            - 메시지는 1~200자
            - AI 답은 첫 줄이 *...* 이면 narration 으로, 나머지 줄은 lines 로 나뉜다. 지문만 오면 lines 는 빈 배열이다
            - 코인은 답을 받았을 때만 차감된다. AI 오류(422, 502)면 메시지도 저장되지 않고 코인도 그대로다 → 다시 시도 API 호출
            - 응답을 못 받았으면(네트워크 끊김 등) 다시 시도 API 를 호출한다. 이미 저장된 답이 있으면 코인 차감 없이 그 답을 준다
            """,
        security = @SecurityRequirement(name = "bearerAuth")
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "답 받기 성공",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "SUCCESS",
                    value = """
                        {
                          "success": true,
                          "data": {
                            "coin": 29,
                            "lines": [
                              "들었어요? 비어 있대요. 서운하네요, 나한테 먼저 물어보면 되는데.",
                              "서연 씨, 지금 통화하던 손이 떨리는 것 같아요."
                            ],
                            "messageId": 2,
                            "narration": "신호음이 길게 이어지다 졸린 목소리가 받는다. 403호는 2년째 비어 있다는 말만 남기고 전화가 끊긴다. 그 순간 문 너머의 노크도 멈춘다."
                          },
                          "timestamp": "2026-12-06T17:20:07"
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
                        name = "VALIDATION_ERROR_MESSAGE",
                        description = "메시지 누락 또는 공백",
                        value = """
                            {
                              "success": false,
                              "code": "VALIDATION_ERROR",
                              "message": "메시지를 입력해주세요.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "VALIDATION_ERROR_MESSAGE_LENGTH",
                        description = "메시지 200자 초과",
                        value = """
                            {
                              "success": false,
                              "code": "VALIDATION_ERROR",
                              "message": "메시지는 200자 이하로 입력해주세요.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "BAD_REQUEST",
                        description = "JSON 형식 오류, Body 누락, storyId 가 숫자가 아님",
                        value = """
                            {
                              "success": false,
                              "code": "BAD_REQUEST",
                              "message": "잘못된 요청입니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "INSUFFICIENT_COIN",
                        description = "코인 부족 또는 코인 지갑 없음",
                        value = """
                            {
                              "success": false,
                              "code": "INSUFFICIENT_COIN",
                              "message": "코인이 부족합니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "PROFILE_NOT_COMPLETED",
                        description = "사용자의 이름이 없음",
                        value = """
                            {
                              "success": false,
                              "code": "PROFILE_NOT_COMPLETED",
                              "message": "내 설정에서 이름을 먼저 정해주세요.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    )
                }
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
                        name = "STORY_NOT_FOUND",
                        description = "존재하지 않는 작품",
                        value = """
                            {
                              "success": false,
                              "code": "STORY_NOT_FOUND",
                              "message": "스토리를 찾을 수 없습니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "USER_NOT_FOUND",
                        description = "AT 의 사용자가 없음",
                        value = """
                            {
                              "success": false,
                              "code": "USER_NOT_FOUND",
                              "message": "사용자를 찾을 수 없습니다.",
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
            responseCode = "422",
            description = "AI 가 답을 거절함 (메시지 저장 X, 코인 차감 X)",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "AI_REFUSED",
                    value = """
                        {
                          "success": false,
                          "code": "AI_REFUSED",
                          "message": "AI가 답변할 수 없는 요청입니다.",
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
        ),
        @ApiResponse(
            responseCode = "502",
            description = "AI 응답 실패 (메시지 저장 X, 코인 차감 X)",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(
                        name = "AI_API_ERROR",
                        description = "AI API 호출 실패",
                        value = """
                            {
                              "success": false,
                              "code": "AI_API_ERROR",
                              "message": "AI 응답을 받지 못했습니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "AI_EMPTY_RESPONSE",
                        description = "AI 가 빈 답을 보냄",
                        value = """
                            {
                              "success": false,
                              "code": "AI_EMPTY_RESPONSE",
                              "message": "AI가 빈 답변을 보냈습니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    )
                }
            )
        )
    })
    public @interface SendMessageDoc {}

    /**
     * 다시 시도 API 문서
     */
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @Operation(
        summary = "다시 시도",
        description = """
            메시지 보내기가 실패했거나 응답을 못 받았을 때 같은 메시지로 다시 시도한다. 응답은 메시지 보내기와 같다.

            - lastMessageId: 마지막으로 받은 AI 답의 messageId. 받은 답이 하나도 없으면(첫 메시지 실패) null
            - 서버에 이미 답이 저장돼 있으면(응답만 못 받은 경우) 코인 차감 없이 그 답을 준다
            - 저장된 답이 없으면(AI 실패) 메시지 보내기와 똑같이 보내고 코인 1개를 쓴다
            """,
        security = @SecurityRequirement(name = "bearerAuth")
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "답 받기 성공",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "SUCCESS",
                    value = """
                        {
                          "success": true,
                          "data": {
                            "coin": 29,
                            "lines": [
                              "들었어요? 비어 있대요. 서운하네요, 나한테 먼저 물어보면 되는데.",
                              "서연 씨, 지금 통화하던 손이 떨리는 것 같아요."
                            ],
                            "messageId": 2,
                            "narration": "신호음이 길게 이어지다 졸린 목소리가 받는다. 403호는 2년째 비어 있다는 말만 남기고 전화가 끊긴다. 그 순간 문 너머의 노크도 멈춘다."
                          },
                          "timestamp": "2026-12-06T17:20:07"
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
                        name = "VALIDATION_ERROR_MESSAGE",
                        description = "메시지 누락 또는 공백",
                        value = """
                            {
                              "success": false,
                              "code": "VALIDATION_ERROR",
                              "message": "메시지를 입력해주세요.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "VALIDATION_ERROR_MESSAGE_LENGTH",
                        description = "메시지 200자 초과",
                        value = """
                            {
                              "success": false,
                              "code": "VALIDATION_ERROR",
                              "message": "메시지는 200자 이하로 입력해주세요.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "BAD_REQUEST",
                        description = "JSON 형식 오류, Body 누락, storyId 또는 lastMessageId 가 숫자가 아님",
                        value = """
                            {
                              "success": false,
                              "code": "BAD_REQUEST",
                              "message": "잘못된 요청입니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "INSUFFICIENT_COIN",
                        description = "코인 부족 또는 코인 지갑 없음",
                        value = """
                            {
                              "success": false,
                              "code": "INSUFFICIENT_COIN",
                              "message": "코인이 부족합니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "PROFILE_NOT_COMPLETED",
                        description = "사용자의 이름이 없음",
                        value = """
                            {
                              "success": false,
                              "code": "PROFILE_NOT_COMPLETED",
                              "message": "내 설정에서 이름을 먼저 정해주세요.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    )
                }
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
                        name = "STORY_NOT_FOUND",
                        description = "존재하지 않는 작품",
                        value = """
                            {
                              "success": false,
                              "code": "STORY_NOT_FOUND",
                              "message": "스토리를 찾을 수 없습니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "USER_NOT_FOUND",
                        description = "AT 의 사용자가 없음",
                        value = """
                            {
                              "success": false,
                              "code": "USER_NOT_FOUND",
                              "message": "사용자를 찾을 수 없습니다.",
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
            responseCode = "422",
            description = "AI 가 답을 거절함 (메시지 저장 X, 코인 차감 X)",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    name = "AI_REFUSED",
                    value = """
                        {
                          "success": false,
                          "code": "AI_REFUSED",
                          "message": "AI가 답변할 수 없는 요청입니다.",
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
        ),
        @ApiResponse(
            responseCode = "502",
            description = "AI 응답 실패 (메시지 저장 X, 코인 차감 X)",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(
                        name = "AI_API_ERROR",
                        description = "AI API 호출 실패",
                        value = """
                            {
                              "success": false,
                              "code": "AI_API_ERROR",
                              "message": "AI 응답을 받지 못했습니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "AI_EMPTY_RESPONSE",
                        description = "AI 가 빈 답을 보냄",
                        value = """
                            {
                              "success": false,
                              "code": "AI_EMPTY_RESPONSE",
                              "message": "AI가 빈 답변을 보냈습니다.",
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    )
                }
            )
        )
    })
    public @interface RetryMessageDoc {}
}

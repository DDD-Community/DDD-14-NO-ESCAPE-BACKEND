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
 * 작품 API Swagger 문서
 */
public class StoryApiDocumentation {

    /**
     * 홈 작품 목록 API 문서
     */
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @Operation(
        summary = "홈 작품 목록",
        description = """
            홈 화면의 보유 코인과 작품 목록을 조회한다. 작품은 팀이 정한 노출 순서대로 온다.

            - AT 는 선택이다. 없으면 게스트로 보고 coin 은 0
            - AT 를 붙였는데 잘못된 토큰이면 401(UNAUTHORIZED)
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
                            "coin": 27,
                            "stories": [
                              {
                                "id": 1,
                                "title": "403호",
                                "intro": "비어 있다던 옆집에서 매일 새벽 3시, 노크 소리가 나요.",
                                "coverImage": "https://pub-9532daed430f4935b59ee4d76448c18a.r2.dev/w01_403.png"
                              },
                              {
                                "id": 2,
                                "title": "모르는 번호",
                                "intro": "새벽 3시 12분, 내 이름을 아는 번호에서 문자가 와요",
                                "coverImage": "https://pub-9532daed430f4935b59ee4d76448c18a.r2.dev/w02_number.png"
                              },
                              {
                                "id": 3,
                                "title": "야간 자율학습",
                                "intro": "혼자 남은 교실, 출석부에 없는 학생이 대답해요",
                                "coverImage": "https://pub-9532daed430f4935b59ee4d76448c18a.r2.dev/w03_classroom.png"
                              },
                              {
                                "id": 4,
                                "title": "4층 엘리베이터",
                                "intro": "4층에서 멈춘 엘리베이터, 문이 한 뼘만 열려 있어요",
                                "coverImage": "https://pub-9532daed430f4935b59ee4d76448c18a.r2.dev/w04_elevator.png"
                              },
                              {
                                "id": 5,
                                "title": "마을 우물",
                                "intro": "마을 사람들이 밤마다 우물에 무언가를 던져요",
                                "coverImage": "https://pub-9532daed430f4935b59ee4d76448c18a.r2.dev/w05_well.png"
                              }
                            ]
                          },
                          "timestamp": "2026-12-05T01:00:00"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "401",
            description = "잘못된 AT 헤더",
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
                        name = "WALLET_NOT_FOUND",
                        description = "로그인한 사용자의 코인 지갑이 없음",
                        value = """
                            {
                              "success": false,
                              "code": "WALLET_NOT_FOUND",
                              "message": "코인 지갑을 찾을 수 없습니다.",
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
    public @interface GetStoriesDoc {}

    /**
     * 작품 열기 API 문서
     */
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @Operation(
        summary = "작품 열기",
        description = """
            홈에서 작품을 눌러 채팅 화면에 들어갈 때 호출한다. 첫 장면(지문, 대사, 선택지)과 대화 기록을 준다.

            - AT 는 선택이다. 없으면 게스트로 보고 coin 은 0, messages 는 빈 배열, 첫 대사의 {이름} 은 "유저"
            - AT 를 붙였는데 잘못된 토큰이면 401(UNAUTHORIZED)
            - messages 는 USER, ASSISTANT 모두 첫 줄이 *...* 이면 narration 으로, 나머지 줄은 lines 로 나뉜다
            - 지문만 있는 메시지는 narration 만 있고 lines 는 빈 배열이다. 이때는 말풍선 없이 지문만 보여준다
            """,
        security = @SecurityRequirement(name = "bearerAuth")
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "조회 성공",
            content = @Content(
                mediaType = "application/json",
                examples = {
                    @ExampleObject(
                        name = "대화 기록 있음",
                        description = "로그인 사용자, 대화 기록 있음",
                        value = """
                            {
                              "success": true,
                              "data": {
                                "title": "403호",
                                "coin": 27,
                                "firstNarration": "새벽 3시. 비어 있다던 403호 쪽에서 오늘도 노크 소리가 난다. 똑, 똑. 이번엔 우리 집 현관이다.",
                                "firstLines": ["서윤 씨, 자요? 나 알잖아요. 문 좀 열어 줘요."],
                                "choices": ["누구세요? 하고 묻는다", "현관 렌즈로 밖을 본다", "관리실에 전화를 건다"],
                                "messages": [
                                  {
                                    "messageId": 11,
                                    "role": "USER",
                                    "narration": "현관 렌즈로 밖을 본다",
                                    "lines": []
                                  },
                                  {
                                    "messageId": 12,
                                    "role": "ASSISTANT",
                                    "narration": "렌즈 너머 복도는 텅 비어 있다. 그런데 노크 소리는 멈추지 않는다.",
                                    "lines": ["거기서 보면 안 보여요, 서윤 씨.", "조금만 더 가까이 와 봐요."]
                                  }
                                ]
                              },
                              "timestamp": "2026-12-05T01:00:00"
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "게스트",
                        description = "AT 없음",
                        value = """
                            {
                              "success": true,
                              "data": {
                                "title": "403호",
                                "coin": 0,
                                "firstNarration": "새벽 3시. 비어 있다던 403호 쪽에서 오늘도 노크 소리가 난다. 똑, 똑. 이번엔 우리 집 현관이다.",
                                "firstLines": ["유저 씨, 자요? 나 알잖아요. 문 좀 열어 줘요."],
                                "choices": ["누구세요? 하고 묻는다", "현관 렌즈로 밖을 본다", "관리실에 전화를 건다"],
                                "messages": []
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
                        name = "BAD_REQUEST",
                        description = "storyId 가 숫자가 아님",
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
                        name = "PROFILE_NOT_COMPLETED",
                        description = "로그인한 사용자의 이름이 없음",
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
            description = "잘못된 AT 헤더",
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
                        name = "WALLET_NOT_FOUND",
                        description = "로그인한 사용자의 코인 지갑이 없음",
                        value = """
                            {
                              "success": false,
                              "code": "WALLET_NOT_FOUND",
                              "message": "코인 지갑을 찾을 수 없습니다.",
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
    public @interface OpenStoryDoc {}
}

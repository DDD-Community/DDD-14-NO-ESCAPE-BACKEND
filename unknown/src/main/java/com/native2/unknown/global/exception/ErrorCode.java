package com.native2.unknown.global.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * API 에러 코드 정의
 */
@Getter
@AllArgsConstructor
public enum ErrorCode {

    // 400 BAD_REQUEST
    BAD_REQUEST(HttpStatus.BAD_REQUEST, "BAD_REQUEST", "잘못된 요청입니다."),
    VALIDATION_ERROR(HttpStatus.BAD_REQUEST, "VALIDATION_ERROR", "요청 값이 유효하지 않습니다."),

    // 401 UNAUTHORIZED
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "UNAUTHORIZED", "인증이 필요합니다."),

    // 403 FORBIDDEN
    FORBIDDEN(HttpStatus.FORBIDDEN, "FORBIDDEN", "접근 권한이 없습니다."),

    // 404 NOT_FOUND
    NOT_FOUND(HttpStatus.NOT_FOUND, "NOT_FOUND", "요청한 리소스를 찾을 수 없습니다."),

    // 405 METHOD_NOT_ALLOWED
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "METHOD_NOT_ALLOWED", "지원하지 않는 HTTP 메서드입니다."),

    // 409 CONFLICT
    CONFLICT(HttpStatus.CONFLICT, "CONFLICT", "요청이 현재 리소스 상태와 충돌합니다."),

    // 415 UNSUPPORTED_MEDIA_TYPE
    UNSUPPORTED_MEDIA_TYPE(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "UNSUPPORTED_MEDIA_TYPE", "지원하지 않는 Content-Type 입니다."),

    // 500 INTERNAL_SERVER_ERROR
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_SERVER_ERROR", "서버 내부 오류가 발생했습니다."),

    // 인증 관련 에러
    INVALID_ID_TOKEN(HttpStatus.UNAUTHORIZED, "INVALID_ID_TOKEN", "유효하지 않은 소셜 로그인 토큰입니다."),
    UNSUPPORTED_LOGIN_TYPE(HttpStatus.BAD_REQUEST, "UNSUPPORTED_LOGIN_TYPE", "지원하지 않는 로그인 방식입니다."),
    INVALID_REFRESH_TOKEN(HttpStatus.UNAUTHORIZED, "INVALID_REFRESH_TOKEN", "유효하지 않은 Refresh Token 입니다. 다시 로그인해주세요."),
    INVALID_SIGNUP_TOKEN(HttpStatus.UNAUTHORIZED, "INVALID_SIGNUP_TOKEN", "가입 시간이 만료됐습니다. 다시 로그인해주세요."),

    // 사용자 관련 에러
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "USER_NOT_FOUND", "사용자를 찾을 수 없습니다."),
    PROFILE_NOT_COMPLETED(HttpStatus.BAD_REQUEST, "PROFILE_NOT_COMPLETED", "내 설정에서 이름을 먼저 정해주세요."),

    // 코인 관련 에러
    INSUFFICIENT_COIN(HttpStatus.BAD_REQUEST, "INSUFFICIENT_COIN", "코인이 부족합니다."),
    WALLET_NOT_FOUND(HttpStatus.NOT_FOUND, "WALLET_NOT_FOUND", "코인 지갑을 찾을 수 없습니다."),

    // 스토리 관련 에러
    STORY_NOT_FOUND(HttpStatus.NOT_FOUND, "STORY_NOT_FOUND", "스토리를 찾을 수 없습니다."),

    // 채팅 관련 에러
    CHAT_ROOM_NOT_FOUND(HttpStatus.NOT_FOUND, "CHAT_ROOM_NOT_FOUND", "채팅방을 찾을 수 없습니다."),
    MESSAGE_NOT_FOUND(HttpStatus.NOT_FOUND, "MESSAGE_NOT_FOUND", "메시지를 찾을 수 없습니다."),

    // AI 관련 에러
    AI_API_ERROR(HttpStatus.BAD_GATEWAY, "AI_API_ERROR", "AI 응답을 받지 못했습니다."),
    AI_REFUSED(HttpStatus.UNPROCESSABLE_ENTITY, "AI_REFUSED", "AI가 답변할 수 없는 요청입니다."),
    AI_EMPTY_RESPONSE(HttpStatus.BAD_GATEWAY, "AI_EMPTY_RESPONSE", "AI가 빈 답변을 보냈습니다.");

    /**
     * 상태 코드
     */
    private final HttpStatus status;

    /**
     * 에러 코드
     */
    private final String code;

    /**
     * 에러 메시지
     */
    private final String message;
}

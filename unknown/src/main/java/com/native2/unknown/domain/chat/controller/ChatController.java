package com.native2.unknown.domain.chat.controller;

import com.native2.unknown.domain.chat.dto.request.RetryMessageRequest;
import com.native2.unknown.domain.chat.dto.request.SendMessageRequest;
import com.native2.unknown.domain.chat.dto.response.SendMessageResponse;
import com.native2.unknown.domain.chat.service.RetryMessageUseCase;
import com.native2.unknown.domain.chat.service.SendMessageUseCase;
import com.native2.unknown.global.response.ApiResponse;
import com.native2.unknown.global.security.UserPrincipal;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 채팅 API
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/stories/{storyId}")
public class ChatController {

    private final SendMessageUseCase sendMessageUseCase;
    private final RetryMessageUseCase retryMessageUseCase;

    @PostMapping("/messages")
    public ApiResponse<SendMessageResponse> sendMessage(
        @PathVariable Long storyId,
        @AuthenticationPrincipal UserPrincipal principal,
        @Valid @RequestBody SendMessageRequest request
    ) {
        return ApiResponse.success(sendMessageUseCase.execute(principal.userId(), storyId, request.getMessage()));
    }

    @PostMapping("/messages/retry")
    public ApiResponse<SendMessageResponse> retryMessage(
        @PathVariable Long storyId,
        @AuthenticationPrincipal UserPrincipal principal,
        @Valid @RequestBody RetryMessageRequest request
    ) {
        return ApiResponse.success(retryMessageUseCase.execute(principal.userId(), storyId, request));
    }
}

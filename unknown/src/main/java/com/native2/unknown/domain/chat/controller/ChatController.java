package com.native2.unknown.domain.chat.controller;

import com.native2.unknown.domain.chat.dto.request.RetryMessageRequest;
import com.native2.unknown.domain.chat.dto.request.SendMessageRequest;
import com.native2.unknown.domain.chat.dto.response.SendMessageResponse;
import com.native2.unknown.domain.chat.service.RetryMessageUseCase;
import com.native2.unknown.domain.chat.service.SendMessageUseCase;
import com.native2.unknown.global.documentation.ChatApiDocumentation;
import com.native2.unknown.global.response.ApiResponse;
import com.native2.unknown.global.security.UserPrincipal;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Chat", description = "메시지 보내기, 다시 시도")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/stories/{storyId}")
public class ChatController {

    private final SendMessageUseCase sendMessageUseCase;
    private final RetryMessageUseCase retryMessageUseCase;

    @ChatApiDocumentation.SendMessageDoc
    @PostMapping("/messages")
    public ApiResponse<SendMessageResponse> sendMessage(
        @Parameter(description = "작품 id", example = "1") @PathVariable Long storyId,
        @AuthenticationPrincipal UserPrincipal principal,
        @Valid @RequestBody SendMessageRequest request
    ) {
        return ApiResponse.success(sendMessageUseCase.execute(principal.userId(), storyId, request.getMessage()));
    }

    @ChatApiDocumentation.RetryMessageDoc
    @PostMapping("/messages/retry")
    public ApiResponse<SendMessageResponse> retryMessage(
        @Parameter(description = "작품 id", example = "1") @PathVariable Long storyId,
        @AuthenticationPrincipal UserPrincipal principal,
        @Valid @RequestBody RetryMessageRequest request
    ) {
        return ApiResponse.success(retryMessageUseCase.execute(principal.userId(), storyId, request));
    }
}

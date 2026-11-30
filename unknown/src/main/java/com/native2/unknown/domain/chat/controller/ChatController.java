package com.native2.unknown.domain.chat.controller;

import com.native2.unknown.domain.chat.dto.request.SendMessageRequest;
import com.native2.unknown.domain.chat.dto.response.SendMessageResponse;
import com.native2.unknown.domain.chat.service.SendMessageUseCase;
import com.native2.unknown.global.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 채팅 API
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/stories/{storyId}")
public class ChatController {

    private final SendMessageUseCase sendMessageUseCase;

    @PostMapping("/messages")
    public ApiResponse<SendMessageResponse> sendMessage(
        @PathVariable Long storyId,
        @RequestParam Long userId,
        @Valid @RequestBody SendMessageRequest request
    ) {
        return ApiResponse.success(sendMessageUseCase.execute(userId, storyId, request));
    }
}

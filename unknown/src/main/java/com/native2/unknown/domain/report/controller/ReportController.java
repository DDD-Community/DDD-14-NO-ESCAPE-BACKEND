package com.native2.unknown.domain.report.controller;

import com.native2.unknown.domain.report.service.ReportMessageUseCase;
import com.native2.unknown.global.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 신고 API
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/messages/{messageId}")
public class ReportController {

    private final ReportMessageUseCase reportMessageUseCase;

    @PostMapping("/reports")
    public ApiResponse<Void> reportMessage(@PathVariable Long messageId) {
        reportMessageUseCase.execute(messageId);
        return ApiResponse.success();
    }
}

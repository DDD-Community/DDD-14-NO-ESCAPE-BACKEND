package com.native2.unknown.domain.report.controller;

import com.native2.unknown.domain.report.service.ReportMessageUseCase;
import com.native2.unknown.global.documentation.ReportApiDocumentation;
import com.native2.unknown.global.response.ApiResponse;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 신고 API
 */
@Tag(name = "Report", description = "AI 답 신고")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/messages/{messageId}")
public class ReportController {

    private final ReportMessageUseCase reportMessageUseCase;

    @ReportApiDocumentation.ReportMessageDoc
    @PostMapping("/reports")
    public ApiResponse<Void> reportMessage(
        @Parameter(description = "신고할 AI 답 메시지 id", example = "12") @PathVariable Long messageId
    ) {
        reportMessageUseCase.execute(messageId);
        return ApiResponse.success();
    }
}

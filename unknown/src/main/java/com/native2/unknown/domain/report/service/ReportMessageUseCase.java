package com.native2.unknown.domain.report.service;

import com.native2.unknown.domain.chat.entity.Message;
import com.native2.unknown.domain.chat.repository.MessageRepository;
import com.native2.unknown.domain.report.entity.Report;
import com.native2.unknown.domain.report.repository.ReportRepository;
import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * AI 답 신고
 */
@Service
@RequiredArgsConstructor
public class ReportMessageUseCase {

    private final MessageRepository messageRepository;
    private final ReportRepository reportRepository;

    public void execute(Long messageId) {
        Message message = messageRepository.findById(messageId)
            .orElseThrow(() -> new BusinessException(ErrorCode.MESSAGE_NOT_FOUND));

        reportRepository.save(Report.builder().message(message).build());
    }
}

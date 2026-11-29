package com.native2.unknown.external.claude;

import com.anthropic.client.AnthropicClient;
import com.anthropic.errors.AnthropicException;
import com.anthropic.models.beta.messages.BetaCacheControlEphemeral;
import com.anthropic.models.beta.messages.BetaContentBlock;
import com.anthropic.models.beta.messages.BetaMessage;
import com.anthropic.models.beta.messages.BetaOutputConfig;
import com.anthropic.models.beta.messages.BetaStopReason;
import com.anthropic.models.beta.messages.BetaTextBlockParam;
import com.anthropic.models.beta.messages.MessageCreateParams;
import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Claude API 호출 클라이언트 (기획서 7절)
 * - system 전체(공통 지시문 + 작품 블록 + 주인공 블록)는 프롬프트 캐시
 * - temperature / top_p / top_k, thinking, assistant 프리필은 보내지 않음 (이 모델에서 400)
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ClaudeClient {

    /**
     * 답이 150자 안팎이라 넉넉함
     */
    private static final long MAX_TOKENS = 1024L;

    private final AnthropicClient anthropicClient;

    @Value("${anthropic.model}")
    private String model;

    /**
     * 프롬프트를 보내고 Claude 의 답 원문을 반환
     *
     * @param system      system 프롬프트 전체 (공통 지시문 + 작품 블록 + 주인공 블록, 캐시됨)
     * @param userMessage 유저 메시지
     * @return Claude 답 원문
     */
    public String ask(String system, String userMessage) {
        MessageCreateParams params = MessageCreateParams.builder()
            .model(model)
            .maxTokens(MAX_TOKENS)
            .outputConfig(BetaOutputConfig.builder()
                .effort(BetaOutputConfig.Effort.MEDIUM)
                .build())
            .systemOfBetaTextBlockParams(List.of(
                BetaTextBlockParam.builder()
                    .text(system)
                    .cacheControl(BetaCacheControlEphemeral.builder().build())
                    .build()))
            .addUserMessage(userMessage)
            .build();

        BetaMessage response;
        try {
            response = anthropicClient.beta().messages().create(params);
        } catch (AnthropicException e) {
            log.error("Claude API call failed", e);
            throw new BusinessException(ErrorCode.AI_API_ERROR);
        }

        log.info("Claude usage: input={}, output={}",
            response.usage().inputTokens(),
            response.usage().outputTokens());

        if (response.stopReason().filter(BetaStopReason.REFUSAL::equals).isPresent()) {
            response.stopDetails().ifPresentOrElse(
                details -> log.warn(
                        "Claude refused the request: category={}, explanation={}",
                        details.category(),
                        details.explanation()),
                () -> log.warn("Claude refused the request"));
            throw new BusinessException(ErrorCode.AI_REFUSED);
        }

        // 응답 content 에는 글 블록 앞에 생각 블록이 올 수 있어서, 글 블록만 골라서 이어 붙인다
        return response.content().stream()
            .filter(BetaContentBlock::isText)
            .map(block -> block.asText().text())
            .collect(Collectors.joining());
    }
}

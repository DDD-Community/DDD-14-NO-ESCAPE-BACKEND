package com.native2.unknown.global.config;

import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import java.time.Duration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Claude API 설정
 * API 키는 환경변수(ANTHROPIC_API_KEY)로 관리
 */
@Configuration
public class ClaudeConfig {

    /**
     * 기획서: 30초 넘으면 답 실패 처리
     */
    private static final Duration TIMEOUT = Duration.ofSeconds(30);

    @Value("${anthropic.api-key}")
    private String apiKey;

    /**
     * Anthropic API 클라이언트
     * 재시도하면 30초 제한을 넘기므로 SDK 자동 재시도는 끈다
     *
     * @return AnthropicClient 객체
     */
    @Bean
    public AnthropicClient anthropicClient() {
        return AnthropicOkHttpClient.builder()
            .apiKey(apiKey)
            .timeout(TIMEOUT)
            .maxRetries(0)
            .build();
    }
}

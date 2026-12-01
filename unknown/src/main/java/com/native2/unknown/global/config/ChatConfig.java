package com.native2.unknown.global.config;

import com.anthropic.models.messages.OutputConfig;
import java.time.Duration;
import org.springframework.ai.anthropic.AnthropicChatOptions;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.session.DefaultSessionService;
import org.springframework.ai.session.EventFilter;
import org.springframework.ai.session.InMemorySessionRepository;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Claude 채팅 설정
 */
@Configuration
@EnableScheduling
public class ChatConfig {

    // 프롬프트에 넣는 최근 대화 (20턴 = 40개)
    private static final int MAX_EVENTS = 40;

    // 마지막 대화 후 이 시간이 지나면 기억을 지운다
    private static final Duration SESSION_TTL = Duration.ofDays(1);

    @Bean
    SessionService sessionService() {
        return DefaultSessionService.builder()
            .sessionRepository(InMemorySessionRepository.builder().build())
            .defaultTimeToLive(SESSION_TTL)
            .build();
    }

    @Bean
    ChatClient chatClient(ChatModel chatModel, SessionService sessionService) {
        return ChatClient.builder(chatModel)
            .defaultOptions(AnthropicChatOptions.builder().effort(OutputConfig.Effort.MEDIUM))
            .defaultAdvisors(SessionAdvisors.builder(sessionService)
                .memory(memory -> memory.eventFilter(EventFilter.lastN(MAX_EVENTS)))
                .build())
            .build();
    }
}

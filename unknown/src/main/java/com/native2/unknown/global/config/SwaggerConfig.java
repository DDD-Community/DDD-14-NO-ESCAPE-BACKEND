package com.native2.unknown.global.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger/OpenAPI 설정
 */
@Configuration
public class SwaggerConfig {

    /**
     * OpenAPI 3.0 문서 설정
     *
     * @return OpenAPI 객체
     */
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
            .info(apiInfo())
            // Swagger UI 의 Authorize 버튼에 Access Token 을 넣으면 Authorization: Bearer 헤더로 전송
            .components(new Components().addSecuritySchemes("bearerAuth", new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")));
    }

    /**
     * API 문서의 기본 정보 생성
     *
     * @return 제목, 설명, 버전이 포함된 Info 객체
     */
    private Info apiInfo() {
        return new Info()
            .title("UNKNOWN API")
            .description("UNKNOWM 백엔드 API 문서")
            .version("1.0.0");
    }
}

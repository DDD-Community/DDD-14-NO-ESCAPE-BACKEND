package com.native2.unknown.global.security;

import java.util.List;
import java.util.Objects;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

/**
 * 검증이 끝난 JWT 를 UserPrincipal 로 변환
 * 서명, 만료 검증은 JwtDecoder 가 먼저 처리
 */
@Component
public class UserPrincipalConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        UserPrincipal principal = new UserPrincipal(Long.valueOf(Objects.requireNonNull(jwt.getSubject())));
        return new UsernamePasswordAuthenticationToken(principal, jwt, List.of());
    }
}

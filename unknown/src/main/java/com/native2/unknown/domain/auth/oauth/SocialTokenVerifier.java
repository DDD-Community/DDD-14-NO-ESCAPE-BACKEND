package com.native2.unknown.domain.auth.oauth;

import com.native2.unknown.domain.user.entity.LoginType;

/**
 * 소셜 로그인 토큰 검증
 */
public interface SocialTokenVerifier {

    LoginType loginType();

    SocialUserInfo verify(String idToken);
}

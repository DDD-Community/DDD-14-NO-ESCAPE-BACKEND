package com.native2.unknown.domain.auth.oauth;

import com.native2.unknown.domain.user.entity.LoginType;

/**
 * 소셜 로그인 검증 결과
 */
public record SocialUserInfo(LoginType loginType, String providerId, String email) {
}

package com.native2.unknown.domain.auth.repository;

import com.native2.unknown.domain.auth.oauth.SocialUserInfo;
import com.native2.unknown.domain.user.entity.LoginType;
import java.time.Duration;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

/**
 * 가입 대기 저장소 (Redis)
 * 소셜 로그인은 됐지만 아직 내 설정(이름, 성별)을 안 한 사용자의 소셜 정보를 잠깐 보관
 * signup:{signupToken} → {loginType}:{providerId}:{email} (TTL 1시간)
 */
@Repository
@RequiredArgsConstructor
public class PendingSignupRepository {

    private static final String KEY_PREFIX = "signup:";
    private static final String SEPARATOR = ":";
    private static final Duration EXPIRATION = Duration.ofHours(1);

    private final StringRedisTemplate redisTemplate;

    /**
     * 소셜 정보를 저장하고 가입 토큰을 돌려준다
     */
    public String save(SocialUserInfo info) {
        String signupToken = UUID.randomUUID().toString();
        String email = info.email() == null ? "" : info.email();
        String value = info.loginType().name() + SEPARATOR + info.providerId() + SEPARATOR + email;
        redisTemplate.opsForValue().set(key(signupToken), value, EXPIRATION);
        return signupToken;
    }

    /**
     * 가입 토큰을 꺼내면서 삭제 (한 번만 사용 가능)
     */
    public Optional<SocialUserInfo> findAndDelete(String signupToken) {
        return Optional.ofNullable(redisTemplate.opsForValue().getAndDelete(key(signupToken)))
                .map(value -> value.split(SEPARATOR, 3))
                .filter(parts -> parts.length == 3)
                .map(parts -> new SocialUserInfo(
                        LoginType.valueOf(parts[0]), parts[1], parts[2].isEmpty() ? null : parts[2]));
    }

    private String key(String signupToken) {
        return KEY_PREFIX + signupToken;
    }
}

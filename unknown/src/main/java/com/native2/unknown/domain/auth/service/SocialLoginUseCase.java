package com.native2.unknown.domain.auth.service;

import com.native2.unknown.domain.auth.dto.request.SocialLoginRequest;
import com.native2.unknown.domain.auth.dto.response.LoginResponse;
import com.native2.unknown.domain.auth.oauth.SocialTokenVerifier;
import com.native2.unknown.domain.auth.oauth.SocialUserInfo;
import com.native2.unknown.domain.auth.repository.RefreshTokenRepository;
import com.native2.unknown.domain.user.entity.LoginType;
import com.native2.unknown.domain.user.entity.User;
import com.native2.unknown.domain.user.repository.UserRepository;
import com.native2.unknown.domain.user.service.SignUpUseCase;
import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import com.native2.unknown.global.security.JwtProvider;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

/**
 * 소셜 로그인
 * idToken 검증 → 유저 조회 (없으면 가입) → 자체 토큰(AT, RT) 발급
 */
@Service
@RequiredArgsConstructor
public class SocialLoginUseCase {

    private final List<SocialTokenVerifier> verifiers;
    private final UserRepository userRepository;
    private final SignUpUseCase signUpUseCase;
    private final JwtProvider jwtProvider;
    private final RefreshTokenRepository refreshTokenRepository;

    public LoginResponse execute(LoginType loginType, SocialLoginRequest request) {
        SocialUserInfo info = findVerifier(loginType).verify(request.getIdToken());

        User user = userRepository.findByLoginTypeAndProviderId(info.loginType(), info.providerId())
                .orElse(null);
        boolean newUser = user == null;
        if (newUser) {
            user = signUp(info, request.getTermsAgreed());
        }

        String accessToken = jwtProvider.createAccessToken(user.getId());
        String refreshToken = UUID.randomUUID().toString();
        refreshTokenRepository.save(refreshToken, user.getId());

        return LoginResponse.of(accessToken, refreshToken, newUser, user.isProfileCompleted());
    }

    private SocialTokenVerifier findVerifier(LoginType loginType) {
        return verifiers.stream()
                .filter(verifier -> verifier.loginType() == loginType)
                .findFirst()
                .orElseThrow(() -> new BusinessException(ErrorCode.UNSUPPORTED_LOGIN_TYPE));
    }

    private User signUp(SocialUserInfo info, Boolean termsAgreed) {
        try {
            return signUpUseCase.execute(info.loginType(), info.providerId(), info.email(), termsAgreed);
        } catch (DataIntegrityViolationException e) {
            return userRepository.findByLoginTypeAndProviderId(info.loginType(), info.providerId())
                    .orElseThrow(() -> e);
        }
    }
}

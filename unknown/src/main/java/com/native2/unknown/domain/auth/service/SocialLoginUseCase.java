package com.native2.unknown.domain.auth.service;

import com.native2.unknown.domain.auth.dto.request.SocialLoginRequest;
import com.native2.unknown.domain.auth.dto.response.LoginResponse;
import com.native2.unknown.domain.auth.oauth.SocialTokenVerifier;
import com.native2.unknown.domain.auth.oauth.SocialUserInfo;
import com.native2.unknown.domain.auth.repository.PendingSignupRepository;
import com.native2.unknown.domain.auth.service.TokenIssuer.Tokens;
import com.native2.unknown.domain.user.entity.LoginType;
import com.native2.unknown.domain.user.repository.UserRepository;
import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class SocialLoginUseCase {

    private final List<SocialTokenVerifier> verifiers;
    private final UserRepository userRepository;
    private final PendingSignupRepository pendingSignupRepository;
    private final TokenIssuer tokenIssuer;

    public LoginResponse execute(LoginType loginType, SocialLoginRequest request) {
        SocialUserInfo info = findVerifier(loginType).verify(request.getIdToken());

        return userRepository.findByLoginTypeAndProviderId(info.loginType(), info.providerId())
                .map(user -> {
                    Tokens tokens = tokenIssuer.issueNewSession(user.getId());
                    return LoginResponse.loggedIn(user.getId(), tokens.accessToken(), tokens.refreshToken());
                })
                .orElseGet(() -> LoginResponse.signupRequired(pendingSignupRepository.save(info)));
    }

    private SocialTokenVerifier findVerifier(LoginType loginType) {
        return verifiers.stream()
                .filter(verifier -> verifier.loginType() == loginType)
                .findFirst()
                .orElseThrow(() -> new BusinessException(ErrorCode.UNSUPPORTED_LOGIN_TYPE));
    }
}

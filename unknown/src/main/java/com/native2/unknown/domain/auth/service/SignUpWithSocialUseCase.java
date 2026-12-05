package com.native2.unknown.domain.auth.service;

import com.native2.unknown.domain.auth.dto.request.SignUpRequest;
import com.native2.unknown.domain.auth.dto.response.LoginResponse;
import com.native2.unknown.domain.auth.oauth.SocialUserInfo;
import com.native2.unknown.domain.auth.repository.PendingSignupRepository;
import com.native2.unknown.domain.auth.service.TokenIssuer.Tokens;
import com.native2.unknown.domain.user.entity.User;
import com.native2.unknown.domain.user.repository.UserRepository;
import com.native2.unknown.domain.user.service.SignUpUseCase;
import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class SignUpWithSocialUseCase {

    private final PendingSignupRepository pendingSignupRepository;
    private final UserRepository userRepository;
    private final SignUpUseCase signUpUseCase;
    private final TokenIssuer tokenIssuer;

    public LoginResponse execute(SignUpRequest request) {
        SocialUserInfo info = pendingSignupRepository.findAndDelete(request.getSignupToken())
                .orElseThrow(() -> new BusinessException(ErrorCode.INVALID_SIGNUP_TOKEN));

        User user = signUp(info, request);
        Tokens tokens = tokenIssuer.issueNewSession(user.getId());
        return LoginResponse.loggedIn(user.getId(), tokens.accessToken(), tokens.refreshToken());
    }


    private User signUp(SocialUserInfo info, SignUpRequest request) {
        return userRepository.findByLoginTypeAndProviderId(info.loginType(), info.providerId())
                .orElseGet(() -> {
                    try {
                        return signUpUseCase.execute(info.loginType(), info.providerId(), info.email(),
                                request.getName().strip(), request.getGender());
                    } catch (DataIntegrityViolationException e) {
                        return userRepository.findByLoginTypeAndProviderId(info.loginType(), info.providerId())
                                .orElseThrow(() -> e);
                    }
                });
    }
}

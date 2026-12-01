package com.native2.unknown.domain.auth.service;

import com.native2.unknown.domain.auth.dto.request.ReissueTokenRequest;
import com.native2.unknown.domain.auth.dto.response.TokenResponse;
import com.native2.unknown.domain.auth.repository.LoginSessionRepository;
import com.native2.unknown.domain.auth.repository.RefreshTokenRepository;
import com.native2.unknown.domain.auth.repository.RefreshTokenRepository.Owner;
import com.native2.unknown.domain.auth.service.TokenIssuer.Tokens;
import com.native2.unknown.domain.user.repository.UserRepository;
import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 토큰 재발급
 * RT 확인 (한 번만 사용 가능) → 현재 세션인지 확인 (다른 기기에서 로그인했으면 실패) → 새 AT, RT 발급
 */
@Service
@RequiredArgsConstructor
public class ReissueTokenUseCase {

    private final RefreshTokenRepository refreshTokenRepository;
    private final LoginSessionRepository loginSessionRepository;
    private final UserRepository userRepository;
    private final TokenIssuer tokenIssuer;

    public TokenResponse execute(ReissueTokenRequest request) {
        Owner owner = refreshTokenRepository.findAndDelete(request.getRefreshToken())
                .orElseThrow(() -> new BusinessException(ErrorCode.INVALID_REFRESH_TOKEN));

        boolean valid = loginSessionRepository.isCurrent(owner.userId(), owner.sessionId())
                && userRepository.existsById(owner.userId());
        if (!valid) {
            throw new BusinessException(ErrorCode.INVALID_REFRESH_TOKEN);
        }

        Tokens tokens = tokenIssuer.reissue(owner.userId(), owner.sessionId());
        return TokenResponse.of(tokens.accessToken(), tokens.refreshToken());
    }
}

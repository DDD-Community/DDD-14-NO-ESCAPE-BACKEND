package com.native2.unknown.domain.auth.service;

import com.native2.unknown.domain.auth.dto.request.ReissueTokenRequest;
import com.native2.unknown.domain.auth.dto.response.TokenResponse;
import com.native2.unknown.domain.auth.repository.RefreshTokenRepository;
import com.native2.unknown.domain.auth.service.TokenIssuer.Tokens;
import com.native2.unknown.domain.user.repository.UserRepository;
import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 토큰 재발급
 * RT 확인 → 탈퇴 여부 확인 → 새 AT, RT 발급 (기존 RT 는 삭제, 한 번만 사용 가능)
 */
@Service
@RequiredArgsConstructor
public class ReissueTokenUseCase {

    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;
    private final TokenIssuer tokenIssuer;

    public TokenResponse execute(ReissueTokenRequest request) {
        Long userId = refreshTokenRepository.findUserIdAndDelete(request.getRefreshToken())
                .orElseThrow(() -> new BusinessException(ErrorCode.INVALID_REFRESH_TOKEN));

        boolean active = userRepository.findById(userId)
                .filter(user -> !user.isWithdrawn())
                .isPresent();
        if (!active) {
            throw new BusinessException(ErrorCode.INVALID_REFRESH_TOKEN);
        }

        Tokens tokens = tokenIssuer.issue(userId);
        return TokenResponse.of(tokens.accessToken(), tokens.refreshToken());
    }
}

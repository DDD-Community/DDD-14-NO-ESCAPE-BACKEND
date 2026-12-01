package com.native2.unknown.domain.user.service;

import com.native2.unknown.domain.user.dto.response.MyInfoResponse;
import com.native2.unknown.domain.user.repository.UserRepository;
import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 내 정보 조회
 */
@Service
@RequiredArgsConstructor
public class GetMyInfoUseCase {

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public MyInfoResponse execute(Long userId) {
        return userRepository.findById(userId)
                .map(MyInfoResponse::from)
                .orElseThrow(() -> new BusinessException(ErrorCode.UNAUTHORIZED));
    }
}

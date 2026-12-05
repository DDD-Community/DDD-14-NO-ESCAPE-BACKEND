package com.native2.unknown.domain.user.service;

import com.native2.unknown.domain.user.entity.Gender;
import com.native2.unknown.domain.user.entity.LoginType;
import com.native2.unknown.domain.user.entity.User;
import com.native2.unknown.domain.user.repository.UserRepository;
import com.native2.unknown.domain.wallet.entity.CoinWallet;
import com.native2.unknown.domain.wallet.repository.CoinWalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class SignUpUseCase {

    private final UserRepository userRepository;
    private final CoinWalletRepository coinWalletRepository;

    @Value("${coin.signup-amount}")
    private int signupCoinAmount;

    @Transactional
    public User execute(LoginType loginType, String providerId, String email, String name, Gender gender) {
        User user = userRepository.saveAndFlush(User.builder()
                .loginType(loginType)
                .providerId(providerId)
                .email(email)
                .name(name)
                .gender(gender)
                .build());

        CoinWallet wallet = CoinWallet.builder()
                .user(user)
                .build();
        wallet.charge(signupCoinAmount);
        coinWalletRepository.save(wallet);

        return user;
    }
}

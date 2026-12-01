package com.native2.unknown.domain.user.repository;

import com.native2.unknown.domain.user.entity.LoginType;
import com.native2.unknown.domain.user.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByLoginTypeAndProviderId(LoginType loginType, String providerId);
}

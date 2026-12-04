package com.native2.unknown.domain.user.repository;

import com.native2.unknown.domain.user.entity.LoginType;
import com.native2.unknown.domain.user.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByLoginTypeAndProviderId(LoginType loginType, String providerId);

    @Modifying
    @Query("delete from User u where u.id = :userId")
    void deleteAllByUserId(@Param("userId") Long userId);
}

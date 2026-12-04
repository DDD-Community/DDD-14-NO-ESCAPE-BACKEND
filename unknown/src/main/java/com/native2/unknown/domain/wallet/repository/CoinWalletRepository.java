package com.native2.unknown.domain.wallet.repository;

import com.native2.unknown.domain.wallet.entity.CoinWallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CoinWalletRepository extends JpaRepository<CoinWallet, Long> {

    @Modifying
    @Query("delete from CoinWallet w where w.id = :userId")
    void deleteAllByUserId(@Param("userId") Long userId);
}

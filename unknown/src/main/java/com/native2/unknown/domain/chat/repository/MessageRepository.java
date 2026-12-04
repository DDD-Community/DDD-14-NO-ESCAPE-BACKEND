package com.native2.unknown.domain.chat.repository;

import com.native2.unknown.domain.chat.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MessageRepository extends JpaRepository<Message, Long> {

    @Modifying
    @Query("delete from Message m where m.chatRoom.id in "
            + "(select c.id from ChatRoom c where c.user.id = :userId)")
    void deleteAllByUserId(@Param("userId") Long userId);
}

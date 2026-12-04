package com.native2.unknown.domain.chat.repository;

import com.native2.unknown.domain.chat.entity.ChatRoom;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long> {

    Optional<ChatRoom> findByUserIdAndStoryId(Long userId, Long storyId);

    @Modifying
    @Query("delete from ChatRoom c where c.user.id = :userId")
    void deleteAllByUserId(@Param("userId") Long userId);
}

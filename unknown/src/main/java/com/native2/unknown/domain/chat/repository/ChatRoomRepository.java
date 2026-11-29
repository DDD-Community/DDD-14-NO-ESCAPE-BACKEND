package com.native2.unknown.domain.chat.repository;

import com.native2.unknown.domain.chat.entity.ChatRoom;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long> {

    Optional<ChatRoom> findByUserIdAndStoryId(Long userId, Long storyId);
}

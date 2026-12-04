package com.native2.unknown.domain.chat.repository;

import com.native2.unknown.domain.chat.entity.Message;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message, Long> {

    /**
     * 유저 + 작품의 전체 메시지 (오래된 순, 채팅방이 없으면 빈 리스트)
     */
    List<Message> findAllByChatRoomUserIdAndChatRoomStoryIdOrderByIdAsc(Long userId, Long storyId);

    /**
     * 유저 + 작품의 최근 40개 (20턴, 최신 순)
     */
    List<Message> findTop40ByChatRoomUserIdAndChatRoomStoryIdOrderByIdDesc(Long userId, Long storyId);
}

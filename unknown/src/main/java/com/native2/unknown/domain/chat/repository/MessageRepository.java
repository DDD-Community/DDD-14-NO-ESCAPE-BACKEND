package com.native2.unknown.domain.chat.repository;

import com.native2.unknown.domain.chat.entity.Message;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MessageRepository extends JpaRepository<Message, Long> {

    @Modifying
    @Query("delete from Message m where m.chatRoom.id in "
            + "(select c.id from ChatRoom c where c.user.id = :userId)")
    void deleteAllByUserId(@Param("userId") Long userId);

    /**
     * 유저 + 작품의 전체 메시지 (오래된 순, 채팅방이 없으면 빈 리스트)
     */
    List<Message> findAllByChatRoomUserIdAndChatRoomStoryIdOrderByIdAsc(Long userId, Long storyId);

    /**
     * 유저 + 작품의 최근 40개 (20턴, 최신 순)
     */
    List<Message> findTop40ByChatRoomUserIdAndChatRoomStoryIdOrderByIdDesc(Long userId, Long storyId);

    /**
     * 유저 + 작품에서 id 다음 메시지 2개 (유저 메시지 + AI 답, 오래된 순)
     */
    List<Message> findTop2ByChatRoomUserIdAndChatRoomStoryIdAndIdGreaterThanOrderByIdAsc(
        Long userId, Long storyId, Long id);
}

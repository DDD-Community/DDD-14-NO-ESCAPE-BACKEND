package com.native2.unknown.domain.chat.service;

import com.native2.unknown.domain.chat.dto.request.SendMessageRequest;
import com.native2.unknown.domain.chat.dto.response.SendMessageResponse;
import com.native2.unknown.domain.chat.entity.ChatRoom;
import com.native2.unknown.domain.chat.entity.Message;
import com.native2.unknown.domain.chat.entity.MessageRole;
import com.native2.unknown.domain.chat.prompt.StoryPromptBuilder;
import com.native2.unknown.domain.chat.repository.ChatRoomRepository;
import com.native2.unknown.domain.chat.repository.MessageRepository;
import com.native2.unknown.domain.story.entity.Story;
import com.native2.unknown.domain.story.repository.StoryRepository;
import com.native2.unknown.domain.user.entity.User;
import com.native2.unknown.domain.user.repository.UserRepository;
import com.native2.unknown.external.claude.ClaudeClient;
import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 메시지 보내기
 * 기획서 프롬프트(공통 지시문 + 작품 블록 + 주인공)를 조립해서 Claude 에 보내고,
 * 내 글과 AI 답 원문을 DB 에 저장한 뒤, 답을 narration + lines 로 나눠서 돌려준다
 */
@Service
@RequiredArgsConstructor
public class SendMessageUseCase {

    /**
     * 앞뒤가 별표로 감싸진 줄. 별표가 두 개여도 읽는다
     */
    private static final Pattern NARRATION = Pattern.compile("^\\*+(.+?)\\*+$");

    private final UserRepository userRepository;
    private final StoryRepository storyRepository;
    private final ChatRoomRepository chatRoomRepository;
    private final MessageRepository messageRepository;
    private final StoryPromptBuilder promptBuilder;
    private final ClaudeClient claudeClient;

    public SendMessageResponse execute(Long userId, Long storyId, SendMessageRequest request) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        Story story = storyRepository.findById(storyId)
            .orElseThrow(() -> new BusinessException(ErrorCode.STORY_NOT_FOUND));

        String answer = claudeClient.ask(
            promptBuilder.buildSystem(story, user.getName(), user.getGender()),
            request.getMessage());

        // 빈 답이면 저장하지 않고 에러로 끝낸다 (대화방도, 내 글도 남기지 않는다)
        if (answer.isBlank()) {
            throw new BusinessException(ErrorCode.AI_EMPTY_RESPONSE);
        }

        // 내 글과 AI 답 원문을 DB 에 저장한다
        // 첫 메시지면 대화방이 아직 없으므로 이때 만든다 (Claude 호출이 실패하면 여기까지 오지 않는다)
        ChatRoom chatRoom = chatRoomRepository.findByUserIdAndStoryId(userId, storyId)
            .orElseGet(() -> chatRoomRepository.save(ChatRoom.builder().user(user).story(story).build()));

        messageRepository.save(Message.builder()
            .chatRoom(chatRoom)
            .role(MessageRole.USER)
            .content(request.getMessage())
            .build());
        messageRepository.save(Message.builder()
            .chatRoom(chatRoom)
            .role(MessageRole.ASSISTANT)
            .content(answer)
            .build());

        return parse(answer);
    }

    /**
     * AI 답 원문을 narration + lines 로 나눈다
     * 답 형식은 prompts/common.txt 의 '답 형식' 과 같다. 1줄: *상황 묘사*, 2줄부터: 대사 (한 줄에 하나, 표시 없음)
     * 형식이 맞지 않아도 에러로 보지 않고 있는 그대로 돌려준다 (형식 오류 재시도 등 실패 처리는 나중에)
     * 빈 답은 호출 전에 걸러야 한다 (answer 가 공백뿐이면 rows.getFirst() 에서 예외가 난다)
     */
    private SendMessageResponse parse(String answer) {
        List<String> rows = answer.lines()
            .map(String::strip)
            .filter(row -> !row.isEmpty())
            .toList();

        Matcher narration = NARRATION.matcher(rows.getFirst());
        if (narration.matches()) {
            return SendMessageResponse.from(narration.group(1).strip(), List.copyOf(rows.subList(1, rows.size())));
        }
        return SendMessageResponse.from(null, rows);
    }
}

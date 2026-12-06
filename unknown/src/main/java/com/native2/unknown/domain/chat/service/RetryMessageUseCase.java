package com.native2.unknown.domain.chat.service;

import com.native2.unknown.domain.chat.dto.request.RetryMessageRequest;
import com.native2.unknown.domain.chat.dto.response.SendMessageResponse;
import com.native2.unknown.domain.chat.entity.Message;
import com.native2.unknown.domain.chat.repository.MessageRepository;
import com.native2.unknown.domain.wallet.entity.CoinWallet;
import com.native2.unknown.domain.wallet.repository.CoinWalletRepository;
import com.native2.unknown.global.exception.BusinessException;
import com.native2.unknown.global.exception.ErrorCode;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 답 실패 후 다시 시도
 * 마지막으로 받은 메시지 다음에 답이 이미 저장돼 있으면(응답만 못 받은 경우) 그 답을 주고, 없으면 메시지 전송과 똑같이 보낸다
 */
@Service
@RequiredArgsConstructor
public class RetryMessageUseCase {

    private static final Pattern NARRATION = Pattern.compile("^\\*+(.+?)\\*+$");

    private final MessageRepository messageRepository;
    private final CoinWalletRepository coinWalletRepository;
    private final SendMessageUseCase sendMessageUseCase;

    public SendMessageResponse execute(Long userId, Long storyId, RetryMessageRequest request) {

        // 받은 메시지가 없으면(첫 메시지 실패) 채팅방 처음부터 본다
        long after = request.getLastMessageId() == null ? 0L : request.getLastMessageId();

        // 내 채팅방에서 마지막으로 받은 메시지 바로 다음 2개 = [유저 메시지, AI 답]
        List<Message> next = messageRepository
            .findTop2ByChatRoomUserIdAndChatRoomStoryIdAndIdGreaterThanOrderByIdAsc(userId, storyId, after);

        // 같은 메시지가 이미 저장돼 있으면 응답만 못 받은 것 → 저장된 답을 준다 (코인 차감 X)
        if (next.size() == 2 && next.get(0).getContent().equals(request.getMessage())) {
            CoinWallet coin = coinWalletRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.INSUFFICIENT_COIN));
            return parse(next.get(1).getId(), next.get(1).getContent(), coin.getBalance());
        }

        // 저장된 답이 없으면(AI 실패) 메시지 전송과 똑같이 보낸다
        return sendMessageUseCase.execute(userId, storyId, request.getMessage());
    }

    // 답 파싱
    private SendMessageResponse parse(Long messageId, String answer, int coin) {
        List<String> rows = answer.lines()
            .map(String::strip)
            .filter(row -> !row.isEmpty())
            .toList();

        Matcher narration = NARRATION.matcher(rows.getFirst());
        if (narration.matches()) {
            return SendMessageResponse.from(messageId, narration.group(1).strip(),
                List.copyOf(rows.subList(1, rows.size())), coin);
        }
        return SendMessageResponse.from(messageId, null, rows, coin);
    }
}

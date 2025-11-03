package com.example.websocket.controller;

import com.example.websocket.dto.ChatMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatController {
    // SimpMessagingTemplate: 서버가 직접 특정 구독자에게 메시지를 전송할 수 있도록 도와주는 유틸리티 클래스
    private final SimpMessagingTemplate messagingTemplate; // 메시지 전송 도구

    @MessageMapping("/chat.send") // 클라이언트의 /pub/chat.send 요청 처리
    public void sendMessage(ChatMessage message) {
        messagingTemplate.convertAndSend("/sub/chat/room" + message.roomId(), message);
    }
}

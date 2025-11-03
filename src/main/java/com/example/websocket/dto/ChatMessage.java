package com.example.websocket.dto;

public record ChatMessage(
        String roomId, // 채팅방 ID
        String sender, // 보낸 사람
        String message // 메시지 내용
) {
}

package com.example.websocket.config;

import com.example.websocket.interceptor.StompChannelInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@RequiredArgsConstructor
@EnableWebSocketMessageBroker // STOMP 활성화
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
    private final StompChannelInterceptor stompChannelInterceptor;

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // 클라이언트가 연결할 WebSocket 엔드포인트 정의
        registry.addEndpoint("/ws-stomp") // 클라이언트가 최초 연결 시 사용하는 엔드포인트
                .setAllowedOriginPatterns("*") // CORS 허용
                .withSockJS(); // SockJS fallback 지원(클라이언트가 webSocket을 지원하지 않을 경우, fallback을 사용하여 연결 유지 지원)
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // 메시지 발행(Publish) 경로 prefix
        registry.setApplicationDestinationPrefixes("/pub"); // pub: 클라이언트가 서버로 메시지를 보낼 때 사용하는 prefix

        // 구독(Subscribe) 경로 prefix
        registry.enableSimpleBroker("/sub"); // sub: 서버가 클라이언트로 메시지를 보낼 때 사용하는 prefix
    }

    @Override
    public void configureClientInboundChannel(ChannelRegistration registry) {
        // WebSocket을 통해 들어오는 클라이언트의 인바운드 메시지를 처리하는 채널에 인터셉터를 추가하는 역할
        // 인바운드 메시지 = 클라이언트 -> 서버로 오는 데이터
        registry.interceptors(stompChannelInterceptor);
        // STOMP 메시지가 클라이언트 -> stompChannelInterceptor -> 서버
        // stompChannelInterceptor에서 클라이언트가 보낸 메시지를 서버에서 받기 전에 가로채서 공통적인 전처리 로직(주로 인증/권한 검사)을 수행
    }
}

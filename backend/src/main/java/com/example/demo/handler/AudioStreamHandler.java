package com.example.demo.handler;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.BinaryMessage;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import java.util.Random;

@Component
public class AudioStreamHandler extends TextWebSocketHandler {

    private final Random random = new Random();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        System.out.println("Client Connected: " + session.getId());
    }

    @Override
    protected void handleBinaryMessage(WebSocketSession session, BinaryMessage message) {
        // Mocking the Gemini API Response mechanism
        // In a real scenario, bytes would be piped to WebClient here.
        if (random.nextInt(30) == 1) { // Randomly send a "response"
            try {
                String mockResponse = generateMockResponse();
                session.sendMessage(new TextMessage(mockResponse));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private String generateMockResponse() {
        String[] phrases = {
            "Processing audio...",
            "Vocals detected.",
            "Transcription in progress.",
            "Visualizer sync is stable.",
            "Fullstack Link Active."
        };
        return phrases[random.nextInt(phrases.length)];
    }
}
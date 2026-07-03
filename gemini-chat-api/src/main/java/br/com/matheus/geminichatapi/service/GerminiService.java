package br.com.matheus.geminichatapi.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class GerminiService {
    
    private final ChatClient chatClient;

    public String ask(String message) {
        var response = chatClient
                .prompt()
                .user(message)
                .call()
                .content();
        log.info("Response from Gemini API: {}", response);
        return response;
    }

}

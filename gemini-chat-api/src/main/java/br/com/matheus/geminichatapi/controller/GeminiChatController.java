package br.com.matheus.geminichatapi.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.matheus.geminichatapi.service.GerminiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("api/google/genai")
@RequiredArgsConstructor
public class GeminiChatController {

    private final GerminiService germiniService;

    @PostMapping("/question")
    public String ask(@RequestBody String message) {
        return germiniService.ask(message);
    }

}

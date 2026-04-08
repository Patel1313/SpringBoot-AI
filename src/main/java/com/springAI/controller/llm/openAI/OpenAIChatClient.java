package com.springAI.controller.llm.openAI;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/v1/openai/client")
@CrossOrigin("*")
@Slf4j
public class OpenAIChatClient
{
    private ChatClient chatClient;

    public OpenAIChatClient(OpenAiChatModel chatModel) {
        this.chatClient = ChatClient.create(chatModel);
    }

    @GetMapping("/")
    ResponseEntity<String> work(@RequestParam String prompt) {
        log.info("user entered prompt is {}.",prompt);
        String response = chatClient.prompt(prompt).call().content();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/v2")
    ResponseEntity<List<String>> workV2(@RequestParam String prompt) {
        log.info("user entered prompt is {}.",prompt);
        List<String> response = chatClient
                .prompt(prompt)
                .call()
                .entity(new ParameterizedTypeReference<>() {});
        log.info("output: {}", response);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

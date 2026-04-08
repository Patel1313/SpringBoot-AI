package com.springAI.controller.llm.openAI;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/openai")
@CrossOrigin("*")
@Slf4j
public class ChatModel
{
    @Autowired
    private OpenAiChatModel openAiChatModel;

    @GetMapping("/")
    ResponseEntity<String> welcomeNote(@RequestParam String prompt) {
        log.info("user entered prompt is {}.",prompt);
        String response = openAiChatModel.call(prompt);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

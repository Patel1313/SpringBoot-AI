package com.springAI.controller.llm.openAI;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/basic")
@CrossOrigin("*")
@Slf4j
public class BasicController
{
    @GetMapping("/")
    ResponseEntity<String> welcomeNote(@RequestParam String name) {
        log.info("user Added his input that is {}", name);
        return new ResponseEntity<>(String.format("Hi %s, Welcome to AI API..", name), HttpStatus.OK);
    }
}

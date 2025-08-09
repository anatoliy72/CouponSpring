package com.education.kafka.controller;

import com.education.kafka.service.dto.MessageRequest;
import com.education.kafka.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ExecutionException;


@RestController
@RequestMapping("/message")
@RequiredArgsConstructor
public class KafkaController {
    private final  MessageService messageService;
    @PostMapping
    public ResponseEntity<Object> sendMessage(@RequestBody MessageRequest messageRequest) {
        String message = null;
        ErrorMessage errorMessage;
        try {
            message = messageService.sendMessage(messageRequest);
        } catch (Exception e) {
            errorMessage = ErrorMessage.builder().errorMessage(e.getMessage()).build();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMessage);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }
}

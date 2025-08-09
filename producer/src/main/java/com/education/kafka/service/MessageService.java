package com.education.kafka.service;

import com.education.kafka.service.dto.MessageRequest;

import java.util.concurrent.ExecutionException;

public interface MessageService {
    String sendMessage(MessageRequest messageRequest) throws ExecutionException, InterruptedException;
}

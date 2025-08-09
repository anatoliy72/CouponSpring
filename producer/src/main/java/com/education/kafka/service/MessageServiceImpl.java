package com.education.kafka.service;

import com.education.kafka.service.dto.MessageRequest;
import com.education.kafka.service.event.MessageEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {

    private final HandlerExceptionResolver handlerExceptionResolver;
    private final KafkaTemplate<String, Object> kafkaTemplate;


    @Override
    public String sendMessage(MessageRequest messageRequest) throws ExecutionException, InterruptedException {

        messageRequest.setUuid(UUID.randomUUID().toString());

        MessageEvent even = MessageEvent.builder().messageRequest(messageRequest).build();

        SendResult<String, Object> future = kafkaTemplate.send("topic", even).get();

        log.info("ProducerRecord :{}", future.getProducerRecord().toString());

        return messageRequest.getUuid();
    }
}

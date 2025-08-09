package com.education.kafka;

import com.education.kafka.service.event.MessageEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;

@KafkaListener(topics = "topic", containerFactory = "kafkaListenerContainerFactory")
@Slf4j
public class Consumer {

    @KafkaHandler
    public void listen(MessageEvent message) {
       log.info(message.toString());
    }

}

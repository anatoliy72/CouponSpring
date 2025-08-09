package com.education.kafka.service.event;

import com.education.kafka.service.dto.MessageRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MessageEvent {

    MessageRequest messageRequest;
}

package com.education.kafka.service.dto;


import lombok.AllArgsConstructor;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MessageRequest {
    private String uuid;
    private Integer id;
    private Float priceFormat;

}

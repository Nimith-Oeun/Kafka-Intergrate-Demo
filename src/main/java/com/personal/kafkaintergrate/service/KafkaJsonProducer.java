package com.personal.kafkaintergrate.service;

import com.personal.kafkaintergrate.dto.JsonRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class KafkaJsonProducer {

    private final KafkaTemplate<String, JsonRequest> kafkaTemplate;

    public void sendJsonMessage(JsonRequest jsonRequest) {
        log.info(String.format("Sending JSON message to NimithJson topic: %s", jsonRequest));
        Message<JsonRequest> message = MessageBuilder
                .withPayload(jsonRequest)
                .setHeader(KafkaHeaders.TOPIC, "Nimith")
                .build();
        kafkaTemplate.send(message);
    }
}

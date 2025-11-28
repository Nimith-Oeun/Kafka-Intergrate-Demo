package com.personal.kafkaintergrate.rest;

import com.personal.kafkaintergrate.dto.JsonRequest;
import com.personal.kafkaintergrate.service.KafkaJsonProducer;
import com.personal.kafkaintergrate.service.KafkaProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/messages")
@RequiredArgsConstructor
public class Controller {

    private final KafkaProducer kafkaProducer;
    private final KafkaJsonProducer kafkaJsonProducer;

    @PostMapping("/publish")
    public ResponseEntity<?> publishMessage(@RequestBody String message) {
        kafkaProducer.sendMessage(message);
        return ResponseEntity.ok("Message published successfully");
    }

    @PostMapping("/publishJson")
    public ResponseEntity<?> publishJsonMessage(@RequestBody JsonRequest message) {
        kafkaJsonProducer.sendJsonMessage(message);
        return ResponseEntity.ok("Message Json published successfully");
    }
}

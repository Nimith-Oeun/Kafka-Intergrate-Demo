package com.personal.kafkaintergrate.service;

import com.personal.kafkaintergrate.dto.JsonRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import static java.lang.String.format;

@Service
@Slf4j
public class KafkaConsumer {

    /**
     * this is for String message consumption

    @KafkaListener(topics = "Nimith" , groupId = "myGroup")
    public void consumeMessage(String message) {

        log.info(format("Consuming message from Nimith topic:: %s" , message));

    }
    **/

    /// this is for JSON message consumption

    @KafkaListener(topics = "Nimith" , groupId = "myGroup")
    public void consumeJsonMessage(JsonRequest jsonRequest) {

        log.info(format("Consuming message from Nimith topic:: %s" , jsonRequest));

    }
}

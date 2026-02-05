package com.example.kafkademo.controllers;

import com.example.kafkademo.producer.MessageProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PublishController {

    private final MessageProducer producer;

    public PublishController(MessageProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/publish")
    public String publish(@RequestBody String message) {
        producer.send(message);
        return "Sent: " + message;
    }
}

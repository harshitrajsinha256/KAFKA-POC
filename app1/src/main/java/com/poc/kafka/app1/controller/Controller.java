package com.poc.kafka.app1.controller;

import com.poc.kafka.app1.service.KafkaProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/producer")
public class Controller {

    @Autowired
    KafkaProducer kafkaProducer;

    @GetMapping("/{message}")
    public String produce(@PathVariable String message) {
        kafkaProducer.sendMessage(message);
        return message;
    }
}

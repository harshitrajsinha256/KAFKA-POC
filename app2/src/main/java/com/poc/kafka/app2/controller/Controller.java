package com.poc.kafka.app2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/consumer")
public class Controller {

    @GetMapping("/consume")
    public String produce(@PathVariable String message) {

        return message;
    }
}

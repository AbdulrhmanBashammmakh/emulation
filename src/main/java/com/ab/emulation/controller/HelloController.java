package com.ab.emulation.controller;

import com.ab.emulation.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Autowired
    private MessageService messageService;

    @GetMapping("/hello")
    public String sayHello() {
        return messageService.getWelcomeMessage();
    }
}
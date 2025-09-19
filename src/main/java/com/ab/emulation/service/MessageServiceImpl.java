package com.ab.emulation.service;

import org.springframework.stereotype.Service;

@Service
public class MessageServiceImpl implements MessageService {
    
    @Override
    public String getWelcomeMessage() {
        return "Welcome to the Emulation Application!";
    }
}
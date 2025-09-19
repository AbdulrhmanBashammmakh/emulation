package com.ab.emulation.service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MessageServiceImplTest {

    private final MessageServiceImpl messageService = new MessageServiceImpl();

    @Test
    void getWelcomeMessage() {
        String welcomeMessage = messageService.getWelcomeMessage();
        assertNotNull(welcomeMessage);
        assertEquals("Welcome to the Emulation Application!", welcomeMessage);
    }
}
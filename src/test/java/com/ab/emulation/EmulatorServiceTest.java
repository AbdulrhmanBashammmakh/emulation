package com.ab.emulation;

import com.ab.emulation.dto.LoginResponseDTO;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class EmulatorServiceTest {

    @LocalServerPort
    private int port;

    private TestRestTemplate restTemplate = new TestRestTemplate();

    @Test
    public void testCarrierLoginEndpoint() {
        String url = "http://localhost:" + port + "/carrier/login";
        
        // Simple test to ensure the endpoint exists and returns a response
        ResponseEntity<String> response = restTemplate.postForEntity(url, 
            "{ \"token\": \"test\" }", String.class);
        
        assertEquals(200, response.getStatusCodeValue());
        assertTrue(response.getBody().contains("accessToken"));
    }

    @Test
    public void testYusurLoginEndpoint() {
        String url = "http://localhost:" + port + "/yusur/login";
        
        ResponseEntity<String> response = restTemplate.postForEntity(url, 
            "{ \"token\": \"test\" }", String.class);
        
        assertEquals(200, response.getStatusCodeValue());
        assertTrue(response.getBody().contains("accessToken"));
    }
}
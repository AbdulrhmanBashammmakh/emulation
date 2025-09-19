package com.ab.emulation.datagen;

import com.ab.emulation.datagen.dto.ShipmentRequest;
import com.ab.emulation.datagen.dto.ShipmentResponse;
import com.ab.emulation.datagen.dto.CancellationRequest;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ShipmentApiTest {
    
    private final RestTemplate restTemplate = new RestTemplate();
    private final String baseUrl = "http://localhost:8888/v1";
    private final String randomUrl = "http://localhost:8888/api/random";
    
    @Test
    void testCreateShipment() {
        // This test would be run when the application is running
        // For now, we'll just verify the DTOs work correctly
        ShipmentRequest request = new ShipmentRequest();
        request.setShipmentRef("TEST123");
        request.setCarrier("DHL");
        request.setServiceLevel("Express");
        
        assertNotNull(request.getShipmentRef());
        assertNotNull(request.getCarrier());
        assertNotNull(request.getServiceLevel());
    }
    
    @Test
    void testCancellationRequest() {
        CancellationRequest request = new CancellationRequest();
        request.setShipmentRef("TEST123");
        request.setReason("Customer request");
        
        assertNotNull(request.getShipmentRef());
        assertNotNull(request.getReason());
    }
}
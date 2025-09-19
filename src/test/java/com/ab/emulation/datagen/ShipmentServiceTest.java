package com.ab.emulation.datagen;

import com.ab.emulation.datagen.dto.ShipmentResponse;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ShipmentServiceTest {
    
    private final ShipmentService shipmentService = new ShipmentService();
    
    @Test
    void generateRandomShipment() {
        ShipmentResponse shipment = shipmentService.generateRandomShipment();
        
        assertNotNull(shipment);
        assertNotNull(shipment.getShipmentRef());
        assertNotNull(shipment.getCarrier());
        assertNotNull(shipment.getServiceLevel());
        assertNotNull(shipment.getStatus());
        assertNotNull(shipment.getCreatedDate());
        assertNotNull(shipment.getEstimatedDeliveryDate());
        assertNotNull(shipment.getTrackingInfo());
        assertNotNull(shipment.getLabelUrl());
    }
}
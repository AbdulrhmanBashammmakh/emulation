package com.ab.emulation.datagen;

import com.ab.emulation.datagen.dto.ShipmentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/random")
@CrossOrigin(origins = "*")
public class RandomShipmentController {
    
    @Autowired
    private ShipmentService shipmentService;
    
    @PostMapping("/shipments")
    public ShipmentResponse generateRandomShipment() {
        return shipmentService.generateRandomShipment();
    }
    
    @PostMapping("/shipments/{count}")
    public List<ShipmentResponse> generateRandomShipments(@PathVariable int count) {
        if (count > 1000) {
            throw new IllegalArgumentException("Count cannot exceed 1000");
        }
        
        List<ShipmentResponse> shipments = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            shipments.add(shipmentService.generateRandomShipment());
        }
        return shipments;
    }
}
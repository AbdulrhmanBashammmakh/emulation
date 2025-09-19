package com.ab.emulation.datagen;

import com.ab.emulation.datagen.dto.ShipmentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/webhook")
@CrossOrigin(origins = "*")
public class WebhookController {
    
    @Autowired
    private ShipmentService shipmentService;
    
    @PostMapping("/shipment/status")
    public ResponseEntity<String> handleShipmentStatusUpdate(@RequestHeader("X-API-Key") String apiKey,
                                                             @RequestBody Map<String, Object> payload) {
        // Validate API key
        if (apiKey == null || apiKey.isEmpty()) {
            return ResponseEntity.status(401).body("Unauthorized");
        }
        
        // Extract shipment reference and status from payload
        String shipmentRef = (String) payload.get("shipmentRef");
        String status = (String) payload.get("status");
        
        if (shipmentRef == null || status == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }
        
        // In a real implementation, you would update your database with the new status
        // For this example, we'll just log the update
        System.out.println("Webhook received: Shipment " + shipmentRef + " status updated to " + status);
        
        return ResponseEntity.ok("Status update processed successfully");
    }
}
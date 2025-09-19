package com.ab.emulation.datagen;

import com.ab.emulation.datagen.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1")
@CrossOrigin(origins = "*")
public class ShipmentController {
    
    @Autowired
    private ShipmentService shipmentService;
    
    @PostMapping("/shipments")
    public ResponseEntity<ShipmentResponse> createShipment(@RequestBody ShipmentRequest request,
                                                          @RequestHeader(value = "Authorization", required = false) String authorization,
                                                          @RequestHeader(value = "X-API-Key", required = false) String apiKey) {
        // Validate authentication
        if (!shipmentService.validateAuthentication(authorization, apiKey)) {
            return ResponseEntity.status(401).build();
        }
        
        ShipmentResponse response = shipmentService.createShipment(request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/shipments/{shipmentRef}")
    public ResponseEntity<ShipmentResponse> getShipmentStatus(@PathVariable String shipmentRef,
                                                              @RequestHeader(value = "Authorization", required = false) String authorization,
                                                              @RequestHeader(value = "X-API-Key", required = false) String apiKey) {
        // Validate authentication
        if (!shipmentService.validateAuthentication(authorization, apiKey)) {
            return ResponseEntity.status(401).build();
        }
        
        ShipmentResponse response = shipmentService.getShipmentStatus(shipmentRef);
        if (response == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/shipments/{shipmentRef}/label")
    public ResponseEntity<LabelResponse> getLabel(@PathVariable String shipmentRef,
                                                  @RequestHeader(value = "Authorization", required = false) String authorization,
                                                  @RequestHeader(value = "X-API-Key", required = false) String apiKey) {
        // Validate authentication
        if (!shipmentService.validateAuthentication(authorization, apiKey)) {
            return ResponseEntity.status(401).build();
        }
        
        LabelResponse response = shipmentService.getLabel(shipmentRef);
        if (response == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/shipments/cancel")
    public ResponseEntity<String> cancelShipment(@RequestBody CancellationRequest request,
                                                 @RequestHeader(value = "Authorization", required = false) String authorization,
                                                 @RequestHeader(value = "X-API-Key", required = false) String apiKey) {
        // Validate authentication
        if (!shipmentService.validateAuthentication(authorization, apiKey)) {
            return ResponseEntity.status(401).build();
        }
        
        boolean success = shipmentService.cancelShipment(request);
        if (success) {
            return ResponseEntity.ok("Cancellation request submitted successfully");
        } else {
            return ResponseEntity.badRequest().body("Cancellation request failed");
        }
    }
}
package com.ab.emulation.carrier;

import com.ab.emulation.dto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Controller that provides endpoints to emulate a real carrier API
 * These endpoints would be configured in the main aggregator's database
 * for a carrier like "DAL" with specific operation types and URLs
 */
@RestController
@CrossOrigin(origins = "*")
public class DAlEmulationController {

    private final CarrierEmulatorService carrierEmulatorService;

    public DAlEmulationController(CarrierEmulatorService carrierEmulatorService) {
        this.carrierEmulatorService = carrierEmulatorService;
    }

    // Login endpoint - would be configured as operationType=LOGIN
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequest) {
        LoginResponseDTO response = carrierEmulatorService.login(loginRequest);
        return ResponseEntity.ok(response);
    }

    // Create shipment endpoint - would be configured as operationType=CREATE_SHIPMENT
    @PostMapping("/shipments")
    public ResponseEntity<CreateShipmentResponseDTO> createShipment(@RequestBody CreateShipmentRequestDTO request) {
        CreateShipmentResponseDTO response = carrierEmulatorService.createShipment(request);
        return ResponseEntity.ok(response);
    }

    // Get shipment status endpoint - would be configured as operationType=GET_SHIPMENT_STATUS
    @GetMapping("/shipments/{shipmentId}")
    public ResponseEntity<GetShipmentInformationResponseDTO> getShipmentInformation(@PathVariable String shipmentId) {
        GetShipmentInformationResponseDTO response = carrierEmulatorService.getShipmentInformation(shipmentId);
        return ResponseEntity.ok(response);
    }

    // Get label endpoint - would be configured as operationType=GET_SHIPMENT_LABEL
    @GetMapping("/labels/{shipmentId}")
    public ResponseEntity<GetLabelResponseDTO> getLabel(@PathVariable String shipmentId) {
        GetLabelResponseDTO response = carrierEmulatorService.getLabel(shipmentId);
        return ResponseEntity.ok(response);
    }

    // Cancel shipment endpoint - would be configured as operationType=CANCEL_SHIPMENT
    @DeleteMapping("/shipments/{shipmentId}")
    public ResponseEntity<CancelShipmentResponseDTO> cancelShipment(@PathVariable String shipmentId) {
        // Create a request DTO for cancellation
        CancelShipmentRequestDTO request = CancelShipmentRequestDTO.builder()
                .shipmentRef(shipmentId)
                .cancellationType("CUSTOMER_REQUEST")
                .reason("Customer requested cancellation")
                .build();
        
        CancelShipmentResponseDTO response = carrierEmulatorService.cancelShipment(request);
        return ResponseEntity.ok(response);
    }

    // Send reminder endpoint - would be configured as operationType=SEND_REMINDER
    @PostMapping("/reminders")
    public ResponseEntity<Map<String, Object>> sendReminder(@RequestBody Object request) {
        Map<String, Object> response = carrierEmulatorService.sendReminder(request);
        return ResponseEntity.ok(response);
    }

    // Approve cancel shipment endpoint - would be configured as operationType=APPROVE_CANCAEL_SHIPMENT
    @PostMapping("/approve-cancel/{shipmentId}")
    public ResponseEntity<Map<String, Object>> approveCancel(@PathVariable String shipmentId) {
        Map<String, Object> response = carrierEmulatorService.notifyReturn(shipmentId); // Reusing for approve cancel
        return ResponseEntity.ok(response);
    }

    // Delivery notification endpoint - would be configured as operationType=DELIVERY_NOTIFICATION
    @PostMapping("/delivery-notifications")
    public ResponseEntity<Map<String, Object>> deliveryNotification(@RequestBody Object request) {
        Map<String, Object> response = carrierEmulatorService.notifyReturn(request); // Reusing for delivery notification
        return ResponseEntity.ok(response);
    }
}
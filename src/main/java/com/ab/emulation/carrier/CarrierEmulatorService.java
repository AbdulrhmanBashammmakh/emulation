package com.ab.emulation.carrier;

import com.ab.emulation.dto.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

@Service
public class CarrierEmulatorService {

    private static final Logger log = LoggerFactory.getLogger(CarrierEmulatorService.class);
    private final Random random = new Random();
    
    private final CarrierWebhookService carrierWebhookService;
    
    @Value("${aggregator.api.base-url:http://localhost:8081}")
    private String aggregatorBaseUrl;

    public CarrierEmulatorService(CarrierWebhookService carrierWebhookService) {
        this.carrierWebhookService = carrierWebhookService;
    }

    public LoginResponseDTO login(LoginRequestDTO loginRequest) {
        log.info("Login request received: {}", loginRequest);
        // Simulate login with a mock token
        String token = "mock-carrier-token-" + System.currentTimeMillis();
        LoginResponseDTO response = LoginResponseDTO.builder()
                .accessToken(token)
                .build();
        log.info("Login successful, token generated: {}", token);
        return response;
    }

    public CreateShipmentResponseDTO createShipment(CreateShipmentRequestDTO request) {
        log.info("Create shipment request received: {}", request != null ? "with data" : "null request");
        if (request != null) {
            log.info("Creating shipment for dropoff: {}", request.getDropoff() != null ? request.getDropoff().getName() : "unknown");
        }
        
        // Use the original shipment ID from the request if available, otherwise generate one
        String originalShipmentId = (request != null) ? request.getShipmentId() : null;
        String shipmentId = originalShipmentId != null ? originalShipmentId : "SHIP-" + System.currentTimeMillis();
        
        // The reference number should match what the aggregator expects - typically the shipment ID
        String referenceNumber = shipmentId;  // Use the shipment ID as the reference number for webhook
        String trackingUrl = "http://mock-carrier.com/tracking/" + shipmentId;

        CreateShipmentResponseDTO response = CreateShipmentResponseDTO.builder()
                .shipmentId(shipmentId)
                .referenceNumber(referenceNumber)
                .estimatedDeliveryTime("2-3 days")
                .trackingUrl(trackingUrl)
                .label("mock-label-data-for-" + shipmentId)
                .build();
        
        log.info("Shipment created successfully, ID: {}, reference: {}", shipmentId, referenceNumber);
        
        // Send a status update webhook to the aggregator for the new shipment
        try {
            carrierWebhookService.sendStatusUpdate(aggregatorBaseUrl, referenceNumber, 
                                                 "CREATED", "CREATED", "EMU", null, null);
            log.info("Webhook sent to aggregator for shipment: {} with status: CREATED", referenceNumber);
        } catch (Exception e) {
            log.error("Failed to send webhook to aggregator for shipment: {}", referenceNumber, e);
        }
        
        return response;
    }

    public GetLabelResponseDTO getLabel(String carrierShipmentId) {
        log.info("Get label request for shipment: {}", carrierShipmentId);
        // Generate mock label response
        GetLabelResponseDTO response = GetLabelResponseDTO.builder()
                .label("mock-label-data-for-" + carrierShipmentId)
                .format("PDF")
                .data("mock-data".getBytes()) // In real app, this would be actual label data
                .build();
        log.info("Label generated for shipment: {}", carrierShipmentId);
        return response;
    }

    public GetShipmentInformationResponseDTO getShipmentInformation(String carrierShipmentId) {
        log.info("Get shipment information request for: {}", carrierShipmentId);
        // Generate mock shipment information
        String[] statuses = {"PICKED_UP", "IN_TRANSIT", "OUT_FOR_DELIVERY", "DELIVERED"};
        String[] statusDescriptions = {
            "Package has been picked up by carrier",
            "Package is in transit", 
            "Package is out for delivery",
            "Package has been delivered"
        };

        int randomIndex = random.nextInt(statuses.length);
        String status = statuses[randomIndex];
        String description = statusDescriptions[randomIndex];

        // Generate random coordinates around Riyadh
        double latitude = 24.7136 + (random.nextDouble() - 0.5) * 0.1;
        double longitude = 46.6753 + (random.nextDouble() - 0.5) * 0.1;

        GetShipmentInformationResponseDTO response = GetShipmentInformationResponseDTO.builder()
                .shipmentId(carrierShipmentId)
                .referenceNumber("REF-" + carrierShipmentId.substring(0, Math.min(8, carrierShipmentId.length())))
                .statusCode(status)
                .statusDescription(description)
                .latitude(latitude)
                .longitude(longitude)
                .timestamp(Instant.now().toString())
                .build();
        
        log.info("Shipment information retrieved for: {}, status: {}, location: ({}, {})", 
                 carrierShipmentId, status, latitude, longitude);
        
        // Send a status update webhook to the aggregator
        String referenceNumber = response.getReferenceNumber();
        if (referenceNumber != null && referenceNumber.startsWith("REF-")) {
            // Extract the original shipment ID from the reference number
            String originalShipmentId = referenceNumber.substring(4); // Remove "REF-" prefix
            try {
                carrierWebhookService.sendStatusUpdateFromCarrierResponse(aggregatorBaseUrl, originalShipmentId, response);
                log.info("Webhook sent to aggregator for shipment: {}, status: {}", originalShipmentId, status);
            } catch (Exception e) {
                log.error("Failed to send webhook to aggregator for shipment: {}", originalShipmentId, e);
            }
        }
        
        return response;
    }

    public CancelShipmentResponseDTO cancelShipment(CancelShipmentRequestDTO request) {
        log.info("Cancel shipment request for: {}", request != null ? request.getShipmentRef() : "unknown shipment");
        
        // Generate mock cancellation response
        CancelShipmentResponseDTO response = CancelShipmentResponseDTO.builder()
                .shipmentRef(request != null ? request.getShipmentRef() : "unknown")
                .status("CANCELLED")
                .carrierMessage("Shipment cancelled successfully")
                .build();
        
        log.info("Shipment cancellation processed for: {}, status: {}", 
                request != null ? request.getShipmentRef() : "unknown", "CANCELLED");
        
        // Send a cancellation status update webhook to the aggregator
        if (request != null) {
            try {
                carrierWebhookService.sendStatusUpdate(aggregatorBaseUrl, request.getShipmentRef(), 
                                                     "CANCELLED", "CANCELLED", "EMU", null, null);
                log.info("Webhook sent to aggregator for cancelled shipment: {}", request.getShipmentRef());
            } catch (Exception e) {
                log.error("Failed to send webhook to aggregator for cancelled shipment: {}", request.getShipmentRef(), e);
            }
        }
        
        return response;
    }

    public Map<String, Object> sendReminder(Object request) {
        log.info("Send reminder request received");
        // Generate mock response for sending reminder
        Map<String, Object> response = new HashMap<>();
        response.put("status", "SUCCESS");
        response.put("message", "Reminder sent successfully");
        response.put("timestamp", Instant.now().toString());
        log.info("Reminder processed successfully");
        return response;
    }

    public Map<String, Object> notifyReturn(Object request) {
        log.info("Notify return request received");
        // Generate mock response for return notification
        Map<String, Object> response = new HashMap<>();
        response.put("status", "SUCCESS");
        response.put("message", "Return notification processed");
        response.put("timestamp", Instant.now().toString());
        log.info("Return notification processed successfully");
        return response;
    }
}
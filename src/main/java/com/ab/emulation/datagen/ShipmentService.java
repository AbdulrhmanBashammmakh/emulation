package com.ab.emulation.datagen;

import com.ab.emulation.datagen.dto.*;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.HashMap;
import java.util.Map;

@Service
public class ShipmentService {
    
    private final Random random = new Random();
    private final Map<String, ShipmentResponse> shipmentDatabase = new HashMap<>();
    
    // Sample data
    private final String[] carriers = {"DHL", "FedEx", "UPS", "USPS", "Amazon Logistics"};
    private final String[] serviceLevels = {"Ground", "Express", "Overnight", "2-Day", "Standard"};
    private final String[] statuses = {"Created", "In Transit", "Out for Delivery", "Delivered", "Exception"};
    
    // Valid API keys for testing (in a real application, these would be stored securely)
    private final String[] validApiKeys = {"test-api-key-1", "test-api-key-2", "test-api-key-3"};
    private final String validBearerToken = "Bearer test-token-12345";
    
    public boolean validateAuthentication(String authorization, String apiKey) {
        // Validate Bearer token
        if (authorization != null && authorization.equals(validBearerToken)) {
            return true;
        }
        
        // Validate API key
        if (apiKey != null) {
            for (String validKey : validApiKeys) {
                if (validKey.equals(apiKey)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    public ShipmentResponse createShipment(ShipmentRequest request) {
        // Generate a unique shipment reference if not provided
        String shipmentRef = request.getShipmentRef();
        if (shipmentRef == null || shipmentRef.isEmpty()) {
            shipmentRef = "SH" + String.format("%08d", random.nextInt(100000000));
        }
        
        // Create shipment response
        ShipmentResponse response = new ShipmentResponse();
        response.setShipmentRef(shipmentRef);
        response.setCarrier(request.getCarrier() != null ? request.getCarrier() : 
                           carriers[random.nextInt(carriers.length)]);
        response.setServiceLevel(request.getServiceLevel() != null ? request.getServiceLevel() : 
                                serviceLevels[random.nextInt(serviceLevels.length)]);
        response.setStatus("Created");
        response.setCreatedDate(LocalDateTime.now());
        
        // Set estimated delivery date (1-5 days from now)
        response.setEstimatedDeliveryDate(LocalDateTime.now().plusDays(1 + random.nextInt(5)));
        
        // Create tracking info
        ShipmentResponse.TrackingInfo trackingInfo = new ShipmentResponse.TrackingInfo();
        trackingInfo.setTrackingNumber("TRK" + String.format("%010d", random.nextInt(1000000000)));
        trackingInfo.setTrackingUrl("https://track.example.com/" + trackingInfo.getTrackingNumber());
        response.setTrackingInfo(trackingInfo);
        
        // Generate label URL
        response.setLabelUrl("https://labels.example.com/" + shipmentRef + ".pdf");
        
        // Store in database
        shipmentDatabase.put(shipmentRef, response);
        
        return response;
    }
    
    public ShipmentResponse getShipmentStatus(String shipmentRef) {
        // In a real implementation, this would fetch from a database
        // For this example, we'll return from our in-memory store
        ShipmentResponse response = shipmentDatabase.get(shipmentRef);
        if (response != null) {
            // Randomly update status for demonstration
            if (random.nextInt(100) < 30) { // 30% chance to update status
                response.setStatus(statuses[random.nextInt(statuses.length)]);
            }
        }
        return response;
    }
    
    public LabelResponse getLabel(String shipmentRef) {
        ShipmentResponse shipment = shipmentDatabase.get(shipmentRef);
        if (shipment == null) {
            return null;
        }
        
        LabelResponse response = new LabelResponse();
        response.setShipmentRef(shipmentRef);
        response.setLabelUrl(shipment.getLabelUrl());
        response.setLabelFormat("PDF");
        return response;
    }
    
    public boolean cancelShipment(CancellationRequest request) {
        ShipmentResponse shipment = shipmentDatabase.get(request.getShipmentRef());
        if (shipment == null) {
            return false;
        }
        
        // In a real implementation, you would send a cancellation request to the carrier
        // For this example, we'll just update the status
        shipment.setStatus("Cancelled");
        return true;
    }
    
    // Method to generate random shipments for testing
    public ShipmentResponse generateRandomShipment() {
        ShipmentRequest request = new ShipmentRequest();
        request.setShipmentRef("SH" + String.format("%08d", random.nextInt(100000000)));
        request.setCarrier(carriers[random.nextInt(carriers.length)]);
        request.setServiceLevel(serviceLevels[random.nextInt(serviceLevels.length)]);
        
        // Create sender address
        ShipmentRequest.Address sender = new ShipmentRequest.Address();
        sender.setName("John Smith");
        sender.setCompany("ABC Company");
        sender.setAddress1("123 Main St");
        sender.setCity("New York");
        sender.setState("NY");
        sender.setPostalCode("10001");
        sender.setCountry("US");
        sender.setPhone("555-123-4567");
        sender.setEmail("sender@example.com");
        request.setSender(sender);
        
        // Create recipient address
        ShipmentRequest.Address recipient = new ShipmentRequest.Address();
        recipient.setName("Jane Doe");
        recipient.setCompany("XYZ Corporation");
        recipient.setAddress1("456 Oak Ave");
        recipient.setCity("Los Angeles");
        recipient.setState("CA");
        recipient.setPostalCode("90210");
        recipient.setCountry("US");
        recipient.setPhone("555-987-6543");
        recipient.setEmail("recipient@example.com");
        request.setRecipient(recipient);
        
        // Create package info
        ShipmentRequest.PackageInfo packageInfo = new ShipmentRequest.PackageInfo();
        packageInfo.setWeight(1.5 + random.nextDouble() * 10); // 1.5 to 11.5 lbs
        packageInfo.setWeightUnit("lbs");
        packageInfo.setLength(8.0 + random.nextDouble() * 10); // 8 to 18 inches
        packageInfo.setWidth(5.0 + random.nextDouble() * 5); // 5 to 10 inches
        packageInfo.setHeight(2.0 + random.nextDouble() * 8); // 2 to 10 inches
        packageInfo.setDimensionUnit("in");
        packageInfo.setDescription("Electronics");
        request.setPackageInfo(packageInfo);
        
        request.setLabelFormat("PDF");
        
        return createShipment(request);
    }
}
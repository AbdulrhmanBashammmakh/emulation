package com.ab.emulation.carrier;

import com.ab.emulation.dto.GetShipmentInformationResponseDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;
import com.ab.emulation.dto.ShipmentStatusUpdateDTO;

import java.time.Instant;

@Service
public class CarrierWebhookService {

    private static final Logger log = LoggerFactory.getLogger(CarrierWebhookService.class);
    private final WebClient webClient;

    public CarrierWebhookService() {
        this.webClient = WebClient.builder().build();
    }

    /**
     * Sends a shipment status update to the delivery aggregator service webhook
     * 
     * @param aggregatorBaseUrl The base URL of the delivery aggregator service (e.g., http://localhost:8081) 
     * @param referenceNumber The shipment reference number (typically the shipment ID in the aggregator)
     * @param statusCode The new status code to report
     * @param carrierStatusCode The carrier's internal status code
     * @param carrierCode The carrier code (e.g., EMU)
     * @param latitude The current latitude of the shipment
     * @param longitude The current longitude of the shipment
     */
    public void sendStatusUpdate(String aggregatorBaseUrl, String referenceNumber, String statusCode, 
                                 String carrierStatusCode, String carrierCode, Double latitude, Double longitude) {
        log.info("Sending status update to aggregator: reference={}, status={}, location=({}, {})", 
                 referenceNumber, statusCode, latitude, longitude);
        
        ShipmentStatusUpdateDTO statusUpdate = new ShipmentStatusUpdateDTO();
        statusUpdate.setReferenceNumber(referenceNumber);
        statusUpdate.setStatusCode(statusCode);
        statusUpdate.setCarrierStatusCode(carrierStatusCode);
        statusUpdate.setCarrierCode(carrierCode);
        statusUpdate.setTimestamp(Instant.now());
        statusUpdate.setLatitude(latitude);
        statusUpdate.setLongitude(longitude);
        statusUpdate.setComment("Status update from carrier emulation service");

        String webhookUrl = aggregatorBaseUrl + "/webhook/shipment/status";
        log.debug("Webhook URL: {}", webhookUrl);
        
        try {
            // Try to parse the reference number to see if it's the internal ID format (like "REF-12345678")
            String shipmentId = referenceNumber;
            if (referenceNumber != null && referenceNumber.startsWith("REF-")) {
                // Extract numeric part if it's in REF-XXXX format, otherwise use as is
                try {
                    // Try to extract just the numeric part after "REF-"
                    String numericPart = referenceNumber.substring(4); // Remove "REF-"
                    // Validate it's a valid identifier
                    shipmentId = numericPart;
                } catch (Exception e) {
                    // If parsing fails, use the original reference number
                    shipmentId = referenceNumber;
                }
            }
            
            String response = webClient.post()
                .uri(webhookUrl)
                .header("Content-Type", "application/json")
                // Include security headers that might be needed
                .header("User-Agent", "Emulation-Carrier-Service/1.0")
                .header("X-Carrier-Code", carrierCode)
                .bodyValue(statusUpdate)
                .retrieve()
                .bodyToMono(String.class)
                .block(); // In a real implementation, you might want to handle this asynchronously
            
            log.info("Webhook sent successfully for shipment: {}, response length: {}", 
                     referenceNumber, response != null ? response.length() : 0);
        } catch (WebClientResponseException e) {
            log.warn("HTTP error {} when sending webhook to aggregator for shipment: {} - {}", 
                     e.getStatusCode(), referenceNumber, e.getMessage());
            
            // Log the response body if available to understand why it failed
            try {
                log.debug("Response body: {}", e.getResponseBodyAsString());
            } catch (Exception ex) {
                log.debug("Could not read response body: {}", ex.getMessage());
            }
            
            log.info("Webhook request completed (with error) for shipment: {}", referenceNumber);
        } catch (Exception e) {
            log.error("Failed to send webhook to aggregator for shipment: {}, URL: {}", referenceNumber, webhookUrl, e);
        }
    }

    /**
     * Sends a shipment status update based on a GetShipmentInformationResponseDTO
     */
    public void sendStatusUpdateFromCarrierResponse(String aggregatorBaseUrl, String referenceNumber, 
                                                   GetShipmentInformationResponseDTO carrierResponse) {
        log.debug("Preparing status update from carrier response for shipment: {}, status: {}", 
                 referenceNumber, carrierResponse != null ? carrierResponse.getStatusCode() : "unknown");
                 
        if (carrierResponse == null) {
            log.warn("Cannot send status update: carrierResponse is null for reference: {}", referenceNumber);
            return;
        }
        
        sendStatusUpdate(aggregatorBaseUrl, referenceNumber, 
                        carrierResponse.getStatusCode(), 
                        carrierResponse.getStatusCode(), 
                        "EMU", // carrier code
                        carrierResponse.getLatitude(), 
                        carrierResponse.getLongitude());
    }
}
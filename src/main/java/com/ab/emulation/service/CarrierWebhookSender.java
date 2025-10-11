package com.ab.emulation.service;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.apache.commons.codec.binary.Hex;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.List;

@Service
public class CarrierWebhookSender {

    private final ObjectMapper objectMapper;

    public CarrierWebhookSender(  ObjectMapper objectMapper) {

        this.objectMapper = objectMapper;
    }

    public boolean sendStatusUpdate(String aggregatorUrl, String apiKey, String bearerToken, String secret,
                                    ShipmentStatusWebhookRequest payload) {

        try {
            String body = objectMapper.writeValueAsString(payload);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            // Either API Key or Bearer Token
            if (apiKey != null) {
                headers.set("X-API-Key", apiKey);
            } else if (bearerToken != null) {
                headers.setBearerAuth(bearerToken);
            }

            // Optional HMAC signature
            if (secret != null) {
                headers.set("X-Carrier-Signature", "sha256=" + hmacSha256(body, secret));
            }

            HttpEntity<String> request = new HttpEntity<>(body, headers);
            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<String> response = restTemplate.exchange(
                    aggregatorUrl, HttpMethod.POST, request, String.class);

            return response.getStatusCode().is2xxSuccessful();

        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize webhook payload", e);
        }
    }

    private String hmacSha256(String data, String secret) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            return Hex.encodeHexString(mac.doFinal(data.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new RuntimeException("Error computing HMAC", e);
        }
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class ShipmentStatusWebhookRequest {
        private String referenceNumber;
        private String carrierStatusCode;
        private String statusCode;
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssX", timezone = "UTC")
        private Instant timestamp;
        private String comment;
        private Double latitude;
        private Double longitude;
        private List<Event> events;

        @Data
        public static class Event {
            private String code;
            private String description;
            @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssX", timezone = "UTC")
            private Instant timestamp;
        }
    }
}

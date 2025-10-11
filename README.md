# Delivery Carrier Emulator Service

This service emulates external carrier APIs for the delivery aggregator service, providing a mock DAL carrier implementation and Yusur API integration.

## Overview

The emulation service provides mock implementations for:
- **DAL Carrier API** (with endpoints matching expected operation types)
- **Yusur API** (login, delivery notifications, custom integrations)

## Running the Service

### Prerequisites
- Java 17 or higher
- Maven

### Starting the Service
```bash
mvn spring-boot:run
```

The service will start on port 8888 by default.

## DAL Carrier API Endpoints

These endpoints are designed to match what would be configured in the delivery aggregator's database for a DAL carrier:

### Login
- `POST /login`
- OperationType: `LOGIN`
- Request: `{"token": "your_token"}`
- Response: `{"accessToken": "mock-token-123"}`

### Create Shipment
- `POST /shipments`
- OperationType: `CREATE_SHIPMENT`
- Request: 
```json
{
  "serviceType": "EXPRESS",
  "temperatureRequired": "ROOM",
  "totalWeight": 2.5,
  "weightUnit": "KG",
  "pickup": [
    {
      "name": "Pickup Location",
      "phone": "+1234567890",
      "contactType": "PERSON",
      "city": "Riyadh",
      "cityArea": "Downtown",
      "latitude": 24.7136,
      "longitude": 46.6753
    }
  ],
  "dropoff": {
    "name": "Dropoff Location",
    "phone": "+1987654321",
    "contactType": "PERSON",
    "city": "Riyadh",
    "cityArea": "North",
    "latitude": 24.75,
    "longitude": 46.7
  },
  "payment": {
    "method": "CREDIT_CARD",
    "amount": 25.0,
    "currency": "SAR",
    "reference": "payment-ref-123"
  }
}
```
- Response: 
```json
{
  "shipmentId": "SHIP-1234567890",
  "referenceNumber": "REF-ABC12345",
  "estimatedDeliveryTime": "2-3 days",
  "trackingUrl": "http://mock-carrier.com/tracking/SHIP-1234567890",
  "label": "mock-label-data-for-SHIP-1234567890"
}
```

### Get Shipment Status
- `GET /shipments/{shipmentId}`
- OperationType: `GET_SHIPMENT_STATUS`
- Response: 
```json
{
  "shipmentId": "{shipmentId}",
  "referenceNumber": "REF-...",
  "statusCode": "IN_TRANSIT",
  "statusDescription": "Package is in transit",
  "latitude": 24.7136,
  "longitude": 46.6753,
  "timestamp": "2023-01-01T00:00:00Z"
}
```

### Get Shipment Label
- `GET /labels/{shipmentId}`
- OperationType: `GET_SHIPMENT_LABEL`
- Response: 
```json
{
  "label": "mock-label-data-for-{shipmentId}",
  "format": "PDF",
  "data": "mock-data"
}
```

### Cancel Shipment
- `DELETE /shipments/{shipmentId}`
- OperationType: `CANCEL_SHIPMENT`
- Response: 
```json
{
  "shipmentRef": "{shipmentId}",
  "status": "CANCELLED",
  "carrierMessage": "Shipment cancelled successfully"
}
```

### Send Reminder
- `POST /reminders`
- OperationType: `SEND_REMINDER`
- Request: Any JSON object
- Response: 
```json
{
  "status": "SUCCESS",
  "message": "Reminder sent successfully",
  "timestamp": "2023-01-01T00:00:00Z"
}
```

### Approve Cancel Shipment
- `POST /approve-cancel/{shipmentId}`
- OperationType: `APPROVE_CANCAEL_SHIPMENT`
- Response: 
```json
{
  "status": "SUCCESS",
  "message": "Cancel request approved",
  "timestamp": "2023-01-01T00:00:00Z"
}
```

### Delivery Notification
- `POST /delivery-notifications`
- OperationType: `DELIVERY_NOTIFICATION`
- Request: Any JSON object
- Response: 
```json
{
  "status": "SUCCESS",
  "message": "Notification processed",
  "timestamp": "2023-01-01T00:00:00Z"
}
```

## Yusur API Endpoints

### Login (Generic)
- `POST /yusur/login`
- Request: `{"token": "your_token"}`
- Response: `{"accessToken": "mock-yusur-token-123"}`

### Yusur Login (with credentials)
- `POST /yusur/yusur-login`
- Request: 
```json
{
  "username": "user",
  "password": "pass",
  "app": "delivery-app"
}
```
- Response: `{"accessToken": "mock-yusur-auth-token-uuid"}`

### Send Delivery Notification
- `POST /yusur/send-delivery-notification`
- Headers: `Authorization: Bearer your_token`
- Request: 
```json
{
  "shipmentId": "SHIP-123",
  "orderReference": "ORD-456",
  "status": "DELIVERED",
  "message": "Order delivered successfully",
  "timestamp": "2023-01-01T00:00:00Z",
  "deliveryPerson": "John Doe",
  "location": "Riyadh"
}
```
- Response: 
```json
{
  "status": "SUCCESS",
  "message": "Delivery notification sent successfully",
  "notificationId": "NOTIF-1234567890",
  "timestamp": "2023-01-01T00:00:00Z",
  "shipmentId": "SHIP-123"
}
```

### Perform Custom Integration
- `POST /yusur/perform-custom-integration`
- Headers: `Authorization: Bearer your_token`
- Request: Any JSON object
- Response: 
```json
{
  "status": "SUCCESS",
  "message": "Custom integration performed successfully",
  "requestId": "REQ-1234567890",
  "timestamp": "2023-01-01T00:00:00Z",
  "data": "Processed custom integration request"
}
```

## Configuration

The service runs on port 8888 by default. You can change this in the `application.properties` file:

```properties
server.port=8888
```

## Database

The service uses an in-memory H2 database. This can be accessed at `http://localhost:8888/h2-console` when running. The database is primarily used for the emulation service's internal operations but can be disabled if not needed.

## Usage with Delivery Aggregator

To use this emulation service as a DAL carrier with the delivery aggregator service:

1. Start this emulation service on port 8888
2. In the delivery aggregator database, configure a carrier named "DAL" with carrier endpoints pointing to this service
3. Example database entries would be:
   - Carrier: name="DAL", code="DAL"
   - CarrierEndpoint: 
     - operationType=LOGIN, url=http://localhost:8888/login, httpMethod=POST
     - operationType=CREATE_SHIPMENT, url=http://localhost:8888/shipments, httpMethod=POST
     - operationType=GET_SHIPMENT_STATUS, url=http://localhost:8888/shipments/{id}, httpMethod=GET
     - operationType=GET_SHIPMENT_LABEL, url=http://localhost:8888/labels/{id}, httpMethod=GET
     - operationType=CANCEL_SHIPMENT, url=http://localhost:8888/shipments/{id}, httpMethod=DELETE

The emulation service will return realistic mock responses that match the expected API contract.
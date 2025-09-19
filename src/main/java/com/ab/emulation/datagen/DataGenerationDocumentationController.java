package com.ab.emulation.datagen;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/docs")
public class DataGenerationDocumentationController {
    
    @GetMapping
    public String getApiDocumentation() {
        return """
            <h1>Data Generation API Documentation</h1>
            
            <h2>Carrier Integration APIs (Following your Word document specifications)</h2>
            <ul>
                <li><strong>POST /v1/shipments</strong> - Create a shipment</li>
                <li><strong>GET /v1/shipments/{shipmentRef}</strong> - Get shipment status</li>
                <li><strong>GET /v1/shipments/{shipmentRef}/label</strong> - Get label download URL (PDF)</li>
                <li><strong>POST /v1/shipments/cancel</strong> - Request cancellation</li>
                <li><strong>POST /webhook/shipment/status</strong> - Carrier webhook for status updates</li>
            </ul>
            
            <h3>Authentication</h3>
            <p>Use either:</p>
            <ul>
                <li>Authorization: Bearer test-token-12345</li>
                <li>X-API-Key: test-api-key-1</li>
            </ul>
            
            <h2>Random Data Generation APIs</h2>
            
            <h3>Person APIs</h3>
            <ul>
                <li><strong>GET /api/data/person</strong> - Generate a single random person</li>
                <li><strong>GET /api/data/persons/{count}</strong> - Generate a list of random persons (max 1000)</li>
            </ul>
            
            <h3>Company APIs</h3>
            <ul>
                <li><strong>GET /api/data/company</strong> - Generate a single random company</li>
                <li><strong>GET /api/data/companies/{count}</strong> - Generate a list of random companies (max 1000)</li>
            </ul>
            
            <h3>Product APIs</h3>
            <ul>
                <li><strong>GET /api/data/product</strong> - Generate a single random product</li>
                <li><strong>GET /api/data/products/{count}</strong> - Generate a list of random products (max 1000)</li>
            </ul>
            
            <h3>Shipment APIs</h3>
            <ul>
                <li><strong>POST /api/shipments/generate</strong> - Generate a single random shipment</li>
                <li><strong>POST /api/shipments/generate/{count}</strong> - Generate a list of random shipments (max 1000)</li>
                <li><strong>GET /api/shipments</strong> - Get all shipments</li>
                <li><strong>GET /api/shipments/{id}</strong> - Get a shipment by ID</li>
                <li><strong>GET /api/shipments/status/{status}</strong> - Get shipments by status</li>
            </ul>
            
            <h3>Random Shipment APIs</h3>
            <ul>
                <li><strong>POST /api/random/shipments</strong> - Generate a single random shipment (matching carrier API format)</li>
                <li><strong>POST /api/random/shipments/{count}</strong> - Generate a list of random shipments (max 1000)</li>
            </ul>
            
            <h3>Order APIs</h3>
            <ul>
                <li><strong>POST /api/orders/generate</strong> - Generate a single random order</li>
                <li><strong>POST /api/orders/generate/{count}</strong> - Generate a list of random orders (max 1000)</li>
                <li><strong>GET /api/orders</strong> - Get all orders</li>
                <li><strong>GET /api/orders/{id}</strong> - Get an order by ID</li>
                <li><strong>GET /api/orders/status/{status}</strong> - Get orders by status</li>
            </ul>
            
            <h2>Configuration</h2>
            <p>You can customize the generated data by adding the following properties to your application.properties file:</p>
            <pre>
            # Custom names and domains
            datagen.custom-first-names=Alex,Brandon,Casey,Dakota,Emerson
            datagen.custom-last-names=Anderson,Clark,Davis,Evans,Foster
            datagen.custom-domains=mycompany.com,myorg.org,mysite.net
            datagen.custom-industries=Technology,Finance,Healthcare,Education
            datagen.custom-company-suffixes=Inc,LLC,Corp
            datagen.custom-product-categories=Electronics,Clothing,Home
            datagen.custom-product-adjectives=Premium,Standard,Deluxe
            </pre>
            
            <h2>Data Models</h2>
            
            <h3>ShipmentRequest</h3>
            <pre>
            {
              "shipmentRef": "string",
              "carrier": "string",
              "serviceLevel": "string",
              "sender": {
                "name": "string",
                "company": "string",
                "address1": "string",
                "address2": "string",
                "city": "string",
                "state": "string",
                "postalCode": "string",
                "country": "string",
                "phone": "string",
                "email": "string"
              },
              "recipient": {
                "name": "string",
                "company": "string",
                "address1": "string",
                "address2": "string",
                "city": "string",
                "state": "string",
                "postalCode": "string",
                "country": "string",
                "phone": "string",
                "email": "string"
              },
              "packageInfo": {
                "weight": "number",
                "weightUnit": "string",
                "length": "number",
                "width": "number",
                "height": "number",
                "dimensionUnit": "string",
                "description": "string"
              },
              "labelFormat": "string"
            }
            </pre>
            
            <h3>ShipmentResponse</h3>
            <pre>
            {
              "shipmentRef": "string",
              "carrier": "string",
              "serviceLevel": "string",
              "status": "string",
              "createdDate": "datetime",
              "estimatedDeliveryDate": "datetime",
              "trackingInfo": {
                "trackingNumber": "string",
                "trackingUrl": "string"
              },
              "labelUrl": "string"
            }
            </pre>
            
            <h3>LabelResponse</h3>
            <pre>
            {
              "shipmentRef": "string",
              "labelUrl": "string",
              "labelFormat": "string"
            }
            </pre>
            
            <h3>CancellationRequest</h3>
            <pre>
            {
              "shipmentRef": "string",
              "reason": "string"
            }
            </pre>
            
            <h3>Person</h3>
            <pre>
            {
              "firstName": "string",
              "lastName": "string",
              "email": "string",
              "phoneNumber": "string",
              "age": "integer",
              "address": "string"
            }
            </pre>
            
            <h3>Company</h3>
            <pre>
            {
              "name": "string",
              "industry": "string",
              "address": "string",
              "phoneNumber": "string",
              "email": "string",
              "employeeCount": "integer"
            }
            </pre>
            
            <h3>Product</h3>
            <pre>
            {
              "name": "string",
              "category": "string",
              "description": "string",
              "price": "number",
              "quantity": "integer"
            }
            </pre>
            
            <h3>Shipment</h3>
            <pre>
            {
              "id": "integer",
              "trackingNumber": "string",
              "origin": "string",
              "destination": "string",
              "shipmentDate": "datetime",
              "estimatedDeliveryDate": "datetime",
              "status": "string",
              "weight": "number",
              "shippingCost": "number",
              "userId": "integer",
              "productId": "integer"
            }
            </pre>
            
            <h3>Order</h3>
            <pre>
            {
              "id": "integer",
              "orderNumber": "string",
              "orderDate": "datetime",
              "status": "string",
              "totalAmount": "number",
              "userId": "integer",
              "orderItems": "array"
            }
            </pre>
            """;
    }
}
package com.ab.emulation.datagen;

import com.ab.emulation.datagen.dto.PersonDto;
import com.ab.emulation.datagen.dto.CompanyDto;
import com.ab.emulation.datagen.dto.ProductDto;
import com.ab.emulation.yousr.YouserCreateShipmentDTO;
import com.ab.emulation.yousr.YousrShipmentDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.List;
import java.util.ArrayList;

@Service
public class DataGenerationService {
    
    @Autowired
    private DataGenerationConfig config;
    
    private final Random random = new Random();
    
    // Arrays of sample data for generating realistic random values
    private final String[] defaultFirstNames = {"John", "Jane", "Michael", "Sarah", "David", "Emily", "Robert", "Lisa", "William", "Jennifer"};
    private final String[] defaultLastNames = {"Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis", "Rodriguez", "Martinez"};
    private final String[] defaultDomains = {"example.com", "mail.com", "test.org", "demo.net", "sample.io"};
    private final String[] defaultIndustries = {"Technology", "Finance", "Healthcare", "Education", "Retail", "Manufacturing", "Energy", "Transportation"};
    private final String[] defaultCompanySuffixes = {"Inc", "LLC", "Corp", "Ltd", "Group", "Solutions", "Enterprises"};
    private final String[] defaultProductCategories = {"Electronics", "Clothing", "Home & Garden", "Sports", "Books", "Toys", "Beauty", "Automotive"};
    private final String[] defaultProductAdjectives = {"Premium", "Standard", "Deluxe", "Basic", "Professional", "Ultimate", "Essential", "Advanced"};
    
    private String[] getFirstNames() {
        if (config.getCustomFirstNames() != null && !config.getCustomFirstNames().isEmpty()) {
            return config.getCustomFirstNames().toArray(new String[0]);
        }
        return defaultFirstNames;
    }
    
    private String[] getLastNames() {
        if (config.getCustomLastNames() != null && !config.getCustomLastNames().isEmpty()) {
            return config.getCustomLastNames().toArray(new String[0]);
        }
        return defaultLastNames;
    }
    
    private String[] getDomains() {
        if (config.getCustomDomains() != null && !config.getCustomDomains().isEmpty()) {
            return config.getCustomDomains().toArray(new String[0]);
        }
        return defaultDomains;
    }
    
    private String[] getIndustries() {
        if (config.getCustomIndustries() != null && !config.getCustomIndustries().isEmpty()) {
            return config.getCustomIndustries().toArray(new String[0]);
        }
        return defaultIndustries;
    }
    
    private String[] getCompanySuffixes() {
        if (config.getCustomCompanySuffixes() != null && !config.getCustomCompanySuffixes().isEmpty()) {
            return config.getCustomCompanySuffixes().toArray(new String[0]);
        }
        return defaultCompanySuffixes;
    }
    
    private String[] getProductCategories() {
        if (config.getCustomProductCategories() != null && !config.getCustomProductCategories().isEmpty()) {
            return config.getCustomProductCategories().toArray(new String[0]);
        }
        return defaultProductCategories;
    }
    
    private String[] getProductAdjectives() {
        if (config.getCustomProductAdjectives() != null && !config.getCustomProductAdjectives().isEmpty()) {
            return config.getCustomProductAdjectives().toArray(new String[0]);
        }
        return defaultProductAdjectives;
    }
    
    public PersonDto generateRandomPerson() {
        String[] firstNames = getFirstNames();
        String[] lastNames = getLastNames();
        String[] domains = getDomains();
        
        PersonDto person = new PersonDto();
        person.setFirstName(firstNames[random.nextInt(firstNames.length)]);
        person.setLastName(lastNames[random.nextInt(lastNames.length)]);
        person.setEmail(person.getFirstName().toLowerCase() + "." + person.getLastName().toLowerCase() + "@" + domains[random.nextInt(domains.length)]);
        person.setPhoneNumber(generateRandomPhoneNumber());
        person.setAge(18 + random.nextInt(65)); // Age between 18 and 82
        person.setAddress(generateRandomAddress());
        return person;
    }
    
    public List<PersonDto> generateRandomPersons(int count) {
        List<PersonDto> persons = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            persons.add(generateRandomPerson());
        }
        return persons;
    }
    
    public CompanyDto generateRandomCompany() {
        String[] firstNames = getFirstNames();
        String[] companySuffixes = getCompanySuffixes();
        String[] industries = getIndustries();
        String[] domains = getDomains();
        
        CompanyDto company = new CompanyDto();
        company.setName(firstNames[random.nextInt(firstNames.length)] + " " + 
                      companySuffixes[random.nextInt(companySuffixes.length)]);
        company.setIndustry(industries[random.nextInt(industries.length)]);
        company.setAddress(generateRandomAddress());
        company.setPhoneNumber(generateRandomPhoneNumber());
        company.setEmail(company.getName().toLowerCase().replace(" ", "") + "@" + domains[random.nextInt(domains.length)]);
        company.setEmployeeCount(10 + random.nextInt(1000)); // 10 to 1009 employees
        return company;
    }
    
    public List<CompanyDto> generateRandomCompanies(int count) {
        List<CompanyDto> companies = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            companies.add(generateRandomCompany());
        }
        return companies;
    }
    
    public ProductDto generateRandomProduct() {
        String[] firstNames = getFirstNames();
        String[] productCategories = getProductCategories();
        String[] productAdjectives = getProductAdjectives();
        
        ProductDto product = new ProductDto();
        product.setName(productAdjectives[random.nextInt(productAdjectives.length)] + " " + 
                       firstNames[random.nextInt(firstNames.length)] + " " +
                       productCategories[random.nextInt(productCategories.length)]);
        product.setCategory(productCategories[random.nextInt(productCategories.length)]);
        product.setDescription("A high-quality " + product.getCategory().toLowerCase() + " product");
        product.setPrice(5.99 + (random.nextDouble() * 999.0)); // Price between $5.99 and $1004.99
        product.setQuantity(1 + random.nextInt(100)); // Quantity between 1 and 100
        return product;
    }
    
        public List<ProductDto> generateRandomProducts(int count) {
            List<ProductDto> products = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                products.add(generateRandomProduct());
            }
            return products;
        }
    
        public YouserCreateShipmentDTO generateRandomYouserCreateShipmentRequest() {
            YouserCreateShipmentDTO request = new YouserCreateShipmentDTO();
            request.setWorkflowId("SHIP" + new java.util.Random().nextInt(100000));
            
            // Set delivery type
            YousrShipmentDTO.DeliveryType[] deliveryTypes = {YousrShipmentDTO.DeliveryType.SD, YousrShipmentDTO.DeliveryType.ND, YousrShipmentDTO.DeliveryType.ED};
            request.setDeliveryType(deliveryTypes[new java.util.Random().nextInt(deliveryTypes.length)]);
            
            // Create pickup contact
            List<YousrShipmentDTO.PickupContact> pickupContacts = new ArrayList<>();
            YousrShipmentDTO.PickupContact pickupContact = new YousrShipmentDTO.PickupContact();
            
            // Create pickup identity
            YousrShipmentDTO.ContactIdentity pickupIdentity = new YousrShipmentDTO.ContactIdentity();
            CompanyDto company = generateRandomCompany();
            pickupIdentity.setId("COMPANY-" + new java.util.Random().nextInt(100000));
            pickupIdentity.setName(company.getName());
            pickupIdentity.setPhone(company.getPhoneNumber());
            pickupIdentity.setContactType(YousrShipmentDTO.ContactType.Pharmacy);
            pickupContact.setIdentity(pickupIdentity);
            
            // Create pickup location
            YousrShipmentDTO.ContactLocation pickupLocation = new YousrShipmentDTO.ContactLocation();
            pickupLocation.setCity("Riyadh");
            pickupLocation.setCityArea("Test Area");
            
            // Create coordinates within Riyadh city (approximate bounds: 24.6°N to 25.0°N, 46.6°E to 47.0°E)
            YousrShipmentDTO.Coordinates pickupCoordinates = new YousrShipmentDTO.Coordinates();
            pickupCoordinates.setLatitude(24.6 + (new java.util.Random().nextDouble() * 0.4)); // 24.6 to 25.0
            pickupCoordinates.setLongitude(46.6 + (new java.util.Random().nextDouble() * 0.4)); // 46.6 to 47.0
            pickupLocation.setCoordinates(pickupCoordinates);
            
            pickupContact.setLocation(pickupLocation);
            pickupContact.setPkgCost(10.0 + new java.util.Random().nextDouble() * 90.0); // Random pkgCost between 10 and 100
            pickupContacts.add(pickupContact);
            request.setPickupContact(pickupContacts);
            
            // Create dropoff contact
            YousrShipmentDTO.Contact dropoffContact = new YousrShipmentDTO.Contact();
            
            // Create dropoff identity
            YousrShipmentDTO.ContactIdentity dropoffIdentity = new YousrShipmentDTO.ContactIdentity();
            PersonDto person = generateRandomPerson();
            dropoffIdentity.setId("PERSON-" + new java.util.Random().nextInt(100000));
            dropoffIdentity.setName(person.getFirstName() + " " + person.getLastName());
            dropoffIdentity.setPhone(person.getPhoneNumber());
            dropoffIdentity.setContactType(YousrShipmentDTO.ContactType.Person);
            dropoffContact.setIdentity(dropoffIdentity);
            
            // Create dropoff location
            YousrShipmentDTO.ContactLocation dropoffLocation = new YousrShipmentDTO.ContactLocation();
            dropoffLocation.setCity("Riyadh");
            dropoffLocation.setCityArea("Test Area");
            
            // Create coordinates within Riyadh city (approximate bounds: 24.6°N to 25.0°N, 46.6°E to 47.0°E)
            YousrShipmentDTO.Coordinates dropoffCoordinates = new YousrShipmentDTO.Coordinates();
            dropoffCoordinates.setLatitude(24.6 + (new java.util.Random().nextDouble() * 0.4)); // 24.6 to 25.0
            dropoffCoordinates.setLongitude(46.6 + (new java.util.Random().nextDouble() * 0.4)); // 46.6 to 47.0
            dropoffLocation.setCoordinates(dropoffCoordinates);
            
            dropoffContact.setLocation(dropoffLocation);
            request.setDropoffContact(dropoffContact);
            
            return request;
        }
    
        private String generateRandomPhoneNumber() {
            // Generate a KSA phone number pattern (+966 followed by 9 digits)
            StringBuilder phone = new StringBuilder("+966");
            // Add 9 digits
            for (int i = 0; i < 9; i++) {
                phone.append(random.nextInt(10));
            }
            return phone.toString();
        }
    
    private String generateRandomAddress() {
        String[] firstNames = getFirstNames();
        return String.format("%d %s %s", 
                            1 + random.nextInt(9999),  // Street number: 1-9999
                            firstNames[random.nextInt(firstNames.length)] + " Street",
                            "City" + (1 + random.nextInt(100))); // City1 to City100
    }
}
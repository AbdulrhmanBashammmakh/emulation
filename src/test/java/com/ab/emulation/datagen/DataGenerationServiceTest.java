package com.ab.emulation.datagen;

import com.ab.emulation.datagen.dto.PersonDto;
import com.ab.emulation.datagen.dto.CompanyDto;
import com.ab.emulation.datagen.dto.ProductDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DataGenerationServiceTest {
    
    @Autowired
    private DataGenerationService dataGenerationService;
    
    @Test
    void generateRandomPerson() {
        PersonDto person = dataGenerationService.generateRandomPerson();
        
        assertNotNull(person);
        assertNotNull(person.getFirstName());
        assertNotNull(person.getLastName());
        assertNotNull(person.getEmail());
        assertNotNull(person.getPhoneNumber());
        assertNotNull(person.getAddress());
        assertTrue(person.getAge() >= 18 && person.getAge() <= 82);
    }
    
    @Test
    void generateRandomPersons() {
        List<PersonDto> persons = dataGenerationService.generateRandomPersons(5);
        
        assertNotNull(persons);
        assertEquals(5, persons.size());
        
        for (PersonDto person : persons) {
            assertNotNull(person.getFirstName());
            assertNotNull(person.getLastName());
            assertNotNull(person.getEmail());
            assertNotNull(person.getPhoneNumber());
            assertNotNull(person.getAddress());
            assertTrue(person.getAge() >= 18 && person.getAge() <= 82);
        }
    }
    
    @Test
    void generateRandomCompany() {
        CompanyDto company = dataGenerationService.generateRandomCompany();
        
        assertNotNull(company);
        assertNotNull(company.getName());
        assertNotNull(company.getIndustry());
        assertNotNull(company.getAddress());
        assertNotNull(company.getPhoneNumber());
        assertNotNull(company.getEmail());
        assertTrue(company.getEmployeeCount() >= 10 && company.getEmployeeCount() <= 1009);
    }
    
    @Test
    void generateRandomProduct() {
        ProductDto product = dataGenerationService.generateRandomProduct();
        
        assertNotNull(product);
        assertNotNull(product.getName());
        assertNotNull(product.getCategory());
        assertNotNull(product.getDescription());
        assertTrue(product.getPrice() >= 5.99 && product.getPrice() <= 1004.99);
        assertTrue(product.getQuantity() >= 1 && product.getQuantity() <= 100);
    }
}
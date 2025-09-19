package com.ab.emulation.datagen;

import com.ab.emulation.datagen.dto.PersonDto;
import com.ab.emulation.datagen.dto.CompanyDto;
import com.ab.emulation.datagen.dto.ProductDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/data")
@CrossOrigin(origins = "*")
public class DataGenerationController {
    
    @Autowired
    private DataGenerationService dataGenerationService;
    
    @GetMapping("/person")
    public PersonDto generatePerson() {
        return dataGenerationService.generateRandomPerson();
    }
    
    @GetMapping("/persons/{count}")
    public List<PersonDto> generatePersons(@PathVariable int count) {
        if (count > 1000) {
            throw new IllegalArgumentException("Count cannot exceed 1000");
        }
        return dataGenerationService.generateRandomPersons(count);
    }
    
    @GetMapping("/company")
    public CompanyDto generateCompany() {
        return dataGenerationService.generateRandomCompany();
    }
    
    @GetMapping("/companies/{count}")
    public List<CompanyDto> generateCompanies(@PathVariable int count) {
        if (count > 1000) {
            throw new IllegalArgumentException("Count cannot exceed 1000");
        }
        return dataGenerationService.generateRandomCompanies(count);
    }
    
    @GetMapping("/product")
    public ProductDto generateProduct() {
        return dataGenerationService.generateRandomProduct();
    }
    
    @GetMapping("/products/{count}")
    public List<ProductDto> generateProducts(@PathVariable int count) {
        if (count > 1000) {
            throw new IllegalArgumentException("Count cannot exceed 1000");
        }
        return dataGenerationService.generateRandomProducts(count);
    }
}
package com.ab.emulation.datagen;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConfigurationProperties(prefix = "datagen")
public class DataGenerationConfig {
    
    private List<String> customFirstNames;
    private List<String> customLastNames;
    private List<String> customDomains;
    private List<String> customIndustries;
    private List<String> customCompanySuffixes;
    private List<String> customProductCategories;
    private List<String> customProductAdjectives;
    
    // Getters and setters
    
    public List<String> getCustomFirstNames() {
        return customFirstNames;
    }
    
    public void setCustomFirstNames(List<String> customFirstNames) {
        this.customFirstNames = customFirstNames;
    }
    
    public List<String> getCustomLastNames() {
        return customLastNames;
    }
    
    public void setCustomLastNames(List<String> customLastNames) {
        this.customLastNames = customLastNames;
    }
    
    public List<String> getCustomDomains() {
        return customDomains;
    }
    
    public void setCustomDomains(List<String> customDomains) {
        this.customDomains = customDomains;
    }
    
    public List<String> getCustomIndustries() {
        return customIndustries;
    }
    
    public void setCustomIndustries(List<String> customIndustries) {
        this.customIndustries = customIndustries;
    }
    
    public List<String> getCustomCompanySuffixes() {
        return customCompanySuffixes;
    }
    
    public void setCustomCompanySuffixes(List<String> customCompanySuffixes) {
        this.customCompanySuffixes = customCompanySuffixes;
    }
    
    public List<String> getCustomProductCategories() {
        return customProductCategories;
    }
    
    public void setCustomProductCategories(List<String> customProductCategories) {
        this.customProductCategories = customProductCategories;
    }
    
    public List<String> getCustomProductAdjectives() {
        return customProductAdjectives;
    }
    
    public void setCustomProductAdjectives(List<String> customProductAdjectives) {
        this.customProductAdjectives = customProductAdjectives;
    }
}
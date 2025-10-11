package com.ab.emulation.dto;

public class PaymentDTO {
    private String method;
    private Double amount;
    private String currency;
    private String reference;

    public PaymentDTO() {
    }

    public PaymentDTO(String method, Double amount, String currency, String reference) {
        this.method = method;
        this.amount = amount;
        this.currency = currency;
        this.reference = reference;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    // Builder pattern without Lombok
    public static PaymentDTOBuilder builder() {
        return new PaymentDTOBuilder();
    }

    public static class PaymentDTOBuilder {
        private String method;
        private Double amount;
        private String currency;
        private String reference;

        public PaymentDTOBuilder method(String method) {
            this.method = method;
            return this;
        }

        public PaymentDTOBuilder amount(Double amount) {
            this.amount = amount;
            return this;
        }

        public PaymentDTOBuilder currency(String currency) {
            this.currency = currency;
            return this;
        }

        public PaymentDTOBuilder reference(String reference) {
            this.reference = reference;
            return this;
        }

        public PaymentDTO build() {
            return new PaymentDTO(method, amount, currency, reference);
        }
    }
}
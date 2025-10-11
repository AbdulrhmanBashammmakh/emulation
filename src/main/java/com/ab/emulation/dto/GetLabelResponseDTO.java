package com.ab.emulation.dto;

public class GetLabelResponseDTO {
    private String label;
    private String format; // PDF, PNG, etc.
    private byte[] data; // Base64 encoded or binary data

    public GetLabelResponseDTO() {
    }

    public GetLabelResponseDTO(String label, String format, byte[] data) {
        this.label = label;
        this.format = format;
        this.data = data;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public byte[] getData() {
        return data;
    }

    public void setData(byte[] data) {
        this.data = data;
    }

    // Builder pattern without Lombok
    public static GetLabelResponseDTOBuilder builder() {
        return new GetLabelResponseDTOBuilder();
    }

    public static class GetLabelResponseDTOBuilder {
        private String label;
        private String format;
        private byte[] data;

        public GetLabelResponseDTOBuilder label(String label) {
            this.label = label;
            return this;
        }

        public GetLabelResponseDTOBuilder format(String format) {
            this.format = format;
            return this;
        }

        public GetLabelResponseDTOBuilder data(byte[] data) {
            this.data = data;
            return this;
        }

        public GetLabelResponseDTO build() {
            return new GetLabelResponseDTO(label, format, data);
        }
    }
}
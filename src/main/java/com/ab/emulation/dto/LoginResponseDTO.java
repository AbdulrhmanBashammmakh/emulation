package com.ab.emulation.dto;

public class LoginResponseDTO {
    private String accessToken;

    public LoginResponseDTO() {
    }

    public LoginResponseDTO(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    // Builder pattern without Lombok
    public static LoginResponseDTOBuilder builder() {
        return new LoginResponseDTOBuilder();
    }

    public static class LoginResponseDTOBuilder {
        private String accessToken;

        public LoginResponseDTOBuilder accessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }

        public LoginResponseDTO build() {
            return new LoginResponseDTO(accessToken);
        }
    }
}
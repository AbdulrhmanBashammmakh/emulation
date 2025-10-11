package com.ab.emulation.dto;

public class LoginRequestDTO {
    private String token;
    private String username;
    private String password;
    private String app;

    public LoginRequestDTO() {
    }

    public LoginRequestDTO(String token, String username, String password, String app) {
        this.token = token;
        this.username = username;
        this.password = password;
        this.app = app;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getApp() {
        return app;
    }

    public void setApp(String app) {
        this.app = app;
    }

    // Builder pattern without Lombok
    public static LoginRequestDTOBuilder builder() {
        return new LoginRequestDTOBuilder();
    }

    public static class LoginRequestDTOBuilder {
        private String token;
        private String username;
        private String password;
        private String app;

        public LoginRequestDTOBuilder token(String token) {
            this.token = token;
            return this;
        }

        public LoginRequestDTOBuilder username(String username) {
            this.username = username;
            return this;
        }

        public LoginRequestDTOBuilder password(String password) {
            this.password = password;
            return this;
        }

        public LoginRequestDTOBuilder app(String app) {
            this.app = app;
            return this;
        }

        public LoginRequestDTO build() {
            return new LoginRequestDTO(token, username, password, app);
        }
    }
}
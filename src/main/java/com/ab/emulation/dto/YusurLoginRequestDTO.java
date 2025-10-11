package com.ab.emulation.dto;

public class YusurLoginRequestDTO {
    private String username;
    private String password;
    private String app;

    public YusurLoginRequestDTO() {
    }

    public YusurLoginRequestDTO(String username, String password, String app) {
        this.username = username;
        this.password = password;
        this.app = app;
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
    public static YusurLoginRequestDTOBuilder builder() {
        return new YusurLoginRequestDTOBuilder();
    }

    public static class YusurLoginRequestDTOBuilder {
        private String username;
        private String password;
        private String app;

        public YusurLoginRequestDTOBuilder username(String username) {
            this.username = username;
            return this;
        }

        public YusurLoginRequestDTOBuilder password(String password) {
            this.password = password;
            return this;
        }

        public YusurLoginRequestDTOBuilder app(String app) {
            this.app = app;
            return this;
        }

        public YusurLoginRequestDTO build() {
            return new YusurLoginRequestDTO(username, password, app);
        }
    }
}
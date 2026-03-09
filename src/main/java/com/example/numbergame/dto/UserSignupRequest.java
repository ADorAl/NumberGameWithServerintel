package com.example.numbergame.dto;


public class UserSignupRequest {

    private String id;
    private String password;

    public UserSignupRequest() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
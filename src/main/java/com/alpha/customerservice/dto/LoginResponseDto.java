package com.alpha.customerservice.dto;

public class LoginResponseDto {

    private String token;
    private int customerId;
    private String name;

    public LoginResponseDto() { super(); }

    public LoginResponseDto(String token, int customerId, String name) {
        super();
        this.token = token;
        this.customerId = customerId;
        this.name = name;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
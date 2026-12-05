package com.alpha.customerservice.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginDto {

    private long contact;

    @NotBlank(message = "Password is required")
    private String password;

    public LoginDto() { super(); }

    public long getContact() { return contact; }
    public void setContact(long contact) { this.contact = contact; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
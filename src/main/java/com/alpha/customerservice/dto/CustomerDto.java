
package com.alpha.customerservice.dto;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class CustomerDto {

    private int id;
    @Length(min = 3,max = 12,message = "Name Should be Between 2-12")
    private String name;
    @Email(message = "In Mail @mail.com missing")
    private String mail;
    @Min(value = 1000000000, message = "Contact Number Must Be 10 Digits")
    @Max(value = 9999999999L, message = "Contact Number Must Be 10 Digits")
    private long contact;
    @Min(value = 10)
    @Max(value = 70)
    private int age;
    @Pattern(regexp = "^(Male|Female|Other)$",message = "Gender must be Male, Female, or Other")
    private String gender;
    
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    public CustomerDto() {
        super();
    }

    public CustomerDto(String name, String mail,
            long contact, int age, String gender) {
        super();
        this.name = name;
        this.mail = mail;
        this.contact = contact;
        this.age = age;
        this.gender = gender;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }


    public long getContact() {
		return contact;
	}

	public void setContact(long contact) {
		this.contact = contact;
	}

	public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

}

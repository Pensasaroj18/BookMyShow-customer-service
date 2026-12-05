package com.alpha.customerservice.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy =GenerationType.AUTO)
    private int id;
    private String name;
    private String mail;
    private long contact;
    private int age;
    private String gender;
    @JsonIgnore   // never returned in any API response
    private String password;

    @OneToMany
    private List<Ticket> tickets;

    // No-argument constructor
    public Customer() {
        super();
    }

    // Parameterized constructor
    public Customer( String name, String mail, long contact,
                    Integer age, String gender, List<Ticket> tickets) {
        super();
        this.name = name;
        this.mail = mail;
        this.contact = contact;
        this.age = age;
        this.gender = gender;
        this.tickets = tickets;
    }

    // Getters and Setters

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

	public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }
    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

}
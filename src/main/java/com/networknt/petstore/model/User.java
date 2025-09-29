package com.networknt.petstore.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;

public class User {
    @BsonProperty("id")
    @JsonProperty("id")
    private Integer id;
    private String name;
    private String username;
    private String email;
    private Address address;
    private String phone;
    private String website;
    private Company company;

    @BsonCreator
    public User(@BsonProperty("id") Integer id,
                @BsonProperty("name") String name,
                @BsonProperty("username") String username,
                @BsonProperty("email") String email,
                @BsonProperty("address") Address address,
                @BsonProperty("phone") String phone,
                @BsonProperty("website") String website,
                @BsonProperty("company") Company company) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.email = email;
        this.address = address;
        this.phone = phone;
        this.website = website;
        this.company = company;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }

    public User() {
        // default constructor required for Jackson
    }
}
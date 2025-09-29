package com.networknt.petstore.model;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;

public class Company {
    private String name;
    private String catchPhrase;
    private String bs;

    @BsonCreator
    public Company(@BsonProperty("name") String name,
                   @BsonProperty("catchPhrase") String catchPhrase,
                   @BsonProperty("bs") String bs) {
        this.name = name;
        this.catchPhrase = catchPhrase;
        this.bs = bs;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCatchPhrase() { return catchPhrase; }
    public void setCatchPhrase(String catchPhrase) { this.catchPhrase = catchPhrase; }
    public String getBs() { return bs; }
    public void setBs(String bs) { this.bs = bs; }

    public Company() {
    }
}
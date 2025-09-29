package com.networknt.petstore.model;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;

public class Geo {
    private String lat;
    private String lng;

    @BsonCreator
    public Geo(@BsonProperty("lat") String lat,
               @BsonProperty("lng") String lng) {
        this.lat = lat;
        this.lng = lng;
    }

    // Getters and Setters
    public String getLat() { return lat; }
    public void setLat(String lat) { this.lat = lat; }
    public String getLng() { return lng; }
    public void setLng(String lng) { this.lng = lng; }

    public Geo() {
    }
}
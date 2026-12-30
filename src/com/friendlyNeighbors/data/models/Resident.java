package com.friendlyNeighbors.data.models;

import java.time.LocalDate;

public class Resident {
    private String id;
    private String name;
    private String apartmentNumber;

    public Resident(String id, String name, String apartmentNumber) {
        this.id = id;
        this.name = name;
        this.apartmentNumber = apartmentNumber;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getApartmentNumber() {
        return apartmentNumber;
    }
    public void setApartmentNumber(String apartmentNumber) {
        this.apartmentNumber = apartmentNumber;
    }

}

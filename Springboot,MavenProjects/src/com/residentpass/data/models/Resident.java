package com.residentpass.data.models;


import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
@Document
public  class Resident {
    private String id;
    private String fullName;
    private String phoneNumber;
    private String email;
    private String address;
    private boolean isEnabled=true;
    private LocalDateTime dateRegistered=LocalDateTime.now();
    private String destination;

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }




    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public boolean isEnabled() {
        return isEnabled;
    }
    public LocalDateTime getDateRegistered() {
        return dateRegistered;
    }
    public String getAddress() {
        return address;
    }
    public void setEnabled(boolean enabled) {
        isEnabled = enabled;
    }
    public void setDateRegistered(LocalDateTime dateRegistered) {
        this.dateRegistered = dateRegistered;
    }
    public void setAddress(String address) {
        this.address = address;
    }

}

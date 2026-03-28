package com.residentpass.data.models;

import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class Visitor {
    private String Id;
    private  String fullName;
    private String phoneNumber;
    private String purposeOfVisit;




    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public String getId() {
        return Id;
    }


    public void setId(String id) {
        this.Id = id;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String getPurposeOfVisit() {
        return purposeOfVisit;
    }
    public void setPurposeOfVisit(String purposeOfVisit) {
        this.purposeOfVisit = purposeOfVisit;
    }

}

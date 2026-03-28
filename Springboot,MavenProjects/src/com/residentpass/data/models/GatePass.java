package com.residentpass.data.models;


import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.time.LocalTime;
@Document
public class GatePass {
    private String id;
    private String residentId;
    private boolean isValid = true;
    private String code;
    private Visitor visitor;
    private LocalDateTime dateGenerated=LocalDateTime.now();
    private LocalTime validTill;
    private Type passType;
    private Resident resident;

    public Resident getResident() {
        return resident;
    }

    public void setResident(Resident resident) {
        this.resident = resident;
    }



    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getResidentId() {
        return residentId;
    }

    public void setResidentId(String residentId) {
        this.residentId = residentId;
    }



    public boolean isValid() {
        return isValid;
    }

    public void setValid(boolean valid) {
        isValid = valid;
    }

    public void setDateGenerated(LocalDateTime dateGenerated) {
        this.dateGenerated = dateGenerated;
    }
    public Visitor getVisitor() {
        return visitor;
    }
    public void setVisitor(Visitor visitor) {
        this.visitor = visitor;
    }
    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }
    public Type getPassType() {
        return passType;
    }
    public LocalDateTime getDateGenerated(){
        return dateGenerated;
    }
    public LocalTime getValidTill() {
        return validTill;
    }
    public void setValidTill(LocalTime validTill) {
        this.validTill = validTill;
    }
    public void setPassType(Type passType) {
        this.passType = passType;
    }



}

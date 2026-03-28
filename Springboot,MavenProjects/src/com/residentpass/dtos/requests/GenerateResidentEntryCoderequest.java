package com.residentpass.dtos.requests;


import java.time.LocalTime;

public class GenerateResidentEntryCoderequest {
private String residentId;
    private LocalTime validTill;

    public LocalTime getValidTill() {
        return validTill;
    }

    public void setValidTill(LocalTime validTill) {
        this.validTill = validTill;
    }

    public String getResidentId() {
        return residentId;
    }

    public void setResidentId(String residentId) {
        this.residentId = residentId;
    }


}

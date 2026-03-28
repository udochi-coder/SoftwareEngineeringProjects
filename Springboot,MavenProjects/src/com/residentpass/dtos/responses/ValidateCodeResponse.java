package com.residentpass.dtos.responses;

public class ValidateCodeResponse {
    private String ResidentName;
    private String visitorsName;
    private String CodeType;
    private String createdBy;
    private boolean isValid;

    public boolean isValid() {
        return isValid;
    }

    public void setValid(boolean valid) {
        isValid = valid;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getCodeType() {
        return CodeType;
    }

    public void setCodeType(String codeType) {
        CodeType = codeType;
    }

    public String getVisitorsName() {
        return visitorsName;
    }

    public void setVisitorsName(String visitorsName) {
        this.visitorsName = visitorsName;
    }

    public String getResidentName() {
        return ResidentName;
    }

    public void setResidentName(String residentName) {
        ResidentName = residentName;
    }


}
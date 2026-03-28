package com.residentpass.utils;

import com.residentpass.data.models.GatePass;
import com.residentpass.data.models.Resident;
import com.residentpass.data.models.Type;
import com.residentpass.data.models.Visitor;
import com.residentpass.dtos.requests.GenerateResidentEntryCoderequest;
import com.residentpass.dtos.requests.GenerateVisitorEntryCoderequest;
import com.residentpass.dtos.requests.OnboardResidentrequest;
import com.residentpass.dtos.responses.GenerateResidentEntryResponse;
import com.residentpass.dtos.responses.GenerateVisitorEntryResponse;
import com.residentpass.dtos.responses.OnboardResidentresponse;
import com.residentpass.dtos.responses.ValidateCodeResponse;

public class Mapper {
    public static Resident map(OnboardResidentrequest request) {
        Resident resident = new Resident();
        resident.setFullName(request.getName());
        resident.setEmail(request.getEmail());
        resident.setPhoneNumber(request.getPhone());
        resident.setAddress(request.getAddress());
        return resident;
    }

    public static OnboardResidentresponse map(Resident resident) {
        OnboardResidentresponse onboardResidentresponse = new OnboardResidentresponse();
        onboardResidentresponse.setResidentName(resident.getFullName());
        onboardResidentresponse.setResidentId(resident.getId());
        onboardResidentresponse.setDateRegistered(resident.getDateRegistered().toString());
        return onboardResidentresponse;
    }


    public static GatePass map(GenerateVisitorEntryCoderequest visitorEntryCode) {
        GatePass gatePass = new GatePass();
        gatePass.setId(visitorEntryCode.getResidentId());
        Visitor visitor = new Visitor();
        visitor.setPhoneNumber(visitorEntryCode.getVisitorPhone());
        visitor.setPurposeOfVisit(visitorEntryCode.getPurposeOfVisit());
        visitor.setFullName(visitorEntryCode.getVisitorName());
        gatePass.setVisitor(visitor);
        return gatePass;


    }
    public static GenerateVisitorEntryResponse mapVisitorEntryResponse(GatePass gatePass) {
        GenerateVisitorEntryResponse generateVisitorEntryResponse = new GenerateVisitorEntryResponse();
        generateVisitorEntryResponse.setCode(gatePass.getCode());
        generateVisitorEntryResponse.setValidTill(String.valueOf(gatePass.getValidTill()));
        generateVisitorEntryResponse.setVisitorName(gatePass.getVisitor().getFullName());
        return generateVisitorEntryResponse;
    }
    public static GatePass map(GenerateResidentEntryCoderequest residentEntryCode) {
        GatePass gatePass = new GatePass();
        gatePass.setResidentId(residentEntryCode.getResidentId());
        gatePass.setValidTill(residentEntryCode.getValidTill());
        gatePass.setPassType(Type.ENTRY);
        return gatePass;


    }

    public static GenerateResidentEntryResponse mapResidentEntryResponse(GatePass gatePass) {
        GenerateResidentEntryResponse generateResidentEntryResponse = new  GenerateResidentEntryResponse();
        generateResidentEntryResponse.setCode(gatePass.getCode());
        if (gatePass.getResident() != null) {
            generateResidentEntryResponse.setResidentName(gatePass.getResident().getFullName());
            generateResidentEntryResponse.setDestination(gatePass.getResident().getDestination());
        }
        if (gatePass.getPassType() != null) {
            generateResidentEntryResponse.setCodeType(gatePass.getPassType().name());
        }
        generateResidentEntryResponse.setValidTill(String.valueOf(gatePass.getValidTill()));
        return generateResidentEntryResponse;
    }


    public static ValidateCodeResponse mapValidateCodeResponse(GatePass gatePass) {
        ValidateCodeResponse validateCodeResponse = new ValidateCodeResponse();
        if (gatePass.getResident() != null) {
            validateCodeResponse.setResidentName(gatePass.getResident().getFullName());
            validateCodeResponse.setCreatedBy(gatePass.getResident().getFullName());
        }
        if (gatePass.getVisitor() != null) {
            validateCodeResponse.setVisitorsName(gatePass.getVisitor().getFullName());
        }
        if (gatePass.getPassType() != null) {
            validateCodeResponse.setCodeType(gatePass.getPassType().name());
        }
        validateCodeResponse.setValid(gatePass.isValid());
        return validateCodeResponse;
    }
}

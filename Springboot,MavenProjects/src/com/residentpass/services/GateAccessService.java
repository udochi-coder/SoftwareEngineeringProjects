package com.residentpass.services;

import com.residentpass.data.models.GatePass;
import com.residentpass.data.models.Resident;
import com.residentpass.data.repositories.GatePassesRepo;
import com.residentpass.data.repositories.ResidentRepo;
import com.residentpass.dtos.requests.GenerateResidentEntryCoderequest;
import com.residentpass.dtos.requests.GenerateVisitorEntryCoderequest;
import com.residentpass.dtos.requests.ValidateCodeRequest;
import com.residentpass.dtos.responses.GenerateResidentEntryResponse;
import com.residentpass.dtos.responses.GenerateVisitorEntryResponse;
import com.residentpass.dtos.responses.ValidateCodeResponse;
import com.residentpass.exceptions.ResidentDoesNotExistException;
import com.residentpass.utils.Mapper;
import com.residentpass.utils.RandomCodeGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GateAccessService {
    @Autowired
    private ResidentRepo residentRepo;
    @Autowired
    private GatePassesRepo gatePassesRepo;


    public String disableCode(String code, String gatePassId) {
        GatePass existing = gatePassesRepo.findById(gatePassId).orElse(null);
        if (existing == null || existing.getCode() == null || !existing.getCode().equals(code)) {
            throw new ResidentDoesNotExistException("Gate pass with id " + gatePassId + " and code " + code + " does not exist");
        }
        existing.setValid(false);
        gatePassesRepo.save(existing);
        return " Code has been disabled ";
    }

    private String generateExitCode(String phoneNumber, String code) {

        Resident existing = residentRepo.findByPhoneNumber(phoneNumber);
        GatePass existingcode = gatePassesRepo.findByCode(code);
        if (existing == null || existingcode == null) {
            throw new ResidentDoesNotExistException("Resident with " + phoneNumber + " and " + code + "does not exist ");
        }
        RandomCodeGenerator.generateCode();
        return " Exit code has been generated successfully";
    }

    public GenerateVisitorEntryResponse generateVisitorEntryCode(GenerateVisitorEntryCoderequest visitorEntryCode) {
        GatePass gatePass= Mapper.map(visitorEntryCode);
        gatePass.setCode(RandomCodeGenerator.generateCode());
        gatePassesRepo.save(gatePass);
        GenerateVisitorEntryResponse generateVisitorEntryResponse = Mapper.mapVisitorEntryResponse(gatePass);
        return generateVisitorEntryResponse;


    }
    public GenerateResidentEntryResponse generateResidentEntryCode(GenerateResidentEntryCoderequest generateResidentEntryCode) {
        GatePass gatePass= Mapper.map(generateResidentEntryCode);
        Resident resident = residentRepo.findById(generateResidentEntryCode.getResidentId())
                .orElseThrow(() -> new ResidentDoesNotExistException("Resident with id " + generateResidentEntryCode.getResidentId() + " does not exist"));
        gatePass.setResident(resident);
        gatePass.setCode(RandomCodeGenerator.generateCode());
        gatePassesRepo.save(gatePass);
        GenerateResidentEntryResponse generateResidentEntryResponse = Mapper.mapResidentEntryResponse(gatePass);
        return generateResidentEntryResponse;
    }
    public String extendTime(String code, String newValidTill) {
        GatePass existing = gatePassesRepo.findByCode(code);

        if (existing == null) {
            throw new ResidentDoesNotExistException("Code " + code + " does not exist ");
        }
        java.time.LocalTime validTill = java.time.LocalTime.parse(newValidTill);
        existing.setValidTill(validTill);
        return " Valid time has been extended ";
    }

    public ValidateCodeResponse validateCode(ValidateCodeRequest request) {
        GatePass existing = gatePassesRepo.findByCode(request.getCode());
        if (existing == null) {
            throw new ResidentDoesNotExistException("Code " + request.getCode() + " does not exist ");
        }
        if (request.getCodeType() != null && existing.getPassType() != null) {
            if (!existing.getPassType().name().equalsIgnoreCase(request.getCodeType())) {
                existing.setValid(false);
            }
        }
        return Mapper.mapValidateCodeResponse(existing);
    }
    public String generateCode(){
        RandomCodeGenerator.generateCode();
        return " Code has been generated successfully";
    }

}

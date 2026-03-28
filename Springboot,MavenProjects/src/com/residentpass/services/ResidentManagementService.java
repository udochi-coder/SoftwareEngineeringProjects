package com.residentpass.services;

import com.residentpass.data.models.Resident;
import com.residentpass.data.repositories.ResidentRepo;
import com.residentpass.dtos.requests.OnboardResidentrequest;
import com.residentpass.dtos.responses.OnboardResidentresponse;
import com.residentpass.exceptions.ResidentManagementServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.residentpass.utils.Mapper.map;

@Service
public class ResidentManagementService {
    @Autowired
    private ResidentRepo residentRepo;



    public OnboardResidentresponse onboardResident (OnboardResidentrequest request) {
        Resident resident = map(request);
        validateDuplicateResident(request.getPhone(), request.getEmail());
        residentRepo.save(resident);
        return map(resident);
    }


    private Resident validateResidentExists(String phoneNumber) {
        Resident existing = residentRepo.findByPhoneNumber(phoneNumber);
        if (existing == null) {
            throw new ResidentManagementServiceException("Resident with " + phoneNumber + " does not exist");
        }
        return existing;
    }
    private void  validateDuplicateResident(String phoneNumber,String email) {
        Resident existing = residentRepo.findByPhoneNumber(phoneNumber);
        Resident alreadyexist=residentRepo.findByEmail(email);
        if (existing != null || alreadyexist != null) {
            throw new ResidentManagementServiceException("Resident with " + phoneNumber + " and " + email + " already exists");
        }


    }

    public String disableResident (String phoneNumber) {
        Resident existing=validateResidentExists(phoneNumber);
        existing.setEnabled(false);
        return "Resident with " + phoneNumber + " has been disabled";
    }

    public String deleteResident (String phoneNumber) {
        Resident resident=validateResidentExists(phoneNumber);
        residentRepo.delete(resident);
        return "Resident with " + phoneNumber + " has been deleted";
    }

}

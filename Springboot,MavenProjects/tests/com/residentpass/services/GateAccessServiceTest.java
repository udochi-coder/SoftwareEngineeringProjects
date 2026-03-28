package com.residentpass.services;

import com.residentpass.data.models.GatePass;
import com.residentpass.data.repositories.GatePassesRepo;
import com.residentpass.data.repositories.ResidentRepo;
import com.residentpass.dtos.requests.GenerateResidentEntryCoderequest;
import com.residentpass.dtos.requests.OnboardResidentrequest;
import com.residentpass.dtos.responses.GenerateResidentEntryResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
class GateAccessServiceTest {

    @Autowired
    private ResidentManagementService residentManagementService;

    @Autowired
    private ResidentRepo residentRepo;

    @Autowired
    private GatePassesRepo gatePassesRepo;

    @Autowired
    private GateAccessService gateAccessService;

    @BeforeEach
    void setUp() {
        gatePassesRepo.deleteAll();
        residentRepo.deleteAll();
    }

    private String registerResident(String name, String email, String phone, String address) {
        OnboardResidentrequest request = new OnboardResidentrequest();
        request.setName(name);
        request.setEmail(email);
        request.setPhone(phone);
        request.setAddress(address);
        return residentManagementService.onboardResident(request).getResidentId();
    }

    private GenerateResidentEntryResponse generateResidentCode(String residentId, LocalTime time) {
        GenerateResidentEntryCoderequest request = new GenerateResidentEntryCoderequest();
        request.setResidentId(residentId);
        request.setValidTill(time);
        return gateAccessService.generateResidentEntryCode(request);
    }

    @Test
    void disableCode() {
        String residentId = registerResident(
                "Peace",
                "ashiegbuudochi@gmail.com",
                "09131296541",
                "Yaba"
        );

        GenerateResidentEntryResponse response =
                generateResidentCode(residentId, LocalTime.now());

        String gatePassId =
                gatePassesRepo.findByCode(response.getCode()).getId();

        gateAccessService.disableCode(response.getCode(), gatePassId);

        GatePass gatePass =
                gatePassesRepo.findById(gatePassId).orElseThrow();

        assertFalse(gatePass.isValid());
    }
    @Test
    void generateExitCode(){
        String residentId = registerResident("Jane","ashiegbupeace442@gmail.com","08071551236","Surulere");
        GenerateResidentEntryResponse response =
                generateResidentCode(residentId, LocalTime.now());

        String gatePassId =
                gatePassesRepo.findByCode(response.getCode()).getId();
        gateAccessService.




    }

}
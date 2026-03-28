package com.residentpass.data.repositories;

import com.residentpass.data.models.Resident;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResidentRepo extends MongoRepository<Resident, String> {

    Resident findByPhoneNumber(String phoneNumber);

    Resident findByEmail(String email);
}

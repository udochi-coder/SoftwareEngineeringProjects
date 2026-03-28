package com.residentpass.data.repositories;

import com.residentpass.data.models.GatePass;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GatePassesRepo extends MongoRepository<GatePass, String> {
    GatePass findByCode(String code);
}

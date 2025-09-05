package com.gap.learning.simregistration.repository;

import com.gap.learning.simregistration.document.SimRegistration;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SimRegistrationRepository extends MongoRepository<SimRegistration, String> {
    SimRegistration findByAadharNo(String aadhaarNumber);
}

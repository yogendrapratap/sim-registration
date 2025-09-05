package com.gap.learning.simregistration.repository;

import com.gap.learning.simregistration.document.SimCard;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SimCardRepository extends MongoRepository <SimCard, String>{


   List<SimCard> findByVendorAndStatus(String vendor, String status);
}

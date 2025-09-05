package com.gap.learning.simregistration.service;

import com.gap.learning.simregistration.document.SimCard;
import com.gap.learning.simregistration.exception.RegistrationException;
import com.gap.learning.simregistration.repository.SimCardRepository;
import com.gap.learning.simregistration.response.SimCardResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SimCardService {

    @Autowired
    private SimCardRepository simCardRepository;

    public SimCardResponse findSimCard(String vendor, String status) {
        List<SimCard> simCardList= simCardRepository.findByVendorAndStatus(vendor, status);

        Optional<SimCard>  optionalSimCard= simCardList.stream().findFirst();
        if(optionalSimCard.isEmpty()) {
            throw new RegistrationException("No SIM card available for the selected vendor");
        }
        SimCard simCard = optionalSimCard.get();

        SimCardResponse simCardResponse = new SimCardResponse();
        BeanUtils.copyProperties(simCard, simCardResponse);

        return simCardResponse;
    }

    public void updateSimCardStatus(String id, String allocationInProgress) {
        SimCard simCard = simCardRepository.findById(id).orElse(null);
        if (simCard != null) {
            simCard.setStatus(allocationInProgress);
            simCardRepository.save(simCard);
        }
    }
}

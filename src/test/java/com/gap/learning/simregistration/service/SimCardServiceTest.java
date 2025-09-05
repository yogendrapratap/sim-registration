package com.gap.learning.simregistration.service;

import com.gap.learning.simregistration.document.SimCard;
import com.gap.learning.simregistration.exception.RegistrationException;
import com.gap.learning.simregistration.repository.SimCardRepository;
import com.gap.learning.simregistration.response.SimCardResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SimCardServiceTest {
    @Mock
    private SimCardRepository simCardRepository;
    @InjectMocks
    private SimCardService simCardService;

    @DisplayName("Should return SimCardResponse when SIM card is found for vendor and status")
    @Test
    void findSimCardReturnsSimCardResponseForValidVendorAndStatus() {
        SimCard simCard = new SimCard();
        simCard.setId("simId");
        simCard.setMsisdn("msisdn123");
        simCard.setPhoneNumber("9876543210");
        simCard.setVendor("VendorA");
        simCard.setStatus("OPEN");
        when(simCardRepository.findByVendorAndStatus("VendorA", "OPEN")).thenReturn(List.of(simCard));
        SimCardResponse response = simCardService.findSimCard("VendorA", "OPEN");
        assertEquals("simId", response.getId());
        assertEquals("msisdn123", response.getMsisdn());
        assertEquals("9876543210", response.getPhoneNumber());
        assertEquals("VendorA", response.getVendor());
        assertEquals("OPEN", response.getStatus());
    }

    @DisplayName("Should throw RegistrationException when no SIM card is found for vendor and status")
    @Test
    void findSimCardThrowsExceptionWhenNoSimCardFound() {
        when(simCardRepository.findByVendorAndStatus(anyString(), anyString())).thenReturn(Collections.emptyList());
        assertThrows(RegistrationException.class, () -> simCardService.findSimCard("VendorA", "OPEN"));
    }

    @DisplayName("Should update SIM card status when SIM card exists")
    @Test
    void updateSimCardStatusUpdatesStatusWhenSimCardExists() {
        SimCard simCard = new SimCard();
        simCard.setId("simId");
        simCard.setStatus("OPEN");
        when(simCardRepository.findById("simId")).thenReturn(Optional.of(simCard));
        simCardService.updateSimCardStatus("simId", "IN_USE");
        assertEquals("IN_USE", simCard.getStatus());
        verify(simCardRepository).save(simCard);
    }

    @DisplayName("Should not update SIM card status when SIM card does not exist")
    @Test
    void updateSimCardStatusDoesNothingWhenSimCardDoesNotExist() {
        when(simCardRepository.findById("simId")).thenReturn(Optional.empty());
        simCardService.updateSimCardStatus("simId", "IN_USE");
        verify(simCardRepository, never()).save(any());
    }
}


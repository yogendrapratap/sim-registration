package com.gap.learning.simregistration.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.mockito.*;
import com.gap.learning.simregistration.repository.*;
import com.gap.learning.simregistration.request.*;
import com.gap.learning.simregistration.response.*;
import com.gap.learning.simregistration.document.*;
import com.gap.learning.simregistration.exception.*;
import org.springframework.kafka.support.SendResult;
import java.util.concurrent.CompletableFuture;

public class SimRegistrationServiceTest {
    @Mock
    private SimCardService simCardService;
    @Mock
    private SimRegistrationRepository simRegistrationRepository;
    @Mock
    private KafkaProducerService kafkaProducerService;
    @InjectMocks
    private SimRegistrationService simRegistrationService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @DisplayName("Should register SIM successfully with valid details")
    @Test
    public void simRegistrationSucceedsWithValidDetails() throws Exception {
        SimRegistrationRequest request = new SimRegistrationRequest("John", "john@example.com", "123456789012", "123 Main St", "VendorA");
        SimCardResponse simCardResponse = new SimCardResponse().setId("simId").setMsisdn("msisdn123").setPhoneNumber("9876543210").setVendor("VendorA").setStatus("OPEN");
        CompletableFuture<SendResult<String, String>> future = CompletableFuture.completedFuture(Mockito.mock(SendResult.class));
        Mockito.when(simCardService.findSimCard(Mockito.anyString(), Mockito.anyString())).thenReturn(simCardResponse);
        Mockito.when(kafkaProducerService.sendResultAsync(Mockito.any())).thenReturn(future);
        String result = simRegistrationService.registerSim(request);
        assertEquals("Message Sent Successfully", result);
        Mockito.verify(simCardService).updateSimCardStatus("simId", "ALLOCATION_IN_PROGRESS");
        Mockito.verify(simCardService).updateSimCardStatus("simId", "IN_USE");
    }

    @DisplayName("Should throw exception when no SIM card available for vendor")
    @Test
    public void simRegistrationFailsWhenNoSimCardAvailable() throws Exception {
        SimRegistrationRequest request = new SimRegistrationRequest("John", "john@example.com", "123456789012", "123 Main St", "VendorA");
        Mockito.when(simCardService.findSimCard(Mockito.anyString(), Mockito.anyString())).thenReturn(null);
        assertThrows(RegistrationException.class, () -> simRegistrationService.registerSim(request));
    }

    @DisplayName("Should return failed message when Kafka send fails")
    @Test
    public void simRegistrationReturnsFailedMessageWhenKafkaSendFails() throws Exception {
        SimRegistrationRequest request = new SimRegistrationRequest("John", "john@example.com", "123456789012", "123 Main St", "VendorA");
        SimCardResponse simCardResponse = new SimCardResponse().setId("simId").setMsisdn("msisdn123").setPhoneNumber("9876543210").setVendor("VendorA").setStatus("OPEN");
        CompletableFuture<SendResult<String, String>> future = new CompletableFuture<>();
        future.completeExceptionally(new RuntimeException("Kafka error"));
        Mockito.when(simCardService.findSimCard(Mockito.anyString(), Mockito.anyString())).thenReturn(simCardResponse);
        Mockito.when(kafkaProducerService.sendResultAsync(Mockito.any())).thenReturn(future);
        String result = simRegistrationService.registerSim(request);
        assertEquals("Message Send Failed...", result);
        Mockito.verify(simCardService).updateSimCardStatus("simId", "ALLOCATION_IN_PROGRESS");
        Mockito.verify(simCardService, Mockito.never()).updateSimCardStatus("simId", "IN_USE");
    }

    @DisplayName("Should save SimRegistration to repository")
    @Test
    public void saveSimRegistrationCallsRepositorySave() {
        SimRegistration simRegistration = new SimRegistration();
        simRegistrationService.save(simRegistration);
        Mockito.verify(simRegistrationRepository).save(simRegistration);
    }

    @DisplayName("Should fetch SimRegistrationResponse for valid Aadhaar number")
    @Test
    public void fetchRegisterSimReturnsResponseForValidAadhaar() {
        SimRegistration simRegistration = new SimRegistration().setApplicationId("appId").setUserName("John").setEmail("john@example.com").setAadharNo("123456789012").setAddress("123 Main St").setStatus("ALLOCATED").setVendor("VendorA").setPhonenumber("9876543210").setMsisdn("msisdn123");
        Mockito.when(simRegistrationRepository.findByAadharNo("123456789012")).thenReturn(simRegistration);
        SimRegistrationResponse response = simRegistrationService.fetchRegisterSim("123456789012");
        assertEquals("appId", response.getApplicationId());
        assertEquals("John", response.getUserName());
        assertEquals("ALLOCATED", response.getStatus());
    }

    @DisplayName("Should throw exception when Aadhaar number is null or empty")
    @Test
    public void fetchRegisterSimThrowsExceptionForNullOrEmptyAadhaar() {
        assertThrows(RegistrationException.class, () -> simRegistrationService.fetchRegisterSim(null));
        assertThrows(RegistrationException.class, () -> simRegistrationService.fetchRegisterSim(""));
    }

    @DisplayName("Should throw exception when no SimRegistration exists for Aadhaar number")
    @Test
    public void fetchRegisterSimThrowsExceptionWhenNoRegistrationExists() {
        Mockito.when(simRegistrationRepository.findByAadharNo("123456789012")).thenReturn(null);
        assertThrows(RegistrationException.class, () -> simRegistrationService.fetchRegisterSim("123456789012"));
    }
}

package com.acervantes.mcc_credit_disbursement_service.config;

import com.azure.messaging.servicebus.ServiceBusClientBuilder;
import com.azure.messaging.servicebus.ServiceBusSenderClient;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

@TestConfiguration
@Profile("test")
public class TestServiceBusConfiguration {

    @Bean
    @Primary
    ServiceBusClientBuilder serviceBusClientBuilder() {
        // Mock implementation for testing
        return null;
    }

    @Bean
    @Primary
    ServiceBusSenderClient serviceBusSenderClient() {
        // Mock implementation for testing
        return null;
    }
}

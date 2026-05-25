package com.sigmadev.module1introduction;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;

@Configurable
public class AppConfig {

    @Bean
    public PaymentService paymentService() {
        // More Logic can be added here to create the PaymentService instance
        return new PaymentService();
    }


}

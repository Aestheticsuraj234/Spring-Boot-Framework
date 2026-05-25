package com.sigmadev.module1introduction;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class PaymentService {
    public void pay(double amount) {
        System.out.println("Processing payment of $" + amount);
    }

    @PostConstruct
    public void afterInit(){
        System.out.println("PaymentService bean has been initialized.");
    }

    @PreDestroy
    public void beforeDestroy(){
        System.out.println("PaymentService bean is about to be destroyed.");
    }
}

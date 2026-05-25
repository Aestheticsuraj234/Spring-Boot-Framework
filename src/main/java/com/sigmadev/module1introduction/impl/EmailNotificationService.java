package com.sigmadev.module1introduction.impl;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.sigmadev.module1introduction.NotificationService;

// @Primary
@Component
@Qualifier("email")
@ConditionalOnProperty(name = "notification.type", havingValue = "email")

public class EmailNotificationService implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Sending Email notification: " + message);
    }
    
}
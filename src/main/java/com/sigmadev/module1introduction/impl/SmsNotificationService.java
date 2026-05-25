package com.sigmadev.module1introduction.impl;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.sigmadev.module1introduction.NotificationService;

@Component
@Qualifier("sms")
public class SmsNotificationService  implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS notification: " + message);
    }
    
}

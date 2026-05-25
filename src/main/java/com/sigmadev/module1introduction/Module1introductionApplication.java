package com.sigmadev.module1introduction;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sigmadev.module1introduction.impl.EmailNotificationService;

@SpringBootApplication
public class Module1introductionApplication implements CommandLineRunner {

	final NotificationService notificationService;

	Module1introductionApplication( @Qualifier("email") NotificationService notificationService) {
		this.notificationService = notificationService;
	}
	public static void main(String[] args) {
		SpringApplication.run(Module1introductionApplication.class, args);

	}

	@Override
	public void run(String... args) throws Exception {

	

		notificationService.send("Hello, this is a notification!");
	}

}

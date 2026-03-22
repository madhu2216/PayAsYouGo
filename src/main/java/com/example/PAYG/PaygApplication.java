package com.example.PAYG;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class PaygApplication {

	public static void main(String[] args) {
		SpringApplication.run(PaygApplication.class, args);
	}

}

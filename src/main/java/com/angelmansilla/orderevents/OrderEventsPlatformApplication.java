package com.angelmansilla.orderevents;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class OrderEventsPlatformApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderEventsPlatformApplication.class, args);
	}

}

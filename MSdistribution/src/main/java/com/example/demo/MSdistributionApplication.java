package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MSdistributionApplication {

	public static void main(String[] args) {
		SpringApplication.run(MSdistributionApplication.class, args);
	}

}

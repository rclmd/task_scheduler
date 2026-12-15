package com.rclm.tsched;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class TschedApplication {
	public static void main(String[] args) {
		SpringApplication.run(TschedApplication.class, args);
	}
}

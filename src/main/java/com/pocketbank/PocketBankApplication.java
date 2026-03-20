package com.pocketbank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class PocketBankApplication {


	public static void main(String[] args) {
		SpringApplication.run(PocketBankApplication.class, args);
		System.out.println("=== Pocket Bank is RUNNING! ===");
	}
}
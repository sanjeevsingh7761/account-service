package com.hdfcbank.accountservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.MDC;

@SpringBootApplication
public class AccountServiceApplication {
	public static void main(String[] args) {
		// optional: set service name in MDC so LogHelper base() picks it up
		MDC.put("serviceName", "account-service");
		SpringApplication.run(AccountServiceApplication.class, args);
	}
}

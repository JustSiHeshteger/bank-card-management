package com.example.bank_card_management;

import org.springframework.boot.SpringApplication;

public class TestBankCardManagementApplication {

	public static void main(String[] args) {
		SpringApplication.from(BankCardManagementApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}

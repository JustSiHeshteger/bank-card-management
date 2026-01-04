package com.example.bank_card_management;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class BankCardManagementApplicationTests {

	@Test
	void contextLoads() {
	}

}

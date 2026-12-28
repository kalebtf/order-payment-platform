package com.kalebtisnado.orders;

import org.springframework.boot.SpringApplication;

public class TestOrderPaymentPlatformApplication {

	public static void main(String[] args) {
		SpringApplication.from(OrderPaymentPlatformApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}

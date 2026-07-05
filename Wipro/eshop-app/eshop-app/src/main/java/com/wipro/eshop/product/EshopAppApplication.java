package com.wipro.eshop.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class EshopAppApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(EshopAppApplication.class, args);
	}

}

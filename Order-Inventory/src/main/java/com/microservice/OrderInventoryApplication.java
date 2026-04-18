package com.microservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.web.config.EnableSpringDataWebSupport;


@SpringBootApplication
@EnableSpringDataWebSupport(pageSerializationMode =EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO)
public class OrderInventoryApplication {
	public static void main(String[] args) {
		SpringApplication.run(OrderInventoryApplication.class, args);
		System.out.println("Order Inventory...");
	}

}

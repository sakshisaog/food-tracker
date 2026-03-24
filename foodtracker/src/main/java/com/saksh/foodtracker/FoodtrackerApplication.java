package com.saksh.foodtracker;

import org.springframework.boot.SpringApplication;//import clss start your Spring Boot application
import org.springframework.boot.autoconfigure.SpringBootApplication;//imports Spring Boot annotation

@SpringBootApplication
public class FoodtrackerApplication {

	public static void main(String[] args) {
		SpringApplication.run(FoodtrackerApplication.class, args);
	}

}   
/*Spring Boot starts



Component scanning happens

Hibernate initializes

H2 database starts

Tables are created from @Entity*/	
//Makes app available at:
//http://localhost:8080

package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringAiWorkshopApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringAiWorkshopApplication.class, args);
	}

}


//command to run jar before executing on docker to check if it is created locally in your target folder 
//mvnw -B clean package -DskipTests //-- This command will execute on cloud platform terminal and it will generate a jar file in target folder

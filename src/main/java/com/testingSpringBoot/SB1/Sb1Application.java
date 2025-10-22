package com.testingSpringBoot.SB1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Sb1Application {

	public static void main(String[] args) {

        SpringApplication.run(Sb1Application.class, args);
        System.out.println("Hi this is my first");
        System.out.println("spring boot project");
	}

}

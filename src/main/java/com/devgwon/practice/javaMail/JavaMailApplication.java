package com.devgwon.practice.javaMail;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class JavaMailApplication {

	public static void main(String[] args) {
		SpringApplication.run(JavaMailApplication.class, args);
	}

}

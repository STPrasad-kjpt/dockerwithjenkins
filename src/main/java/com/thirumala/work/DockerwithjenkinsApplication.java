package com.thirumala.work;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DockerwithjenkinsApplication {

	@GetMapping
	public String message() {
		return "Welcome to first console output";
	}
	public static void main(String[] args) {
		SpringApplication.run(DockerwithjenkinsApplication.class, args);
	}

}

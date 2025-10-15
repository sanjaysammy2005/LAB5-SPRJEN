package com.klef;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClientController{
	
	@GetMapping("/")
	public String home() {
		return "Sample Spring Boot Project Deployement Using Jenkins";
	}
	@GetMapping("/demo")
	public String demo() {
		return "Sample Spring Boot Project Deployement Using Jenkins";
	}
	@GetMapping("/test")
	public String test() {
		return "Sample Spring Boot Project Deployement Using Jenkins";
	}
}
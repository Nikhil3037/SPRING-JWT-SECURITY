package com.aadiandjava.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeRestController {

	@GetMapping("/login")
	public String welcome()
	{
		return "Welcome ..SUCCESSFULLY LOGIN";
	}
}

package com.example.springboot._04_SpringBoot_Pro.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	@GetMapping("web")
	public String wellComeUser() {
		return "I am a web Developer";
	}
}

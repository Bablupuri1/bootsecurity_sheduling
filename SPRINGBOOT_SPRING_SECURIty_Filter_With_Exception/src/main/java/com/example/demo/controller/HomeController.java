package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/admin")
@RestController
public class HomeController {

	@GetMapping("/demo")
	public String homeController() {
		System.out.println("HomeController.homeController()");
		return "hi";
	}

}

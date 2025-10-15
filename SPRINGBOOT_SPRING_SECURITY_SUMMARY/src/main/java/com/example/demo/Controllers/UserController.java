package com.example.demo.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Config.SecurityConfig;

@RestController
@RequestMapping("/user")
public class UserController {
	
	private  SecurityConfig securityConfig;
	
	public UserController (SecurityConfig securityConfig) {
		System.out.println("UserController.UserController()");
		this.securityConfig =securityConfig;
	}
	
	public UserController() {
		// TODO Auto-generated constructor stub
		System.out.println("UserController default .UserController()");
	}
	
	
	
    @GetMapping("/dashboard")
    public String userDashboard() 
    {
    	System.out.println(securityConfig.hashCode());
    	System.out.println("UserController.userDashboard()");
    	
        return "Welcome User!";
    }
    

    @PostMapping("/dashboard")
    public String userDashboard1() 
    {
    	
    	System.out.println("UserController.userDashboard()");
    	
        return "Welcome User Post Mapping!";
    }
}


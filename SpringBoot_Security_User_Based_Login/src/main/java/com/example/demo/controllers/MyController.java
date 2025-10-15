package com.example.demo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

     @RestController
    public class MyController {

        @GetMapping("/public")
        public String publicPage() {
            return "Public page - No login required.";
        }

        @GetMapping("/home")
        public String homePage() {
            return "Welcome! You are logged in. for user";
        }
        

        
        @GetMapping("/admin/dashboard")
        public String adminPage() {
        	System.out.println("MyController.adminPage()");
            return "Admin Dashboard - Only for ADMIN role.";
        }

        
        @GetMapping("/user/dashboard")
        public String userPage() {
        	System.out.println("MyController.userPage()");
            return "User Dashboard - Only for USER role.";
        }

        @GetMapping("/session-expired")
        public String sessionExpired() {
            return "Session expired. Please login again.";
        }
    }

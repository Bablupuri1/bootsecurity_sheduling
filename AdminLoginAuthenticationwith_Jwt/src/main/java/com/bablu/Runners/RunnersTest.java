package com.bablu.Runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.bablu.GenrateJWT.JwtUtil;


@Component
public class RunnersTest implements CommandLineRunner {

	
	
	@Autowired
	JwtUtil jwtUtil;
	public RunnersTest() {
		System.out.println("RunnersTest.RunnersTest()");
	}

	@Override
	public void run(String... args) throws Exception {

		String token = jwtUtil.generateToken("Bablu", "Admin","Bablu101");
		
		
		System.out.println("Genrated Jwt Token:"+token);
		
		
		//so now i want to get the usename and password   seprately
		
		System.out.println("UserName:"+jwtUtil.extractUsername(token));
		System.out.println("Password:"+jwtUtil.extractPassword(token));
		System.out.println("Role:"+jwtUtil.extractRole(token));
		
	}

}

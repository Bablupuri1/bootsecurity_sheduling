package com.example.demo.securityConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;


//jab ye kr dete h to login form nhi ayega jo  default a rha tha

@Configuration
@EnableWebSecurity
public class SpringSecurityConfig {

	
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
	{
		//ye kiya gya taki spring ka default form nhi aye uske liye
		
		//yha pe maine csrf token ko idsable kr diya h to ab bina csrf token diye huye bhi
		//data post insert ho jayega
		
//		http.csrf().disable(); ye bhi sahi h but old traika
		
		http.csrf(customizer->customizer.disable());
		
		//ye jo h kisi bhi path ko allow nahi karega abhi sab pe password mangega
		
		http.authorizeHttpRequests(request->request.anyRequest().authenticated());
		http.httpBasic(Customizer.withDefaults());
		
		
		//ye form default vala lane ke liye h 
//		http.formLogin(Customizer.withDefaults());
		
		//how to make state less sesison id not visible
		//ye hamesha apse login form managega ak bar de de ene ke bad
		http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		
		
		return http.build();
	}
	
	
}

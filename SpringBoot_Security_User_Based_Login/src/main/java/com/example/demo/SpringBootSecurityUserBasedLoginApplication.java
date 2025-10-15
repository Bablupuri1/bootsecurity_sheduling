package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@SpringBootApplication
public class SpringBootSecurityUserBasedLoginApplication {
	
	// 1. UserDetailsService - in-memory users
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) 
    {
        UserDetails admin = User.withUsername("admin")
                .password(encoder.encode("admin123"))
                .roles("ADMIN")
                .build();
        
        

        UserDetails user = User.withUsername("user")
                .password(encoder.encode("user123"))
                .roles("USER")
                .build();
        
        
        
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        System.out.println("Logged in as: " + auth.getName());
//        System.out.println("Roles: " + auth.getAuthorities());


        return new InMemoryUserDetailsManager(admin, user);
    }

    // 2. PasswordEncoder - BCrypt
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    
    
    // 3. SecurityFilterChain - Role based URLs
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
       
    	
    	
    	http.authorizeHttpRequests(auth -> auth
                    .requestMatchers("/public").permitAll()
                    .requestMatchers("/admin/**").hasRole("ADMIN")
                    .requestMatchers("/user/**").hasRole("USER")
                    .anyRequest().authenticated()
            )
            .formLogin(form -> form
                    .defaultSuccessUrl("/home", true)
                    .permitAll()
            )
            .logout(logout -> logout.permitAll())
            .sessionManagement(session -> session
                    .invalidSessionUrl("/session-expired")
            );
        return http.build();
    }

	public static void main(String[] args) {
		SpringApplication.run(SpringBootSecurityUserBasedLoginApplication.class, args);
	}

}

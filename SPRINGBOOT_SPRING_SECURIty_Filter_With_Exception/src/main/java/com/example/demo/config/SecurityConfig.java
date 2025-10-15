package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/admin/**").hasAuthority("USER")
                .anyRequest().authenticated()
            )
            .httpBasic()
            .and()
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint((request, response, authException) -> {
                    response.setContentType("application/json");
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 40
                    response.getWriter().write("{\"error\": \"Unauthorized access\"}");
                })
                .accessDeniedHandler((request, response, accessDeniedException) -> {
                    response.setStatus(HttpServletResponse.SC_FORBIDDEN); // 403
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\": \"Access denied\"}");
                })
            );

        return http.build();
    }
    

	@Bean
	public UserDetailsService detailsService() {
	    InMemoryUserDetailsManager detailsManager = new InMemoryUserDetailsManager();

	    UserDetails userDetails = User.withUsername("bablu")
	                                  .password(passwordEncoder().encode("12345")) // removed {noop}
	                                  .roles("USER")
	                                  .build();
	    
	    UserDetails userDetails1 = User.withUsername("12345")
                .password(passwordEncoder().encode("bablu")) // removed {noop}
                .roles("ADMIN")
                .build();
	    

	    detailsManager.createUser(userDetails);
	    detailsManager.createUser(userDetails1);

	    return detailsManager;
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	}
    
}

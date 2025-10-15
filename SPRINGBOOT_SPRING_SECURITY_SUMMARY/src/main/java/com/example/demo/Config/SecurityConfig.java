package com.example.demo.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Component;

//@Configuration
@Component
@EnableWebSecurity   //optional h ye
public class SecurityConfig {

    public SecurityConfig() {
        System.out.println("SecurityConfig.SecurityConfig()");
    }

    
    @Bean
    public UserDetailsManager userDetailsManager() {
        InMemoryUserDetailsManager imdm = new InMemoryUserDetailsManager();

        UserDetails user1 = User.withUsername("bablu").password("{noop}12345").roles("USER").build();
        UserDetails user2 = User.withUsername("kundan").password("{noop}12345").roles("USER").build();
        UserDetails admin = User.withUsername("admin").password("{noop}admin123").roles("ADMIN").build();

        imdm.createUser(user1);
        imdm.createUser(user2);
        imdm.createUser(admin);

        return imdm;
    }

//    //  1. Old Style: authorizeRequests()
//    @Bean
//    public SecurityFilterChain filterChainOld(HttpSecurity http) throws Exception {
//        http
//            .httpBasic(Customizer.withDefaults())
//            .authorizeRequests()
//            .requestMatchers("/admin/**").hasRole("ADMIN")
//            .requestMatchers("/user/**").hasRole("USER")
//            .anyRequest().authenticated();
//        return http.build();
//    }

    //  2. Old Style with Customizer
//    @Bean
//    public SecurityFilterChain filterChainOldWithCustomizer(HttpSecurity http) throws Exception {
//        http
//            .httpBasic(Customizer.withDefaults())
//            .authorizeRequests(auth -> auth
//                .requestMatchers("/admin/**").hasRole("ADMIN")
//                .requestMatchers("/user/**").hasRole("USER")
//                .anyRequest().authenticated()
//         );
//        return http.build();
//    }

    //  3. New Style: authorizeHttpRequests()
//    @Bean
//    public SecurityFilterChain filterChainNew(HttpSecurity http) throws Exception {
//        http
//            .httpBasic(Customizer.withDefaults())
//            .authorizeHttpRequests(auth -> auth
//                .requestMatchers("/admin/**").hasRole("ADMIN")
//                .requestMatchers("/user/**").hasRole("USER")
//                .anyRequest().authenticated()
//         );
//        return http.build();
//    }

    
    
    // 4. New Style with Role-based Access (already correct)
    @Bean
    public SecurityFilterChain filterChainNewWithRoles(HttpSecurity http) throws Exception {
        http
            .httpBasic(Customizer.withDefaults())//this is used to enabled spring security behavior jo help karta h ki kis role ke liye kaun se user ko login karvala h
            //agar nhi hota to pta hi nhi chalega spring ioc ko kaise login karvana h
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/user/**").hasRole("USER")
                .anyRequest().authenticated()
         );
        
       
        return http.build();
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    //this is important for knowledege purpose 
//   Q .httpBasic(Customizer.withDefaults())
    
    //ans=>this code is responsible for  enabling default behavior of spring security
          //and 
//    http.httpBasic(Customizer.withDefaults())
//    This filter extracts the username/password from the header and calls the AuthenticationManager.

    
    
//    -----------------execution flow of security--------------------
    
   // SecurityFilterChain does not check roles directly

  //  It delegates to:

   // BasicAuthenticationFilter → extracts credentials

   // AuthenticationManager → uses your UserDetailsManager

   // AccessDecisionManager → checks if role matches

   // If role mismatch → 403 Forbidden is thrown
    
    
    
//    -----------internal of spring security steps 1----------------------------------
//  http.httpBasic(Customizer.withDefaults()) this lines activate this line below 
//    BasicAuthenticationFilter
    //extract user credential from header
    
//    
//    String header = request.getHeader("Authorization");
//
//    if (header != null && header.startsWith("Basic ")) {
//        String base64Credentials = header.substring(6); // remove "Basic "
//        byte[] decodedBytes = Base64.getDecoder().decode(base64Credentials);
//        String credentials = new String(decodedBytes, StandardCharsets.UTF_8); // "bablu:12345"
//        String[] parts = credentials.split(":", 2);
//        String username = parts[0];
//        String password = parts[1];
//
//        UsernamePasswordAuthenticationToken authRequest =
//            new UsernamePasswordAuthenticationToken(username, password);
//
//        Authentication authResult = authenticationManager.authenticate(authRequest);
//        SecurityContextHolder.getContext().setAuthentication(authResult);
//    }

    
    
    
    
// -----------------------------steps2------------------------------------------   
    
//    2. AuthenticationManager Delegates
//    AuthenticationManager passes the token to DaoAuthenticationProvider
//
//    It calls userDetailsService.loadUserByUsername(username)
//
//    In your case, this is InMemoryUserDetailsManager
    
    
//    ---------3 steps----------------------------------------------------------
    
//    
//    @Override 
//	protected final UserDetails retrieveUser(String username, UsernamePasswordAuthenticationToken authentication)
//			throws AuthenticationException {
//		prepareTimingAttackProtection();
//		try {
//			UserDetails loadedUser = this.getUserDetailsService().loadUserByUsername(username);
//			if (loadedUser == null) {
//				throw new InternalAuthenticationServiceException(
//						"UserDetailsService returned null, which is an interface contract violation");
//			}
//			return loadedUser;
//		}
//		catch (UsernameNotFoundException ex) {
//			mitigateAgainstTimingAttack(authentication);
//			throw ex;
//		}
//		catch (InternalAuthenticationServiceException ex) {
//			throw ex;
//		}
//		catch (Exception ex) {
//			throw new InternalAuthenticationServiceException(ex.getMessage(), ex);
//		}
//	}
    
    
    
}

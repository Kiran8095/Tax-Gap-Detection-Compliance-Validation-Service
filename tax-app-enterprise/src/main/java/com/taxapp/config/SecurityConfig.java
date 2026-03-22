package com.taxapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.config.Customizer.withDefaults;

import com.taxapp.service.CustomUserDetailsService;

import jakarta.annotation.PostConstruct;

@Configuration
public class SecurityConfig {
    private final CustomUserDetailsService userDetailsService;

    public SecurityConfig(CustomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }
    @PostConstruct
    public void init() {
        System.out.println("🔥 SecurityConfig Loaded");
    }
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    	System.out.println("🔥 Applying Custom Security Config");
    	  http
          .csrf(csrf -> csrf.disable())
          .authorizeHttpRequests(auth -> auth
        	//	  .requestMatchers("/transactions/**").permitAll()
             .requestMatchers("/transactions/upload").hasRole("ADMIN")
              .requestMatchers("/exceptions/**").hasRole("ADMIN")
              .requestMatchers("/reports/**").hasRole("ADMIN")
              .requestMatchers("/transactions/**").hasAnyRole("USER","ADMIN")
              .anyRequest().authenticated()
          )
          .httpBasic(withDefaults());
            

        return http.build();
    }

    @Bean
  public  BCryptPasswordEncoder passwordEncoder() {
    	
        return new BCryptPasswordEncoder();
    
    }

    @Bean
   public AuthenticationManager authManager(HttpSecurity http) throws Exception {
    	 AuthenticationManagerBuilder authBuilder = 
    		        http.getSharedObject(AuthenticationManagerBuilder.class);

    		    authBuilder.userDetailsService(userDetailsService)
    		               .passwordEncoder(passwordEncoder());

    		    return authBuilder.build();
}
    
}


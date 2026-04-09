package com.TaskManagement.Security;

import org.springframework.context.annotation.*;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

  @Bean
  public PasswordEncoder passwordEncoder()
  {
	  return new BCryptPasswordEncoder();
  }
  @Bean
  public AuthenticationManager authenticationManage(AuthenticationConfiguration config)throws Exception
  {
	  return config.getAuthenticationManager();
  }
  @Bean
  public SecurityFilterChain securityfilterChain(HttpSecurity http) throws Exception {
      http
          .csrf(csrf -> csrf.disable())
          .headers(headers -> headers.frameOptions(frame -> frame.disable()))
          .authorizeHttpRequests(auth -> auth
              .requestMatchers("/api/auth/**").permitAll()
              .requestMatchers("/h2-console/**").permitAll()
              .anyRequest().authenticated()
          );

      return http.build();
  
  }
}

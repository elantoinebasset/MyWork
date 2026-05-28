package com.mywork.v1;
 import org.springframework.context.annotation.Bean;
 import org.springframework.context.annotation.Configuration;
 import org.springframework.security.config.Customizer;
 import org.springframework.security.config.annotation.web.builders.HttpSecurity;
 import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
 import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
 import org.springframework.security.web.SecurityFilterChain;
 @Configuration
 @EnableWebSecurity
 public class OAuth2SecurityConfig {
     @Bean
     public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity, ClientRegistrationRepository clientRegistrationRepository) throws Exception {
         httpSecurity.authorizeHttpRequests(requests ->
                 requests.requestMatchers("/")
                         .permitAll()
                         .anyRequest()
                         .authenticated())
                 .oauth2Login(Customizer.withDefaults());
         return httpSecurity.build();
     }
 }

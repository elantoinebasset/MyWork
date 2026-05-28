package com.mywork.v1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.DefaultOAuth2AuthorizationRequestResolver;
import org.springframework.security.oauth2.client.web.OAuth2AuthorizationRequestResolver;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class OAuth2SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity,
    ClientRegistrationRepository clientRegistrationRepository) throws Exception {
        httpSecurity
            .authorizeHttpRequests(requests -> requests
                .requestMatchers("/", "/ConnectAccount", "/CreateAccount", "/css/**")
                .permitAll()
                .anyRequest()
                .authenticated()
            )
            .oauth2Login(oauth2 -> oauth2
                .loginPage("/ConnectAccount")
                .defaultSuccessUrl("/ConnectAccount", true)
                .authorizationEndpoint(authorization -> authorization// Force Google à afficher la page de sélection de compte
                    .authorizationRequestResolver(
                        authorizationRequestResolver(clientRegistrationRepository)
                    )
                )
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/")
                .invalidateHttpSession(true)
                .clearAuthentication(true)
            );
        return httpSecurity.build();
    }

    // Resolver qui ajoute prompt=select_account
    private OAuth2AuthorizationRequestResolver authorizationRequestResolver(
            ClientRegistrationRepository clientRegistrationRepository) {

        DefaultOAuth2AuthorizationRequestResolver authorizationRequestResolver =
            new DefaultOAuth2AuthorizationRequestResolver(
                clientRegistrationRepository, "/oauth2/authorization");

        authorizationRequestResolver.setAuthorizationRequestCustomizer(
            customizer -> customizer
                .additionalParameters(params ->
                    params.put("prompt", "select_account")  // "select_account" = affiche la sélection de compte Google
                                                            // "0" = force la saisie du mot de passe à chaque fois
                )
        );

        return authorizationRequestResolver;
    }
}

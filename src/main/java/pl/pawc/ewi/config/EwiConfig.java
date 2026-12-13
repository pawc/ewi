package pl.pawc.ewi.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@Profile("prod")
public class EwiConfig {

    @Value("${okta.oauth2.redirect-uri:/authorization-code/callback}")
    private String redirectUri;

    @Bean
    protected SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        return http
            .authorizeHttpRequests(auth -> auth
                    .requestMatchers("/home")
                    .permitAll()
                    .requestMatchers("/css/**")
                    .permitAll()
                    .anyRequest().authenticated()
            )
            .oauth2Login(login -> login
                    .loginPage("/home")
                    // callback path registered in Okta; previously set by Okta's auto-config
                    .redirectionEndpoint(redirection -> redirection.baseUri(redirectUri))
            )
            .build();
    }

}
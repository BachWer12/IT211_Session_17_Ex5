package org.example.ex5.Security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity(

        securedEnabled = true,

        prePostEnabled = true

)
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(

                        SessionCreationPolicy.STATELESS))

         .authorizeHttpRequests(auth -> auth
                 .requestMatchers(

                         "/auth/**",

                         "/leaderboard",

                         "/games/public/**"

                 ).permitAll()

                 // Login required

                 .requestMatchers(

                         "/games/**",

                         "/profile/**",

                         "/shop/**"

                 ).authenticated()

                 // Moderator APIs

                 .requestMatchers("/moderator/**")

                 .hasAnyRole("GAME_MODERATOR", "ADMIN")

                 // Admin APIs

                 .requestMatchers("/admin/**")

                 .hasRole("ADMIN")

                 .anyRequest().authenticated()

         );

        return http.build();

    }

}
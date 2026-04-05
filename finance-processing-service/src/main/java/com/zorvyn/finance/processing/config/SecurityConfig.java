package com.zorvyn.finance.processing.config;

import com.zorvyn.finance.processing.filter.JwtAuthFilter;
import com.zorvyn.finance.processing.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final CustomUserDetailsService customUserDetailsService;

    public SecurityConfig(JwtAuthFilter jwtAuthFilter , CustomUserDetailsService customUserDetailsService){
        this.jwtAuthFilter=jwtAuthFilter;
        this.customUserDetailsService=customUserDetailsService;
    }


    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration)
            throws Exception{
        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain (HttpSecurity httpSecurity) throws Exception{
        httpSecurity.csrf(csrf -> csrf.disable())
                .sessionManagement(session-> session
                                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)

                        ).authorizeHttpRequests(auth->
                auth.requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/dashboard/**").hasAnyRole("VIEWER" , "ANALYST", "ADMIN")
                        .requestMatchers(HttpMethod.GET,"/api/transactions/**").hasAnyRole("ADMIN", "ANALYST")
                        .requestMatchers(HttpMethod.POST,"/api/transactions/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT,"/api/transactions/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE,"/api/transactions/**").hasRole("ADMIN")
                        .requestMatchers("/api/users/**").hasRole("ADMIN")
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()
                        .anyRequest().authenticated()

                ).addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        return httpSecurity.build();
    }


}

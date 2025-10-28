package com.generation.farmacia.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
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

	private static final String[] PUBLIC_ENDPOINTS = { "/error/**", "/", "/docs", "/swagger-ui/**", "/v3/api-docs/**",
			"/swagger-resources/**", "/h2-console/**", "/ping" };

	@Autowired
	private JwtAuthFilter jwtAuthFilter;

	@Autowired
	private Environment environment;

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder(10);
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}

	@SuppressWarnings({ "deprecation", "removal" })
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

		boolean isDev = environment.acceptsProfiles("dev");

		http.csrf(csrf -> csrf.disable()).cors(cors -> {
		}).sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(auth -> {

					auth.requestMatchers("/usuarios/login").permitAll();
					auth.requestMatchers("/usuarios/cadastrar").permitAll();

					for (String endpoint : PUBLIC_ENDPOINTS) {
						auth.requestMatchers(endpoint).permitAll();
					}

					auth.requestMatchers(HttpMethod.OPTIONS).permitAll();
					auth.anyRequest().authenticated();
				}).addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

		if (isDev) {
			http.headers(headers -> headers.frameOptions(frame -> frame.disable()));
		}

		return http.build();
	}
}

package com.afterhugging.afterhugging.member.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.server.SecurityWebFilterChain;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

	@Bean
	public SecurityFilterChain springSecurityFilterChain(HttpSecurity http) throws Exception {
		http.csrf(CsrfConfigurer::disable);

		http.authorizeHttpRequests(req -> req.anyRequest().permitAll());

		http.logout(logout -> logout.logoutSuccessUrl("/"));

		http.oauth2Login(oauth2 -> oauth2.loginPage("/login"));
		return http.build();
	}
}

package com.afterhugging.afterhugging.member.oauth2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.server.SecurityWebFilterChain;

import com.afterhugging.afterhugging.member.oauth2.filter.CustomOAuth2SuccessHandler;
import com.afterhugging.afterhugging.member.oauth2.service.CustomOauth2UserService;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
	private final CustomOauth2UserService customOauth2UserService;
	private final CustomOAuth2SuccessHandler customOAuth2SuccessHandler;

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(CsrfConfigurer::disable);

		http.authorizeHttpRequests(req -> req
			.requestMatchers("/css/**", "/js/**", "/login", "/", "/stories/**", "/messages/**", "/questions/**","/sitemap.xml","/robots.txt")
			.permitAll()
			.anyRequest()
			.authenticated());

		http.logout(logout -> logout.logoutUrl("/logout").logoutSuccessUrl("/"));

		http.oauth2Login(oauth2 -> oauth2.loginPage("/login")
			.userInfoEndpoint(userInfo -> userInfo.userService(customOauth2UserService))
			.successHandler(customOAuth2SuccessHandler)
			.failureUrl("/login?error=true"));

		return http.build();
	}
}

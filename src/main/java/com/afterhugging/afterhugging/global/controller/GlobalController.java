package com.afterhugging.afterhugging.global.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalController {

	@ModelAttribute("currentUrl")
	public String currentUrl(HttpServletRequest request) {
		String queryString = request.getQueryString();
		return request.getRequestURI() + (queryString != null ? "?" + queryString : "");
	}

	@ModelAttribute("loggedIn")
	public boolean isLoggedIn() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		if (authentication == null || !authentication.isAuthenticated()) {
			return false;
		}

		Object principal = authentication.getPrincipal();
		return principal != null && !"anonymousUser".equals(principal);
	}

}

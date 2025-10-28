package com.afterhugging.afterhugging.global.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.afterhugging.afterhugging.member.oauth2.dto.details.CustomOAuth2User;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class HomeController {

	@GetMapping
	public String home(@AuthenticationPrincipal CustomOAuth2User user, Model model) {
		model.addAttribute("provider", user.getAuthDetail() != null ? user.getAuthDetail().getType() : "NONE");
		model.addAttribute("name", user != null ? user.getUserName() : "GUEST");
		return "home";
	}
}

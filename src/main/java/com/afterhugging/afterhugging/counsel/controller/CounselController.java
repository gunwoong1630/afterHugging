package com.afterhugging.afterhugging.counsel.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.afterhugging.afterhugging.counsel.service.CounselHistoryService;
import com.afterhugging.afterhugging.member.oauth2.dto.details.CustomOAuth2User;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/counsels")
@RequiredArgsConstructor
public class CounselController {
	private final CounselHistoryService counselHistoryService;

	@GetMapping
	public String counsel(@AuthenticationPrincipal CustomOAuth2User member, Model model) {
		model.addAttribute("counselHistory", counselHistoryService.readCounselHistory(member.getMemberId()));
		return "pages/counsels";
	}

}

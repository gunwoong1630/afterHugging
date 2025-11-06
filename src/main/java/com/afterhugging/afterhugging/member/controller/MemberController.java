package com.afterhugging.afterhugging.member.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.afterhugging.afterhugging.member.oauth2.dto.details.CustomOAuth2User;
import com.afterhugging.afterhugging.member.service.MemberService;
import com.afterhugging.afterhugging.story.service.BreakupStoryService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MemberController {
	private final BreakupStoryService breakupStoryService;
	private final MemberService memberService;

	@GetMapping("/my")
	public String readMyStories(
		@AuthenticationPrincipal CustomOAuth2User member,
		@PageableDefault(page = 0, size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable,
		Model model) {
		model.addAttribute("stories", breakupStoryService.readBreakupStories(member.getMemberId(), pageable));
		return "members/my-stories";
	}

	@GetMapping("/profile/setup")
	public String setupProfile(@AuthenticationPrincipal CustomOAuth2User member, Model model) {
		model.addAttribute("username", member.getUsername());
		model.addAttribute("email", member.getEmail());
		model.addAttribute("nickname", memberService.findNickname(member.getMemberId()));
		return "members/profile-setup";
	}

	@PostMapping("/profile/setup")
	public String updateProfile(@AuthenticationPrincipal CustomOAuth2User user,
		@RequestParam String nickname) {
		memberService.updateNickname(user.getMemberId(), nickname);
		return "redirect:/";
	}
}

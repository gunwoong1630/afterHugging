package com.afterhugging.afterhugging.message.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.afterhugging.afterhugging.counsel.api.kakao.property.KakaoProperty;
import com.afterhugging.afterhugging.global.enums.PostType;
import com.afterhugging.afterhugging.global.service.PostViewCountService;
import com.afterhugging.afterhugging.member.oauth2.dto.details.CustomOAuth2User;
import com.afterhugging.afterhugging.message.service.BreakupMessageService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/messages")
@RequiredArgsConstructor
public class BreakupMessageController {
	private final BreakupMessageService breakupMessageService;
	private final KakaoProperty kakaoProperty;
	private final PostViewCountService postViewCountService;

	@GetMapping
	public String getMessages(@RequestParam(required = false) Double latitude,
		@RequestParam(required = false) Double longitude,
		@PageableDefault(page = 0, size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable,
		Model model) {
		model.addAttribute("messagePage", latitude != null && longitude != null ?
			breakupMessageService.readPageBreakupMessages(latitude, longitude, pageable) :
			breakupMessageService.readPageBreakupMessages(pageable));

		return "pages/messages";
	}

	@GetMapping("/{messageId}")
	public String readMessage(@PathVariable Long messageId, @AuthenticationPrincipal CustomOAuth2User member,
		HttpServletRequest request, HttpServletResponse response, Model model) {
		model.addAttribute("kakaoJavascriptKey", kakaoProperty.javascriptKey());
		model.addAttribute("message", breakupMessageService.readEntity(messageId));

		postViewCountService.viewPost(member, request, response, PostType.MESSAGE, messageId);

		return "pages/message";
	}

}

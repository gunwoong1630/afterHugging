package com.afterhugging.afterhugging.message.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.afterhugging.afterhugging.global.utils.ResponseUtils;
import com.afterhugging.afterhugging.member.oauth2.dto.details.CustomOAuth2User;
import com.afterhugging.afterhugging.message.dto.request.BreakupMessageCreateRequest;
import com.afterhugging.afterhugging.message.service.BreakupMessageService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/messages")
@RequiredArgsConstructor
public class BreakupMessageApiController {
	private final BreakupMessageService breakupMessageService;

	@PostMapping(consumes = "application/json")
	public ResponseEntity<Void> createMessage(@AuthenticationPrincipal CustomOAuth2User member,
		@Valid @RequestBody BreakupMessageCreateRequest request) {
		breakupMessageService.createEntity(member.getMemberId(), request);
		return ResponseUtils.response(null, HttpStatus.CREATED);
	}

}

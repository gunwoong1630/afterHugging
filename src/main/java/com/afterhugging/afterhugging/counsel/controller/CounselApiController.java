package com.afterhugging.afterhugging.counsel.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.afterhugging.afterhugging.counsel.dto.request.CounselCreateRequest;
import com.afterhugging.afterhugging.counsel.service.CounselHistoryService;
import com.afterhugging.afterhugging.global.utils.ResponseUtils;
import com.afterhugging.afterhugging.member.oauth2.dto.details.CustomOAuth2User;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/counsels")
@RequiredArgsConstructor
public class CounselApiController {
	private final CounselHistoryService counselHistoryService;

	@PostMapping(consumes = "application/json")
	public ResponseEntity<String> question(@AuthenticationPrincipal CustomOAuth2User member,
		@RequestBody CounselCreateRequest request) {
		String answer = counselHistoryService.counsel(member.getMemberId(), request.question());
		return ResponseUtils.ok(answer);
	}

	@DeleteMapping
	public ResponseEntity<Void> deleteCounselHistory(@AuthenticationPrincipal CustomOAuth2User member) {
		counselHistoryService.deleteCounselHistory(member.getMemberId());
		return ResponseUtils.response(null, HttpStatus.OK);
	}
}

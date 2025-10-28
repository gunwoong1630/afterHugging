package com.afterhugging.afterhugging.story.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.afterhugging.afterhugging.global.utils.ResponseUtils;
import com.afterhugging.afterhugging.member.oauth2.dto.details.CustomOAuth2User;
import com.afterhugging.afterhugging.story.dto.request.BreakupStoryCommentContent;
import com.afterhugging.afterhugging.story.dto.request.BreakupStoryCommentCreateRequest;
import com.afterhugging.afterhugging.story.dto.request.BreakupStoryCreateRequest;
import com.afterhugging.afterhugging.story.dto.request.BreakupStorySubCommentCreateRequest;
import com.afterhugging.afterhugging.story.service.BreakupStoryCommentService;
import com.afterhugging.afterhugging.story.service.BreakupStoryRecommendService;
import com.afterhugging.afterhugging.story.service.BreakupStoryService;
import com.afterhugging.afterhugging.story.service.BreakupStorySubCommentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/stories")
@RequiredArgsConstructor
public class BreakupStoryApiController {
	private final BreakupStoryService breakupStoryService;
	private final BreakupStoryCommentService breakupStoryCommentService;
	private final BreakupStorySubCommentService breakupStorySubCommentService;
	private final BreakupStoryRecommendService breakupStoryRecommendService;

	@PostMapping
	public ResponseEntity<Void> createStory(@AuthenticationPrincipal CustomOAuth2User member,
		@Valid @RequestBody BreakupStoryCreateRequest storyCreateRequest) {
		breakupStoryService.createEntity(member.getMemberId(), storyCreateRequest);
		return ResponseUtils.response(null, HttpStatus.NO_CONTENT);
	}

	@PostMapping(value = "/{storyId}/comments", consumes = "application/json")
	public ResponseEntity<Void> createComment(@AuthenticationPrincipal CustomOAuth2User member,
		@PathVariable Long storyId, @Valid @RequestBody BreakupStoryCommentContent request) {
		breakupStoryCommentService.createEntity(member.getMemberId(),
			new BreakupStoryCommentCreateRequest(storyId, request.content()));
		return ResponseUtils.response(null, HttpStatus.CREATED);
	}

	@PostMapping(value = "/{commentId}/subcomments", consumes = "application/json")
	public ResponseEntity<Void> createSubComment(@AuthenticationPrincipal CustomOAuth2User member,
		@PathVariable Long commentId, @Valid @RequestBody BreakupStoryCommentContent request) {
		breakupStorySubCommentService.createEntity(member.getMemberId(),
			new BreakupStorySubCommentCreateRequest(commentId, request.content()));
		return ResponseUtils.response(null, HttpStatus.CREATED);
	}

	@GetMapping("/recommend/{storyId}")
	public ResponseEntity<Void> recommendStory(@AuthenticationPrincipal CustomOAuth2User member,
		@PathVariable("storyId") Long storyId) {
		breakupStoryRecommendService.recommendStory(member.getMemberId(), storyId);
		return ResponseUtils.ok(null);
	}
}

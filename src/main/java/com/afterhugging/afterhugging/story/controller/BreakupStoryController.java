package com.afterhugging.afterhugging.story.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.afterhugging.afterhugging.global.enums.PostType;
import com.afterhugging.afterhugging.global.paging.PageResponse;
import com.afterhugging.afterhugging.global.querydsl.enums.PostSearchRangeType;
import com.afterhugging.afterhugging.global.querydsl.enums.PostSortType;
import com.afterhugging.afterhugging.global.querydsl.repository.BreakupStoryQueryDSLRepository;
import com.afterhugging.afterhugging.global.service.PostViewCountService;
import com.afterhugging.afterhugging.global.utils.ResponseUtils;
import com.afterhugging.afterhugging.member.oauth2.dto.details.CustomOAuth2User;
import com.afterhugging.afterhugging.story.dto.projection.BreakupStoryProjection;
import com.afterhugging.afterhugging.story.dto.request.BreakupStoryCommentContent;
import com.afterhugging.afterhugging.story.dto.request.BreakupStoryCommentCreateRequest;
import com.afterhugging.afterhugging.story.dto.request.BreakupStoryCreateRequest;
import com.afterhugging.afterhugging.story.dto.request.BreakupStorySearchContent;
import com.afterhugging.afterhugging.story.dto.request.BreakupStorySubCommentCreateRequest;
import com.afterhugging.afterhugging.story.service.BreakupStoryCommentService;
import com.afterhugging.afterhugging.story.service.BreakupStoryRecommendService;
import com.afterhugging.afterhugging.story.service.BreakupStoryService;
import com.afterhugging.afterhugging.story.service.BreakupStorySubCommentService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/stories")
@RequiredArgsConstructor
public class BreakupStoryController {
	private final BreakupStoryService breakupStoryService;
	private final BreakupStoryRecommendService breakupStoryRecommendService;
	private final BreakupStoryCommentService breakupStoryCommentService;
	private final PostViewCountService postViewCountService;

	@GetMapping("/{storyId}")
	public String readStory(@PathVariable("storyId") Long storyId, @AuthenticationPrincipal CustomOAuth2User member,
		@PageableDefault(page = 0, size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable,
		HttpServletRequest request, HttpServletResponse response, Model model) {

		model.addAttribute("story", breakupStoryService.readEntity(storyId));
		model.addAttribute("recommended",
			member == null ? false : breakupStoryRecommendService.isRecommended(member.getMemberId(), storyId));
		model.addAttribute("comments", breakupStoryCommentService.readComments(storyId, pageable));

		postViewCountService.viewPost(member, request, response, PostType.STORY, storyId);
		return "story/story";
	}

	@GetMapping
	public String readStories(
		@PageableDefault(page = 0, size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable,
		@RequestParam(required = false) String keyword,
		@RequestParam(required = false) PostSearchRangeType postSearchRangeType,
		@RequestParam(required = false) PostSortType postSortType,
		Model model) {
		// model.addAttribute("previews", breakupStoryService.readBreakupStoryPreviews());
		model.addAttribute("stories", breakupStoryService.readBreakupStories(pageable));
		model.addAttribute("searchRange", PostSearchRangeType.getDescriptions());
		model.addAttribute("sortType", PostSortType.getDescriptions());
		model.addAttribute("keyword", keyword == null ? "" : keyword);
		model.addAttribute("selectedRange",
			postSearchRangeType == null ? PostSearchRangeType.ONLY_TITLE : postSearchRangeType);
		model.addAttribute("selectedSort", postSortType == null ? PostSortType.CREATED_AT_DESC : postSortType);
		return "story/stories";
	}

	@GetMapping("/search")
	public String searchStories(
		@PageableDefault(page = 0, size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable,
		@RequestParam(required = false) String keyword,
		@RequestParam(required = false) PostSearchRangeType postSearchRangeType,
		@RequestParam(required = false) PostSortType postSortType, Model model) {
		model.addAttribute("stories",
			breakupStoryService.searchBreakupStories(keyword, postSearchRangeType, postSortType, pageable));
		model.addAttribute("searchRange", PostSearchRangeType.getDescriptions());
		model.addAttribute("sortType", PostSortType.getDescriptions());
		model.addAttribute("keyword", keyword);
		model.addAttribute("selectedRange", postSearchRangeType);
		model.addAttribute("selectedSort", postSortType);
		return "story/stories";
	}
}

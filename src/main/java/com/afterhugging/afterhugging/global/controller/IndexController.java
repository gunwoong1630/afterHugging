package com.afterhugging.afterhugging.global.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.afterhugging.afterhugging.message.service.BreakupMessageService;
import com.afterhugging.afterhugging.story.service.BreakupStoryService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class IndexController {
	private final BreakupStoryService breakupStoryService;
	private final BreakupMessageService breakupMessageService;

	@GetMapping
	public String index(Model model) {
		model.addAttribute("storyPreviews", breakupStoryService.readBreakupStoryPreviews());
		model.addAttribute("messagePreviews", breakupMessageService.readBreakupMessagePreviews());
		return "pages/dashboard";
	}
}

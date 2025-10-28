package com.afterhugging.afterhugging.counsel.api.gemini.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.afterhugging.afterhugging.counsel.api.gemini.dto.response.HealingAnswerResponse;
import com.afterhugging.afterhugging.counsel.api.gemini.service.HealingQuestionService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping("/questions")
@RequiredArgsConstructor
@Slf4j
public class HealingQuestionController {
	private final HealingQuestionService healingQuestionService;

	@GetMapping
	public String getHealingQuestions(Model model) {
		model.addAttribute("questions", healingQuestionService.getQuestions());
		return "question/questions";
	}

	@PostMapping("/result")
	public String calculateScore(@RequestBody List<HealingAnswerResponse> answers, Model model) {
		model.addAttribute("result", healingQuestionService.calculateHealingScore(answers));
		return "question/result";
	}

}

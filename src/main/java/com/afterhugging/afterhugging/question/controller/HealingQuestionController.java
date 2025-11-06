package com.afterhugging.afterhugging.question.controller;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.afterhugging.afterhugging.question.dto.enums.BreakupAcceptanceStage;
import com.afterhugging.afterhugging.question.dto.enums.QuestionAdvancedCategory;
import com.afterhugging.afterhugging.question.dto.response.HealingAnswerResponse;
import com.afterhugging.afterhugging.question.dto.temp.HealingAdvancedQuestionResultReadResponse;
import com.afterhugging.afterhugging.question.dto.temp.HealingBasicQuestionResultReadResponse;
import com.afterhugging.afterhugging.question.service.HealingQuestionService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping("/questions")
@RequiredArgsConstructor
@Slf4j
public class HealingQuestionController {
	private final HealingQuestionService healingQuestionService;

	@GetMapping
	public String getHealingQuestions() {
		return "pages/question-dashboard";
	}

	@GetMapping("/basic")
	public String showBasicQuestion(Model model) {
		model.addAttribute("questions", healingQuestionService.getBasicQuestionTexts());
		return "pages/basic-questions";
	}

	@GetMapping("/advance")
	public String showAdvanceQuestion(Model model) {
		model.addAttribute("questions", healingQuestionService.getAdvanceQuestionTexts());
		return "pages/advanced-questions";
	}

	@PostMapping("/basic/result")
	public String calculateBasicQuestionResult(@RequestBody List<HealingAnswerResponse> answers, Model model) {
		model.addAttribute("result", healingQuestionService.calculateScoreBasicQuestions(answers));
		return "pages/basic-question-result";
	}

	@PostMapping("/advance/result")
	public String calculateAdvanceQuestionResult(@RequestBody List<HealingAnswerResponse> answers, Model model) {
		model.addAttribute("result", healingQuestionService.calculateScoreAdvanceQuestions(answers));
		return "pages/advanced-question-result";
	}

	// // TODO - 테스트
	// @GetMapping("/advance/demo")
	// public String advanceDemo(Model model) {
	// 	Map<QuestionAdvancedCategory, Integer> details = Map.of(QuestionAdvancedCategory.LOSS_ACCEPTANCE, 50,
	// 		QuestionAdvancedCategory.EMOTIONAL_STABILITY, 40,
	// 		QuestionAdvancedCategory.SELF_RECOVERY, 30,
	// 		QuestionAdvancedCategory.FUTURE_HOPE, 20,
	// 		QuestionAdvancedCategory.SOCIAL_CONNECTION, 10
	// 	);
	// 	model.addAttribute("result",
	// 		HealingAdvancedQuestionResultReadResponse.from(details));
	//
	// 	return "question/advanced-question-result";
	// }
	//
	// @GetMapping("/basic/demo")
	// public String basicDemo(Model model) {
	// 	model.addAttribute("result", new HealingBasicQuestionResultReadResponse(40, BreakupAcceptanceStage.ANGER));
	// 	return "question/basic-question-result";
	// }

}

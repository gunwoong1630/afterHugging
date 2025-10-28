package com.afterhugging.afterhugging.question.service;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.afterhugging.afterhugging.global.utils.JsonUtils;
import com.afterhugging.afterhugging.question.dto.HealingAdvancedQuestionJsonFormat;
import com.afterhugging.afterhugging.question.dto.HealingBasicQuestionJsonFormat;
import com.afterhugging.afterhugging.question.dto.enums.BreakupAcceptanceStage;
import com.afterhugging.afterhugging.question.dto.enums.QuestionAdvancedCategory;
import com.afterhugging.afterhugging.question.dto.enums.QuestionBasicCategory;
import com.afterhugging.afterhugging.question.dto.response.HealingAnswerResponse;
import com.afterhugging.afterhugging.question.dto.response.HealingQuestionReadResponse;
import com.afterhugging.afterhugging.question.dto.temp.HealingAdvancedQuestionResultReadResponse;
import com.afterhugging.afterhugging.question.dto.temp.HealingBasicQuestionResultReadResponse;
import com.afterhugging.afterhugging.question.dto.temp.HealingQuestionDetail;
import com.afterhugging.afterhugging.question.dto.temp.HealingQuestionInfo;

@Service
public class HealingQuestionService {
	private static final int MAX_SCORE = 5;
	private final HealingQuestionInfo<QuestionBasicCategory> basicQuestions;
	private final HealingQuestionInfo<QuestionAdvancedCategory> advancedQuestions;

	public HealingQuestionService(JsonUtils jsonUtils) {
		this.basicQuestions = HealingQuestionInfo.from(jsonUtils.readValues(
			"healing_questions_basic.json", HealingBasicQuestionJsonFormat.class));

		this.advancedQuestions = HealingQuestionInfo.from(jsonUtils.readValues(
			"healing_questions_advanced.json", HealingAdvancedQuestionJsonFormat.class));
	}

	public List<HealingQuestionReadResponse> getBasicQuestionTexts() {
		return basicQuestions.questionTexts();
	}

	public List<HealingQuestionReadResponse> getAdvanceQuestionTexts() {
		return advancedQuestions.questionTexts();
	}

	public HealingAdvancedQuestionResultReadResponse calculateScoreAdvanceQuestions(
		List<HealingAnswerResponse> responses) {
		Map<QuestionAdvancedCategory, Integer> scores = new EnumMap<>(QuestionAdvancedCategory.class);
		for (QuestionAdvancedCategory value : QuestionAdvancedCategory.values()) {
			scores.put(value, 0);
		}

		Map<Integer, HealingQuestionDetail<QuestionAdvancedCategory>> questions = advancedQuestions.questions();
		for (HealingAnswerResponse response : responses) {
			HealingQuestionDetail<QuestionAdvancedCategory> q = questions.get(
				response.id());
			scores.put(q.getCategory(),
				scores.get(q.getCategory()) + calculateScore(q.isReversed(), response.val()));
		}

		return HealingAdvancedQuestionResultReadResponse.from(scores);
	}

	public HealingBasicQuestionResultReadResponse calculateScoreBasicQuestions(List<HealingAnswerResponse> responses) {
		Map<Integer, HealingQuestionDetail<QuestionBasicCategory>> questions = basicQuestions.questions();
		int score = 0;

		for (HealingAnswerResponse response : responses) {
			HealingQuestionDetail<QuestionBasicCategory> q = questions.get(
				response.id());
			score += calculateScore(q.isReversed(), response.val());
		}
		return new HealingBasicQuestionResultReadResponse(score, BreakupAcceptanceStage.fromScore(score));
	}

	private int calculateScore(boolean reversed, int answer) {
		return reversed ? MAX_SCORE + 1 - answer : answer;
	}

}

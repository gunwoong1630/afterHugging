package com.afterhugging.afterhugging.counsel.api.gemini.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.afterhugging.afterhugging.global.exception.message.QuestionExceptionMessage;
import com.afterhugging.afterhugging.global.exception.type.QuestionException;
import com.afterhugging.afterhugging.counsel.api.gemini.dto.HealingQuestionDetail;
import com.afterhugging.afterhugging.counsel.api.gemini.dto.HealingQuestionJsonFormat;
import com.afterhugging.afterhugging.counsel.api.gemini.dto.enums.RecoveryStage;
import com.afterhugging.afterhugging.counsel.api.gemini.dto.response.HealingAnswerResponse;
import com.afterhugging.afterhugging.counsel.api.gemini.dto.response.HealingQuestionReadResponse;
import com.afterhugging.afterhugging.counsel.api.gemini.dto.response.HealingQuestionResultResponse;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class HealingQuestionService {
	private final Map<Integer, HealingQuestionDetail> questionDetailMap;
	private final List<HealingQuestionReadResponse> questions;

	public HealingQuestionService(ObjectMapper objectMapper) {
		Map<Integer, HealingQuestionDetail> questionDetailMap = new HashMap<>();
		List<HealingQuestionReadResponse> questions = new ArrayList<>();
		InputStream is = getClass().getResourceAsStream("/healing_questions.json");
		try {
			List<HealingQuestionJsonFormat> jsonQuestions = objectMapper.readValue(is, new TypeReference<>() {});
			jsonQuestions.forEach(q -> {
				questionDetailMap.put(questionDetailMap.size(),
					new HealingQuestionDetail(questionDetailMap.size(), q.text(), q.category(), q.reversed()));
				questions.add(new HealingQuestionReadResponse(questions.size(), q.text()));
			});

		} catch (IOException e) {
			throw new QuestionException(QuestionExceptionMessage.NO_QUESTION);
		}

		this.questionDetailMap = questionDetailMap;
		this.questions = questions;
	}

	public List<HealingQuestionReadResponse> getQuestions() {
		return questions;
	}

	public HealingQuestionResultResponse calculateHealingScore(List<HealingAnswerResponse> answers) {
		int totalScore = 0;
		for (HealingAnswerResponse answer : answers) {
			if (questionDetailMap.containsKey(answer.id())) {
				totalScore += questionDetailMap.get(answer.id()).reversed() ? (6 - answer.val()) : answer.val();
			}
		}
		return new HealingQuestionResultResponse(totalScore, RecoveryStage.fromScore(totalScore).getDisplayName());
	}

}

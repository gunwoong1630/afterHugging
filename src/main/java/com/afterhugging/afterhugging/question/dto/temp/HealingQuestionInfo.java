package com.afterhugging.afterhugging.question.dto;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.afterhugging.afterhugging.global.exception.message.QuestionExceptionMessage;
import com.afterhugging.afterhugging.global.exception.type.QuestionException;
import com.afterhugging.afterhugging.question.dto.enums.QuestionAdvancedCategory;
import com.afterhugging.afterhugging.question.dto.response.HealingQuestionReadResponse;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public record HealingQuestionInfo<T>(
	Map<Integer, HealingAdvancedQuestionDetail> questions,
	List<HealingQuestionReadResponse> questionTexts
) {
	public static <T extends HealingQuestionJsonFormat<QuestionCategory>> HealingQuestionInfo from(InputStream is, ObjectMapper objectMapper) {
		try {
			Map<Integer, HealingAdvancedQuestionDetail> questionDetailMap = new HashMap<>();
			List<T> jsonQuestions = objectMapper.readValue(is, new TypeReference<>() {});
			jsonQuestions.forEach(q -> {
				questionDetailMap.put(questionDetailMap.size(),
					new HealingAdvancedQuestionDetail(questionDetailMap.size(), q.getText(), q.getCategory(), q.isReversed()));
			});
			List<HealingQuestionReadResponse> questionTexts = new ArrayList<>(
				questionDetailMap.values().stream().map(it -> new HealingQuestionReadResponse(it.id(),
					it.text())).toList());
			Collections.shuffle(questionTexts);
			return new HealingQuestionInfo(questionDetailMap, questionTexts);

		} catch (IOException e) {
			throw new QuestionException(QuestionExceptionMessage.NO_QUESTION);
		}

	}
}

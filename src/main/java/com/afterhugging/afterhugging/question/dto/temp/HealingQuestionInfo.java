package com.afterhugging.afterhugging.question.dto.temp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.afterhugging.afterhugging.question.dto.response.HealingQuestionReadResponse;

public record HealingQuestionInfo<C extends QuestionCategory>(Map<Integer, HealingQuestionDetail<C>> questions,
															  List<HealingQuestionReadResponse> questionTexts) {

	public static <T extends HealingQuestionJsonFormat<C>, C extends QuestionCategory> HealingQuestionInfo<C> from(
		List<T> jsonQuestions) {
		Map<Integer, HealingQuestionDetail<C>> questionDetailMap = new HashMap<>();
		jsonQuestions.forEach(q -> questionDetailMap.put(
			questionDetailMap.size(),
			new HealingQuestionDetail<>(
				questionDetailMap.size(),
				q.text(),
				q.category(),
				q.reversed()
			)
		));

		List<HealingQuestionReadResponse> questionTexts = new ArrayList<>(questionDetailMap.values().stream()
			.map(it -> new HealingQuestionReadResponse(it.getId(), it.getText()))
			.toList());

		Collections.shuffle(questionTexts);

		return new HealingQuestionInfo<>(questionDetailMap, questionTexts);
	}

}

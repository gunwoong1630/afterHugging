package com.afterhugging.afterhugging.question.dto.temp;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.afterhugging.afterhugging.question.dto.enums.QuestionAdvancedCategory;

public record HealingAdvancedQuestionResultReadResponse(
	List<HealingAdvancedQuestionResultDetailReadResponse> details
) {
	public record HealingAdvancedQuestionResultDetailReadResponse(
		String shortName,
		String name,
		String description,
		String advice,
		int score
	) {

	}

	public static HealingAdvancedQuestionResultReadResponse from(Map<QuestionAdvancedCategory, Integer> scores) {
		List<HealingAdvancedQuestionResultDetailReadResponse> details = new ArrayList<>();
		for (QuestionAdvancedCategory value : QuestionAdvancedCategory.values()) {
			int score = scores.getOrDefault(value, 0);
			details.add(new HealingAdvancedQuestionResultDetailReadResponse(value.getShortName(), value.getName(),
				value.getDescription(), value.getEmotionalAdvice().getAdvice(score), score));
		}
		return new HealingAdvancedQuestionResultReadResponse(details);
	}
}

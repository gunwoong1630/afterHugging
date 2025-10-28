package com.afterhugging.afterhugging.question.dto.temp;

import java.util.Map;

import com.afterhugging.afterhugging.question.dto.enums.QuestionAdvancedCategory;

public record HealingAdvancedQuestionScoreReadResponse(
	Map<QuestionAdvancedCategory, Integer> scores
) {
}

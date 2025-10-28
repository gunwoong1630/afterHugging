package com.afterhugging.afterhugging.question.dto;

import com.afterhugging.afterhugging.question.dto.enums.QuestionAdvancedCategory;

public record HealingQuestionDetail(
	int id,
	String text,
	QuestionAdvancedCategory category,
	boolean reversed
) {
}

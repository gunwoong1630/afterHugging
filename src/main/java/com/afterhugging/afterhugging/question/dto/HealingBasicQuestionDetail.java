package com.afterhugging.afterhugging.question.dto;

import com.afterhugging.afterhugging.question.dto.enums.QuestionAdvancedCategory;

public record HealingAdvancedQuestionDetail(
	int id,
	String text,
	QuestionAdvancedCategory category,
	boolean reversed
) {
}

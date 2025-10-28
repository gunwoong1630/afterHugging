package com.afterhugging.afterhugging.question.dto;

import com.afterhugging.afterhugging.question.dto.enums.QuestionAdvancedCategory;

public record HealingQuestionJsonFormat(
	String text,
	QuestionAdvancedCategory category,
	boolean reversed) {
}
package com.afterhugging.afterhugging.question.dto;

import com.afterhugging.afterhugging.question.dto.enums.QuestionAdvancedCategory;

public record HealingAdvancedQuestionJsonFormat(
	String text,
	QuestionAdvancedCategory category,
	boolean reversed) {
}
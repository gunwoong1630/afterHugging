package com.afterhugging.afterhugging.question.dto;

import com.afterhugging.afterhugging.question.dto.enums.QuestionAdvancedCategory;
import com.afterhugging.afterhugging.question.dto.temp.HealingQuestionJsonFormat;

public record HealingAdvancedQuestionJsonFormat(
	String text,
	QuestionAdvancedCategory category,
	boolean reversed) implements HealingQuestionJsonFormat<QuestionAdvancedCategory> {
}
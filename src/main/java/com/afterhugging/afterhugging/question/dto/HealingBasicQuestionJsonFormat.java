package com.afterhugging.afterhugging.question.dto;

import com.afterhugging.afterhugging.question.dto.enums.QuestionBasicCategory;
import com.afterhugging.afterhugging.question.dto.temp.HealingQuestionJsonFormat;

public record HealingBasicQuestionJsonFormat(
	String text,
	QuestionBasicCategory type) implements HealingQuestionJsonFormat<QuestionBasicCategory> {
	@Override
	public boolean reversed() {
		return type == QuestionBasicCategory.NEGATIVE;
	}

	@Override
	public QuestionBasicCategory category() {
		return type;
	}
}
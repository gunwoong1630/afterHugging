package com.afterhugging.afterhugging.question.dto;

import com.afterhugging.afterhugging.question.dto.enums.QuestionBasicCategory;

public record HealingBasicQuestionDetail(
	int id,
	String text,
	QuestionBasicCategory category,
	boolean reversed
) {
}

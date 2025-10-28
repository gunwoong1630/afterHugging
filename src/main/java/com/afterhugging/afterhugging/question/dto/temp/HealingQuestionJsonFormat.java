package com.afterhugging.afterhugging.question.dto.temp;

public interface HealingQuestionJsonFormat<C extends QuestionCategory> {
	String text();

	C category();

	boolean reversed();
}

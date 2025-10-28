package com.afterhugging.afterhugging.question.dto;

public interface HealingQuestionJsonFormat<T> {
	String getText();

	T getCategory();

	boolean isReversed();
}

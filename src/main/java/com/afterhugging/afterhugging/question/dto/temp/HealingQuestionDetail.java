package com.afterhugging.afterhugging.question.dto.temp;

import lombok.Getter;

@Getter
public class HealingQuestionDetail<T extends QuestionCategory> {
	private final int id;
	private final String text;
	private final T category;
	private final boolean reversed;

	public HealingQuestionDetail(int id, String text, T category, boolean reversed) {
		this.id = id;
		this.text = text;
		this.category = category;
		this.reversed = reversed;
	}
}

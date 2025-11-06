package com.afterhugging.afterhugging.question.dto.enums;

import com.afterhugging.afterhugging.question.dto.enums.advice.EmotionalAdvice;
import com.afterhugging.afterhugging.question.dto.temp.QuestionCategory;

import lombok.Getter;

@Getter
public enum QuestionAdvancedCategory implements QuestionCategory {
	LOSS_ACCEPTANCE("상실 수용", "자신의 상실을 받아들이는 능력", "LA", EmotionalAdvice.LOSS_ACCEPTANCE_ADVICE),
	EMOTIONAL_STABILITY("정서 안정", "감정을 안정적으로 관리하는 능력", "ES", EmotionalAdvice.EMOTIONAL_STABILITY_ADVICE),
	SELF_RECOVERY("자기 회복", "스트레스나 어려움을 스스로 회복하는 능력", "SR", EmotionalAdvice.SELF_RECOVERY_ADVICE),
	FUTURE_HOPE("미래 희망", "미래에 대한 긍정적인 기대와 희망", "FH", EmotionalAdvice.FUTURE_HOPE_ADVICE),
	SOCIAL_CONNECTION("사회적 연결", "사회적 관계를 유지하고 연결하는 능력", "SC", EmotionalAdvice.SOCIAL_CONNECTION_ADVICE);

	private final String name;
	private final String description;
	private final String shortName;
	private final EmotionalAdvice emotionalAdvice;

	QuestionAdvancedCategory(String name, String description, String shortName, EmotionalAdvice emotionalAdvice) {
		this.name = name;
		this.description = description;
		this.shortName = shortName;
		this.emotionalAdvice = emotionalAdvice;
	}

}

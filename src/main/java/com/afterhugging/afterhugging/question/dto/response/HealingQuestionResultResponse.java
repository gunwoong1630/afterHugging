package com.afterhugging.afterhugging.counsel.api.gemini.dto.response;

public record HealingQuestionResultResponse(
	int score,
	String stage
) {
}

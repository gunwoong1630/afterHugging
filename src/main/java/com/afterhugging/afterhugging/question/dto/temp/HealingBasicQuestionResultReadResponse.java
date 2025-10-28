package com.afterhugging.afterhugging.question.dto.temp;

import com.afterhugging.afterhugging.question.dto.enums.BreakupAcceptanceStage;

public record HealingBasicQuestionResultReadResponse(
	int score,
	String stage,
	String stageDesc
) {

	public HealingBasicQuestionResultReadResponse(int score, BreakupAcceptanceStage stage) {
		this(score, stage.getStageName(), stage.getDescription());
	}
}

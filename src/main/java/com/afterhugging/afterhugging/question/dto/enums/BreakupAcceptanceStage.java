package com.afterhugging.afterhugging.question.dto.enums;

import com.afterhugging.afterhugging.global.exception.message.QuestionExceptionMessage;
import com.afterhugging.afterhugging.global.exception.type.QuestionException;

import lombok.Getter;

@Getter
public enum BreakupAcceptanceStage {
	DENIAL(20, 35, "부정", "아직 이별을 받아들이지 못하고 현실을 부정하는 단계"),
	ANGER(36, 50, "분노", "이별로 인한 화, 원망, 분노가 나타나는 단계"),
	BARGAINING_DEPRESSION(51, 65, "타협/우울", "타협하거나 우울감을 느끼며 상황을 받아들이려 하는 단계"),
	ACCEPTANCE(66, 80, "수용", "이별을 점차 받아들이고 감정을 조절하는 단계"),
	FULL_ACCEPTANCE(81, 100, "완전한 수용", "이별을 완전히 받아들이고 감정적으로 안정된 단계");

	private final int minScore;
	private final int maxScore;
	private final String stageName;
	private final String description;

	BreakupAcceptanceStage(int minScore, int maxScore, String stageName, String description) {
		this.minScore = minScore;
		this.maxScore = maxScore;
		this.stageName = stageName;
		this.description = description;
	}

	// 점수로 단계 반환
	public static BreakupAcceptanceStage fromScore(int score) {
		for (BreakupAcceptanceStage stage : values()) {
			if (score >= stage.minScore && score <= stage.maxScore) {
				return stage;
			}
		}
		throw new QuestionException(QuestionExceptionMessage.EXCEED_RANGE);
	}

}

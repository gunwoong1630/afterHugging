package com.afterhugging.afterhugging.question.dto.enums;

import lombok.Getter;

@Getter
public enum RecoveryStage {
	// 30문항 * 최대 점수 5
	GROWTH("성장 단계", 135),
	ACCEPTANCE("수용 단계", 115),
	ANGER_LINGER("분노/미련 단계", 75),
	SADNESS("슬픔 단계", 0);

	private final String displayName;
	private final int minScore;

	RecoveryStage(String displayName, int minScore) {
		this.displayName = displayName;
		this.minScore = minScore;
	}

	public static RecoveryStage fromScore(int score) {
		for (RecoveryStage stage : RecoveryStage.values()) {
			if (score > stage.minScore) {
				return stage;
			}
		}
		return SADNESS; // 최대 점수 이상일 경우 가장 높은 단계 반환
	}
}

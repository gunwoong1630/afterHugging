package com.afterhugging.afterhugging.question.dto.enums.advice;

public enum EmotionalAdvice {
	LOSS_ACCEPTANCE_ADVICE("아직 상실을 받아들이기 어려운 상태입니다. 억지로 잊으려 하기보다, 슬픔을 자연스럽게 경험하세요.",
		"현실을 인식하려는 마음이 생기고 있습니다. 감정을 표현해보세요.",
		"이별의 의미를 조금씩 받아들이고 있습니다. 자신에게 따뜻한 말을 건네보세요.", "상실을 수용하고, 감정이 차분히 정리되고 있습니다.",
		"완전히 수용 단계에 도달했습니다. 새로운 시작을 준비해도 좋습니다."),
	EMOTIONAL_STABILITY_ADVICE("감정 기복이 크고 마음이 불안정한 상태입니다. 스스로를 탓하지 말고 충분히 쉬세요.",
		"감정의 파도가 잦아들고 있습니다. 감정을 일기에 써보는 것도 도움이 됩니다.",
		"감정의 균형을 되찾아가는 중입니다. 자신을 위로할 수 있는 방법을 찾아보세요.",
		"감정이 안정되며 일상으로의 회복이 진행 중입니다. 명상이나 산책이 도움이 됩니다.",
		"정서적으로 매우 안정된 상태입니다. 자신의 감정을 건강하게 다루고 있습니다."),
	SELF_RECOVERY_ADVICE("아직 자신을 돌볼 여유가 없습니다. 자신을 비난하지 말고 충분히 쉬어주세요.",
		"조금씩 자신에게 집중하려는 노력이 보입니다. 작은 습관부터 시작해보세요.",
		"자신을 회복하려는 의지가 생기고 있습니다. 좋아하는 일을 해보세요.",
		"자기 돌봄이 자리 잡고 있습니다. 스스로를 칭찬하세요.",
		"완전히 자신을 회복했습니다. 더욱 성장한 자신을 느껴보세요."),
	FUTURE_HOPE_ADVICE("아직 미래에 대한 희망이 보이지 않습니다. 지금은 잠시 멈춰 서 있어도 괜찮습니다.",
		"조심스럽게 새로운 가능성을 떠올리고 있습니다. 작은 계획을 세워보세요.",
		"미래를 향한 의지가 생기고 있습니다. 새로운 목표를 시도해보세요.",
		"긍정적인 마음으로 미래를 준비하고 있습니다. 당신의 노력은 빛을 발할 것입니다.",
		"미래에 대한 희망이 충만합니다. 자신이 원하는 방향으로 나아갈 준비가 되어 있습니다."),
	SOCIAL_CONNECTION_ADVICE("타인과의 관계가 단절된 느낌입니다. 혼자가 아님을 기억하세요.",
		"조심스럽게 주변 사람들과 다시 연결되려는 시도가 보입니다.",
		"가까운 사람들과의 교류가 점차 회복되고 있습니다.",
		"사회적 관계가 안정적으로 유지되고 있습니다. 새로운 만남도 시도해보세요.",
		"주변과 깊이 연결되어 있으며, 건강한 관계를 즐기고 있습니다.");

	private final String veryBadAdvice;
	private final String badAdvice;
	private final String normalAdvice;
	private final String goodAdvice;
	private final String veryGoodAdvice;

	EmotionalAdvice(String veryBadAdvice, String badAdvice, String normalAdvice, String goodAdvice,
		String veryGoodAdvice) {
		this.veryBadAdvice = veryBadAdvice;
		this.badAdvice = badAdvice;
		this.normalAdvice = normalAdvice;
		this.goodAdvice = goodAdvice;
		this.veryGoodAdvice = veryGoodAdvice;
	}

	public String getAdvice(int score) {
		if (score <= 19) {
			return veryBadAdvice;
		} else if (score <= 29) {
			return badAdvice;
		} else if (score <= 39) {
			return normalAdvice;
		} else if (score <= 45) {
			return goodAdvice;
		} else {
			return veryGoodAdvice;
		}
	}
}

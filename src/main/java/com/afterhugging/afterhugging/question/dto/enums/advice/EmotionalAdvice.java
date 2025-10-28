package com.afterhugging.afterhugging.question.dto.enums.advice;

public enum LossAcceptanceAdvice implements BreakupAcceptanceAdvice {
	VERY_BAD("아직 상실을 받아들이기 어려운 상태입니다. 억지로 잊으려 하기보다, 슬픔을 자연스럽게 경험하세요."),
	BAD("현실을 인식하려는 마음이 생기고 있습니다. 감정을 표현해보세요."),
	NORMAL("이별의 의미를 조금씩 받아들이고 있습니다. 자신에게 따뜻한 말을 건네보세요."),
	GOOD("상실을 수용하고, 감정이 차분히 정리되고 있습니다."),
	VERY_GOOD("완전히 수용 단계에 도달했습니다. 새로운 시작을 준비해도 좋습니다.");

	private final String advice;

	LossAcceptanceAdvice(String advice) {
		this.advice = advice;
	}

	@Override
	public String getVeryBadAdvice() {
		return getVeryBadAdvice();
	}

	@Override
	public String getBadAdvice() {
		return getBadAdvice();
	}

	@Override
	public String getNormalAdvice() {
		return getNormalAdvice();
	}

	@Override
	public String getGoodAdvice() {
		return getGoodAdvice();
	}

	@Override
	public String getVeryGoodAdvice() {
		return getVeryGoodAdvice();
	}
}

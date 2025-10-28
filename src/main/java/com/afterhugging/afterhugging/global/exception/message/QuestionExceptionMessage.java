package com.afterhugging.afterhugging.global.exception.message;

import lombok.Getter;

@Getter
public enum QuestionExceptionMessage implements ExceptionMessage {
	NO_QUESTION("존재하지 않는 사연입니다.", 404),
	EXCEED_RANGE("점수 범위를 벗어났습니다.", 404);

	private final String message;
	private final int code;

	QuestionExceptionMessage(String message, int code) {
		this.message = message;
		this.code = code;
	}
}

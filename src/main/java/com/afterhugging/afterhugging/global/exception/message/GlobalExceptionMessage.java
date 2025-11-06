package com.afterhugging.afterhugging.global.exception.message;

import lombok.Getter;

@Getter
public enum GlobalExceptionMessage implements ExceptionMessage {
	JSON_EXCEPTION("적합하지 않는 직렬화/역직렬화 입니다.", 404);

	private final String message;
	private final int code;

	GlobalExceptionMessage(String message, int code) {
		this.message = message;
		this.code = code;
	}
}

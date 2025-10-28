package com.afterhugging.afterhugging.global.exception.message;

import lombok.Getter;

@Getter
public enum CounselExceptionMessage implements ExceptionMessage {
	INVALID_JSON("적합하지 않는 직렬화/역직렬화 입니다.", 404);

	private final String message;
	private final int code;

	CounselExceptionMessage(String message, int code) {
		this.message = message;
		this.code = code;
	}
}

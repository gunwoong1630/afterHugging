package com.afterhugging.afterhugging.global.exception.message;

import lombok.Getter;

@Getter
public enum MessageExceptionMessage implements ExceptionMessage {
	NO_MESSAGE("존재하지 않는 메세지입니다.",404),;

	private final String message;
	private final int code;

	MessageExceptionMessage(String message, int code) {
		this.message = message;
		this.code = code;
	}
}

package com.afterhugging.afterhugging.global.exception.message;

import lombok.Getter;

@Getter
public enum MemberExceptionMessage implements ExceptionMessage {
	NO_OAUTH2("존재하지 oauth2 입니다",404),
	INVALID_NICKNAME("유효하지 않은 닉네임입니다",400),;

	private final String message;
	private final int code;

	MemberExceptionMessage(String message, int code) {
		this.message = message;
		this.code = code;
	}
}

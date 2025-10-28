package com.afterhugging.afterhugging.global.exception.message;

import lombok.Getter;

@Getter
public enum StoryExceptionMessage implements ExceptionMessage {
	NO_STORY("존재하지 않는 사연입니다.",404),;

	private final String message;
	private final int code;

	StoryExceptionMessage(String message, int code) {
		this.message = message;
		this.code = code;
	}
}

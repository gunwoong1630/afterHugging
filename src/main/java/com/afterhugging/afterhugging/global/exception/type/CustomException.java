package com.afterhugging.afterhugging.global.exception.type;

import com.afterhugging.afterhugging.global.exception.message.ExceptionMessage;

import lombok.Getter;

@Getter
public class CustomException extends RuntimeException {
	private final int code;

	public CustomException(ExceptionMessage message) {
		super(message.getMessage());
		this.code = message.getCode();
	}
}

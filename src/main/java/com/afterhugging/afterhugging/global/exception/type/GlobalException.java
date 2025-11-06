package com.afterhugging.afterhugging.global.exception.type;

import com.afterhugging.afterhugging.global.exception.message.ExceptionMessage;

public class GlobalException extends CustomException{
	public GlobalException(ExceptionMessage message) {
		super(message);
	}
}

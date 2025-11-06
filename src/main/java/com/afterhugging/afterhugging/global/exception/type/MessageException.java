package com.afterhugging.afterhugging.global.exception.type;

import com.afterhugging.afterhugging.global.exception.message.ExceptionMessage;

public class MessageException extends CustomException{
	public MessageException(ExceptionMessage message) {
		super(message);
	}
}

package com.afterhugging.afterhugging.global.utils;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.afterhugging.afterhugging.global.exception.message.ExceptionMessage;

import lombok.experimental.UtilityClass;

@UtilityClass
public class ResponseUtils {

	public <T> ResponseEntity<T> response(T body, HttpStatus status) {
		if (body == null) {
			return ResponseEntity.status(status).build();
		}
		return ResponseEntity.status(status).body(body);
	}

	public <T> ResponseEntity<T> ok(T body) {
		if (body == null) {
			return ResponseEntity.status(HttpStatus.OK).build();
		}
		return ResponseEntity.ok(body);
	}

	public ResponseEntity<Void> fail(ExceptionMessage message) {
		return ResponseEntity.status(message.getCode()).build();
	}
}

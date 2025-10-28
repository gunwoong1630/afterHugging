package com.afterhugging.afterhugging.global.dto;

public interface EntityCreateRequest<T> {
	T toEntity(Long memberId);
}

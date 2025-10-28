package com.afterhugging.afterhugging.message.dto.request;

public record BreakupMessageCreateRequest(
	String title,
	String content,
	Long memberId,
	Double latitude,
	Double longitude
) {
}

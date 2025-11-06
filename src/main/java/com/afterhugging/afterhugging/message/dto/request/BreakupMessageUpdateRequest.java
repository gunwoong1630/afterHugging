package com.afterhugging.afterhugging.message.dto.request;

public record BreakupMessageUpdateRequest(
	Long messageId,
	String title,
	String content
) {
}

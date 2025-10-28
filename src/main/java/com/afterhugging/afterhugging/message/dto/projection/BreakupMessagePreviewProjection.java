package com.afterhugging.afterhugging.message.dto.projection;

public record BreakupMessagePreviewProjection(
	Long messageId,
	String title,
	int viewCnt) {
}

package com.afterhugging.afterhugging.message.dto.projection;

import java.time.LocalDateTime;

public record BreakupMessageProjection(
	Long messageId,
	String title,
	LocalDateTime createdAt) {
}

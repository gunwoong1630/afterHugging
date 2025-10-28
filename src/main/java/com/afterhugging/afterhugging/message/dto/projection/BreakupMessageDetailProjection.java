package com.afterhugging.afterhugging.message.dto.projection;

import java.time.LocalDateTime;

public record BreakupMessageDetailProjection(
	Long messageId,
	String title,
	String content,
	Long s2CellId,
	LocalDateTime createdAt) {
}

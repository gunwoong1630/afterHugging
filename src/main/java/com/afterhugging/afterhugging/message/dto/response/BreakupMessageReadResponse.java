package com.afterhugging.afterhugging.message.dto.response;

import java.time.LocalDateTime;

public record BreakupMessageReadRawResponse(
	Long messageId,
	String nickname,
	String title,
	String content,
	Long s2CellId,
	LocalDateTime createdAt
) {
}

package com.afterhugging.afterhugging.story.dto.projection;

import java.time.LocalDateTime;

public record BreakupStoryProjection(
	Long id,
	Long memberId,
	String title,
	int recommendCnt,
	int viewCnt,
	LocalDateTime createdAt) {
}

package com.afterhugging.afterhugging.story.dto.projection;

import java.time.LocalDateTime;

public record BreakupStoryProjection(
	Long storyId,
	Long memberId,
	String nickname,
	String title,
	int recommendCnt,
	int viewCnt,
	LocalDateTime createdAt) {
}

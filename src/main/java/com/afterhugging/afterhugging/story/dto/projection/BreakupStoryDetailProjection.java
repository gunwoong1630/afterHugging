package com.afterhugging.afterhugging.story.dto.projection;

import java.time.LocalDateTime;

public record BreakupStoryDetailProjection(
	Long storyId,
	Long memberId,
	String nickname,
	String title,
	String content,
	int recommendCnt,
	int viewCnt,
	LocalDateTime createdAt) {
}

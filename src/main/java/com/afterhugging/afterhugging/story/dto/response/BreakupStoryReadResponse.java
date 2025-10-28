package com.afterhugging.afterhugging.story.dto.response;

import java.time.LocalDateTime;

import com.afterhugging.afterhugging.story.domain.BreakupStory;

/**
 * DTO for {@link BreakupStory}
 */
public record BreakupStoryDetailReadResponse(
	LocalDateTime createdAt, LocalDateTime updatedAt,
	String memberNickname, Long storyId, Long memberId, String title, String content, int viewCnt, int recommendCnt) {
}
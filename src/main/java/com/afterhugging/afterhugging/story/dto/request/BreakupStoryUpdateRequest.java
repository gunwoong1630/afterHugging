package com.afterhugging.afterhugging.story.dto.request;

import com.afterhugging.afterhugging.story.domain.BreakupStory;

/**
 * DTO for {@link BreakupStory}
 */
public record BreakupStoryCreateRequest(
	Long memberId, String title, String content) {
}
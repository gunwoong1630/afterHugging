package com.afterhugging.afterhugging.story.dto.request;

import com.afterhugging.afterhugging.story.domain.BreakupStory;

/**
 * DTO for {@link BreakupStory}
 */
public record BreakupStoryUpdateRequest(
	Long storyId, String title, String content) {
}
package com.afterhugging.afterhugging.story.dto.request;

public record BreakupStoryCommentUpdateRequest(
	Long commentId,
	String content
) {
}

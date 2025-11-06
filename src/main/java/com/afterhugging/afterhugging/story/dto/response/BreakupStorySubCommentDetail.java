package com.afterhugging.afterhugging.story.dto.response;

import java.time.LocalDateTime;

public record BreakupStorySubCommentDetail(
	Long commentId,
	Long subCommentId,
	Long memberId,
	String name,
	String content,
	LocalDateTime createdAt
) {
}

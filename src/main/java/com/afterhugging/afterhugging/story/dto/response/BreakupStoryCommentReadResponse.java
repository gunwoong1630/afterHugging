package com.afterhugging.afterhugging.story.dto.response;

import java.util.List;

public record BreakupStoryCommentReadResponse(
	List<BreakupStorySubCommentDetail> details,
	Long commentId,
	Long memberId,
	String name,
	String content
) {
}

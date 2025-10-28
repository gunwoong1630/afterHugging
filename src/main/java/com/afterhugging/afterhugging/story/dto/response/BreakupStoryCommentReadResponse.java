package com.afterhugging.afterhugging.story.dto.response;

import java.util.List;

public record BreakupStoryCommentDetail(
	List<BreakupStorySubCommentDetail> details,
	Long commentId,
	Long memberId,
	String nickname,
	String content
) {
}

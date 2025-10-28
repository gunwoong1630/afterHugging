package com.afterhugging.afterhugging.story.dto.request;

import com.afterhugging.afterhugging.global.dto.EntityCreateRequest;
import com.afterhugging.afterhugging.story.domain.BreakupStorySubComment;

public record BreakupStorySubCommentCreateRequest(
	Long parentId, String content
) implements EntityCreateRequest<BreakupStorySubComment> {
	@Override
	public BreakupStorySubComment toEntity(Long memberId) {
		return BreakupStorySubComment.builder()
			.commentId(parentId)
			.memberId(memberId)
			.content(content)
			.build();
	}
}

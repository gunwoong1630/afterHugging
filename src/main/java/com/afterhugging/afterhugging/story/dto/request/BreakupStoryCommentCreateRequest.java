package com.afterhugging.afterhugging.story.dto.request;

import com.afterhugging.afterhugging.global.dto.EntityCreateRequest;
import com.afterhugging.afterhugging.story.domain.BreakupStoryComment;

public record BreakupStoryCommentCreateRequest(
	Long parentId, String content
) implements EntityCreateRequest<BreakupStoryComment> {
	@Override
	public BreakupStoryComment toEntity(Long memberId) {
		return BreakupStoryComment.builder()
			.storyId(parentId)
			.memberId(memberId)
			.content(content)
			.build();
	}
}

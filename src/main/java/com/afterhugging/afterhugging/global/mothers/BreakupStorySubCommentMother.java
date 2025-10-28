package com.afterhugging.afterhugging.global.mothers;

import com.afterhugging.afterhugging.story.domain.BreakupStorySubComment;

import lombok.experimental.UtilityClass;

@UtilityClass
public class BreakupStorySubCommentMother extends EntityMother {

	public BreakupStorySubComment mock(Long storyId) {
		return BreakupStorySubComment.builder()
			.commentId(storyId)
			.memberId(getRandomLong())
			.content("test content " + getRandomInt(100))
			.build();
	}

	public BreakupStorySubComment mock(Long storyId, Long memberId) {
		return BreakupStorySubComment.builder()
			.commentId(storyId)
			.memberId(memberId)
			.content("test content " + getRandomInt(100))
			.build();
	}

}

package com.afterhugging.afterhugging.global.mothers;

import static com.afterhugging.afterhugging.global.mothers.EntityMother.*;

import com.afterhugging.afterhugging.story.domain.BreakupStoryComment;

import lombok.experimental.UtilityClass;

@UtilityClass
public class BreakupStoryCommentMother extends EntityMother {

	public BreakupStoryComment mock(Long storyId) {
		return BreakupStoryComment.builder()
			.storyId(storyId)
			.memberId(getRandomLong())
			.content("test content " + getRandomInt(100))
			.build();
	}

	public BreakupStoryComment mock(Long storyId, Long memberId) {
		return BreakupStoryComment.builder()
			.storyId(storyId)
			.memberId(memberId)
			.content("test content " + getRandomInt(100))
			.build();
	}

}

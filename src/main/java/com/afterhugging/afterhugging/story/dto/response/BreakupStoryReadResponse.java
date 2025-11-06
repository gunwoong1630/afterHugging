package com.afterhugging.afterhugging.story.dto.response;

import com.afterhugging.afterhugging.global.utils.TimeUtils;
import com.afterhugging.afterhugging.story.domain.BreakupStory;
import com.afterhugging.afterhugging.story.dto.projection.BreakupStoryProjection;

/**
 * DTO for {@link BreakupStory}
 */
public record BreakupStoryReadResponse(
	String createdAt,
	String nickname, Long storyId, Long memberId, String title, int viewCnt, int recommendCnt) {

	public static BreakupStoryReadResponse from(BreakupStoryProjection projection) {
		return new BreakupStoryReadResponse(
			TimeUtils.friendlyDateFormatFrom(projection.createdAt()),
			projection.nickname(), projection.storyId(), projection.memberId(),
			projection.title(), projection.viewCnt(), projection.recommendCnt()
		);
	}

}
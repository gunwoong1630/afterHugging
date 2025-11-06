package com.afterhugging.afterhugging.story.dto.response;

import java.time.LocalDateTime;

import com.afterhugging.afterhugging.global.utils.TimeUtils;
import com.afterhugging.afterhugging.story.domain.BreakupStory;
import com.afterhugging.afterhugging.story.dto.projection.BreakupStoryDetailProjection;

/**
 * DTO for {@link BreakupStory}
 */
public record BreakupStoryDetailReadResponse(
	String createdAt,
	Long storyId, Long memberId, String nickname, String title, String content, int viewCnt, int recommendCnt) {

	public static BreakupStoryDetailReadResponse from(BreakupStoryDetailProjection projection) {
		return new BreakupStoryDetailReadResponse(
			TimeUtils.dateFormatFrom(projection.createdAt()),
			projection.storyId(),
			projection.memberId(),
			projection.nickname(),
			projection.title(),
			projection.content(),
			projection.viewCnt(),
			projection.recommendCnt()
		);
	}
}
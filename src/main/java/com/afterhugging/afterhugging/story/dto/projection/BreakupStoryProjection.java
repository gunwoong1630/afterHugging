package com.afterhugging.afterhugging.story.dto.projection;

import java.time.LocalDateTime;

public interface BreakupStoryPreviewDetailProjection {
	Long getId();
	String getTitle();
	int getRecommendCnt();
	LocalDateTime getCreatedAt();
}

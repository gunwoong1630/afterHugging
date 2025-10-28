package com.afterhugging.afterhugging.story.dto.response;

import java.util.List;

import com.afterhugging.afterhugging.story.dto.projection.BreakupStoryPreviewProjection;
import com.afterhugging.afterhugging.story.dto.projection.BreakupStoryProjection;

public record BreakupStoryReadRandomPreviewResponse (
	List<BreakupStoryProjection> details
){
}

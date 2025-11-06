package com.afterhugging.afterhugging.story.dto.response;

import java.util.List;

import com.afterhugging.afterhugging.story.dto.projection.BreakupStoryPreviewProjection;

public record BreakupStoryPreviewReadResponse(
	List<BreakupStoryPreviewProjection> details
){
}

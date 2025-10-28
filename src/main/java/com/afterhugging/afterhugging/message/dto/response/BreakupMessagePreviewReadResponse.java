package com.afterhugging.afterhugging.message.dto.response;

import java.util.List;

import com.afterhugging.afterhugging.message.dto.projection.BreakupMessagePreviewProjection;

public record BreakupMessageReadPreviewResponse(
	List<BreakupMessagePreviewProjection> details
) {
}

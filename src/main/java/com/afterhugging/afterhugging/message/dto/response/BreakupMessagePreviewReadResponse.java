package com.afterhugging.afterhugging.message.dto.response;

import java.util.List;

import com.afterhugging.afterhugging.message.dto.projection.BreakupMessagePreviewProjection;

public record BreakupMessagePreviewReadResponse(
	List<BreakupMessagePreviewProjection> details
) {
}

package com.afterhugging.afterhugging.message.dto.response;

import com.afterhugging.afterhugging.global.utils.TimeUtils;
import com.afterhugging.afterhugging.message.dto.projection.BreakupMessageProjection;

public record BreakupMessageReadResponse(
	Long messageId,
	String title,
	String createdAt
) {

	public static BreakupMessageReadResponse from(BreakupMessageProjection projection) {
		return new BreakupMessageReadResponse(
			projection.messageId(),
			projection.title(),
			TimeUtils.friendlyDateFormatFrom(projection.createdAt())
		);
	}

}

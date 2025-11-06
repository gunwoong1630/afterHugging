package com.afterhugging.afterhugging.message.dto.response;

import java.time.LocalDateTime;

import com.afterhugging.afterhugging.global.s2.utils.S2Utils;
import com.afterhugging.afterhugging.message.dto.projection.BreakupMessageDetailProjection;

public record BreakupMessageDetailReadResponse(
	Long messageId,
	String title,
	String content,
	Double latitude,
	Double longitude,
	LocalDateTime createdAt
) {

	public static BreakupMessageDetailReadResponse from(BreakupMessageDetailProjection projection) {
		if (projection.s2CellId() == 0L) {
			return new BreakupMessageDetailReadResponse(
				projection.messageId(),
				projection.title(),
				projection.content(),
				0.0,
				0.0,
				projection.createdAt()
			);
		}
		double[] latLng = S2Utils.toLatLng(projection.s2CellId());
		return new BreakupMessageDetailReadResponse(
			projection.messageId(),
			projection.title(),
			projection.content(),
			latLng[0],
			latLng[1],
			projection.createdAt()
		);
	}
}

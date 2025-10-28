package com.afterhugging.afterhugging.message.dto.response;

import java.time.LocalDateTime;

import com.afterhugging.afterhugging.global.s2.utils.S2Utils;

public record BreakupMessageReadRawResponse(
	Long messageId,
	String nickname,
	String title,
	String content,
	Long s2CellId,
	LocalDateTime createdAt
) {

	public BreakupMessageReadResponse s2ToLatAndLng() {
		if (s2CellId == 0L) {
			return new BreakupMessageReadResponse(
				messageId,
				nickname,
				title,
				content,
				0.0,
				0.0,
				createdAt
			);
		}
		double[] latLng = S2Utils.toLatLng(s2CellId);
		return new BreakupMessageReadResponse(
			messageId,
			nickname,
			title,
			content,
			latLng[0],
			latLng[1],
			createdAt
		);
	}
}

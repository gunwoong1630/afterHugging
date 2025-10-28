package com.afterhugging.afterhugging.message.dto.request;

import static com.afterhugging.afterhugging.message.service.BreakupMessageService.*;

import com.afterhugging.afterhugging.global.dto.EntityCreateRequest;
import com.afterhugging.afterhugging.global.s2.utils.S2Utils;
import com.afterhugging.afterhugging.message.domain.BreakupMessage;

import jakarta.validation.constraints.NotEmpty;

public record BreakupMessageCreateRequest(
	@NotEmpty
	String title,
	String content,
	Double latitude,
	Double longitude
) implements EntityCreateRequest<BreakupMessage> {

	@Override
	public BreakupMessage toEntity(Long memberId) {
		if (latitude == 0.0 || longitude == 0.0) {
			return BreakupMessage.builder()
				.title(title)
				.content(content)
				.memberId(memberId)
				.s2CellId(0L)
				.build();
		}
		return BreakupMessage.builder()
			.title(title)
			.content(content)
			.memberId(memberId)
			.s2CellId(S2Utils.getCellId(latitude,longitude,S2_LEVEL)).build();
	}
}

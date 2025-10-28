package com.afterhugging.afterhugging.counsel.dto.response;

import com.afterhugging.afterhugging.counsel.dto.enums.GeminiRole;

public record CounselReadResponse(
	GeminiRole role,
	String text
) {
}

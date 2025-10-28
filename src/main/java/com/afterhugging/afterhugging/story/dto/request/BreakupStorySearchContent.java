package com.afterhugging.afterhugging.story.dto.request;

import com.afterhugging.afterhugging.global.querydsl.enums.PostSearchRangeType;
import com.afterhugging.afterhugging.global.querydsl.enums.PostSortType;

public record BreakupStorySearchContent(
	String keyword,
	PostSearchRangeType postSearchRangeType,
	PostSortType postSortType
) {
}

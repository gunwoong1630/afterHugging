package com.afterhugging.afterhugging.global.querydsl.enums;

import java.util.List;

import lombok.Getter;

@Getter
public enum PostSearchRangeType {
	ONLY_TITLE("제목만"), ONLY_CONTENT("본문만"), TITLE_AND_CONTENT("제목과 본문"), NONE(null);
	private final String description;

	PostSearchRangeType(String description) {
		this.description = description;
	}
	public static List<PostSearchRangeType> getDescriptions() {
		return List.of(ONLY_TITLE, ONLY_CONTENT, TITLE_AND_CONTENT);
	}
}

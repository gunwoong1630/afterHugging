package com.afterhugging.afterhugging.global.querydsl.enums;

import java.util.List;

import lombok.Getter;

@Getter
public enum PostSortType {
	CREATED_AT_DESC("등록순"), RECOMMEND_CNT_DESC("추천순"), NONE(null);
	private final String description;

	PostSortType(String description) {
		this.description = description;
	}

	public static List<PostSortType> getDescriptions() {
		return List.of(CREATED_AT_DESC, RECOMMEND_CNT_DESC);
	}
}

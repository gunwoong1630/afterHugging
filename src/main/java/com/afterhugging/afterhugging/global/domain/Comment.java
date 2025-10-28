package com.afterhugging.afterhugging.global.domain;

import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;

@MappedSuperclass
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
@Getter
public class Comment extends BaseEntity {
	private Long parentId;
	private Long memberId;

	private String content;

	public Comment(Long parentId, Long memberId, String content) {
		this.parentId = parentId;
		this.memberId = memberId;
		this.content = content;
	}
}

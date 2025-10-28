package com.afterhugging.afterhugging.global.domain;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;

@MappedSuperclass
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
@Getter
public abstract class Post extends BaseEntity {

	private Long memberId;

	@Column(nullable = false)
	private String title;
	private String content;

	@Column(name = "view_cnt")
	private int viewCnt;

	public Post(Long memberId, String title, String content) {
		this.memberId = memberId;
		this.title = title;
		this.content = content;
		this.viewCnt = 0;
	}

}

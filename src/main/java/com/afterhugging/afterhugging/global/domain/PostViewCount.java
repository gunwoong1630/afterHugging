package com.afterhugging.afterhugging.global.domain;

import com.afterhugging.afterhugging.global.enums.PostType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "post_view_counts")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PostViewCount {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long postId;
	private Long memberId;
	@Enumerated(EnumType.STRING)
	private PostType postType;

	public PostViewCount(Long postId, PostType postType) {
		this.postId = postId;
		this.postType = postType;
	}

	public PostViewCount(Long postId, Long memberId, PostType postType) {
		this.postId = postId;
		this.memberId = memberId;
		this.postType = postType;
	}
}

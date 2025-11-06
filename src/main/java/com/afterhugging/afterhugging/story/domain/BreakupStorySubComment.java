package com.afterhugging.afterhugging.story.domain;

import com.afterhugging.afterhugging.global.domain.Comment;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "breakup_story_sub_comments")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class BreakupStorySubComment extends Comment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Builder
	public BreakupStorySubComment(Long commentId, Long memberId, String content) {
		super(commentId, memberId, content);
	}
}

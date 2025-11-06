package com.afterhugging.afterhugging.story.domain;

import com.afterhugging.afterhugging.global.domain.Post;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "breakup_stories")
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
@Getter
public class BreakupStory extends Post {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "recommend_cnt")
	private int recommendCnt;

	@Builder
	public BreakupStory(Long memberId, String title, String content, int recommendCnt) {
		super(memberId, title, content);
		this.recommendCnt = recommendCnt;
	}

}

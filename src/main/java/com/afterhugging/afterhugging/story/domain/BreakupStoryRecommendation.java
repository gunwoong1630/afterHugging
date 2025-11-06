package com.afterhugging.afterhugging.story.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "breakup_story_recommendations", indexes = {
	@Index(name = "idx_member_story", columnList = "memberId, storyId"),
	@Index(name = "idx_story_member", columnList = "storyId, memberId")}, uniqueConstraints = {
	@jakarta.persistence.UniqueConstraint(name = "uq_member_story", columnNames = {"memberId", "storyId"})})
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
public class BreakupStoryRecommendation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long memberId;
	private Long storyId;

	@Builder
	public BreakupStoryRecommendation(Long memberId, Long storyId) {
		this.memberId = memberId;
		this.storyId = storyId;
	}
}

package com.afterhugging.afterhugging.counsel.domain;

import javax.annotation.processing.Generated;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user_histories")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long memberId;

	@Column(columnDefinition = "jsonb")
	private String conversationJson; // ImmutableList<Part>를 JSON으로 저장

	@Builder
	public UserHistory(Long memberId, String conversationJson) {
		this.memberId = memberId;
		this.conversationJson = conversationJson;
	}
}

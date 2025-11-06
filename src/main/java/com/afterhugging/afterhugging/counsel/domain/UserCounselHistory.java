package com.afterhugging.afterhugging.counsel.domain;

import jakarta.persistence.Column;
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
@Table(name = "user_counsel_histories")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class UserCounselHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long memberId;

	@Column(columnDefinition = "json")
	private String conversationJson; // List<Content>를 JSON으로 저장

	@Builder
	public UserCounselHistory(Long memberId, String conversationJson) {
		this.memberId = memberId;
		this.conversationJson = conversationJson;
	}

	public void setConversationJson(String conversationJson) {
		this.conversationJson = conversationJson;
	}
}

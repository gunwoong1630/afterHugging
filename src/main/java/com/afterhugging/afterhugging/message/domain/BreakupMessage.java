package com.afterhugging.afterhugging.message.domain;

import com.afterhugging.afterhugging.global.domain.Post;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "breakup_messages")
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
@Getter
public class BreakupMessage extends Post {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long s2CellId;

	@Builder
	public BreakupMessage(Long memberId, Long s2CellId, String title, String content) {
		super(memberId, title, content);
		this.s2CellId = s2CellId;
	}
}

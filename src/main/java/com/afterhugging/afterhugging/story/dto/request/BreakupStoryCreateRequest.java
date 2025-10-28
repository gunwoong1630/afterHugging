package com.afterhugging.afterhugging.story.dto.request;

import com.afterhugging.afterhugging.global.dto.EntityCreateRequest;
import com.afterhugging.afterhugging.story.domain.BreakupStory;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO for {@link BreakupStory}
 */
public record BreakupStoryCreateRequest(@NotBlank @Size(max = 100) String title,
										@NotBlank @Size(max = 1000) String content)
	implements EntityCreateRequest<BreakupStory> {
	@Override
	public BreakupStory toEntity(Long memberId) {
		return BreakupStory.builder().memberId(memberId).title(title).content(content).build();
	}
}
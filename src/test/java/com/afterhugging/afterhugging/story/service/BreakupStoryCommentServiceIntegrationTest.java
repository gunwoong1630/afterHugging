package com.afterhugging.afterhugging.story.service;

import static org.assertj.core.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.PageRequest;

import com.afterhugging.afterhugging.global.config.JpaAuditingConfig;
import com.afterhugging.afterhugging.global.mothers.BreakupStoryCommentMother;
import com.afterhugging.afterhugging.global.mothers.BreakupStoryMother;
import com.afterhugging.afterhugging.global.mothers.BreakupStorySubCommentMother;
import com.afterhugging.afterhugging.story.domain.BreakupStory;
import com.afterhugging.afterhugging.story.domain.BreakupStoryComment;
import com.afterhugging.afterhugging.global.paging.PageResponse;
import com.afterhugging.afterhugging.story.dto.request.BreakupStoryCommentCreateRequest;
import com.afterhugging.afterhugging.story.dto.response.BreakupStoryCommentReadResponse;
import com.afterhugging.afterhugging.story.repository.BreakupStoryCommentRepository;
import com.afterhugging.afterhugging.story.repository.BreakupStoryRepository;
import com.afterhugging.afterhugging.story.repository.BreakupStorySubCommentRepository;

@DataJpaTest
@Import({BreakupStoryCommentService.class, JpaAuditingConfig.class})
class BreakupStoryCommentServiceIntegrationTest {
	@Autowired
	private BreakupStoryCommentService breakupStoryCommentService;
	@Autowired
	private BreakupStoryRepository breakupStoryRepository;
	@Autowired
	private BreakupStoryCommentRepository breakupStoryCommentRepository;
	@Autowired
	private BreakupStorySubCommentRepository breakupStorySubCommentRepository;

	@Test
	void should_createComment_when_givenValidInputs() {
		// Given
		Long memberId = -2L;
		String content = "This is a test comment.";
		BreakupStory savedStory = breakupStoryRepository.save(BreakupStoryMother.mock(memberId));

		// When
		breakupStoryCommentService.createEntity(memberId,
			new BreakupStoryCommentCreateRequest(savedStory.getId(), content));

		// Then
		List<BreakupStoryComment> result = breakupStoryCommentRepository.findBreakupStoryCommentsByParentId(
			savedStory.getId());
		assertThat(result).hasSize(1);
		assertThat(result.get(0).getContent()).isEqualTo(content);
	}

	@Test
	void should_readCommentsAndSubComments_when_givenValidInputs() {
		// Given
		Long memberId = -2L;
		BreakupStory savedStory = breakupStoryRepository.save(BreakupStoryMother.mock(memberId));

		// 댓글 10개, 대댓글 3개씩 생성
		for (int i = 0; i < 10; i++) {
			BreakupStoryComment savedComment = breakupStoryCommentRepository.save(
				BreakupStoryCommentMother.mock(savedStory.getId()));
			for (int j = 0; j < 3; j++) {
				breakupStorySubCommentRepository.save(
					BreakupStorySubCommentMother.mock(savedComment.getId())
				);
			}
		}

		// When
		PageResponse<BreakupStoryCommentReadResponse> result = breakupStoryCommentService.readComments(
			savedStory.getId(), PageRequest.of(0, 10));

		// Then
		assertThat(result).isNotNull();
		assertThat(result.getDetails()).hasSize(10);
		assertThat(result.getDetails().get(0).details()).hasSize(3);

	}

}
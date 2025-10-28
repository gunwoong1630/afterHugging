package com.afterhugging.afterhugging.story.service;

import static org.assertj.core.api.Assertions.*;

import java.util.Optional;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.PageRequest;

import com.afterhugging.afterhugging.global.config.JpaAuditingConfig;
import com.afterhugging.afterhugging.global.config.QueryDSLConfig;
import com.afterhugging.afterhugging.global.mothers.BreakupStoryMother;
import com.afterhugging.afterhugging.global.paging.PageResponse;
import com.afterhugging.afterhugging.global.querydsl.repository.BreakupStoryQueryDSLRepository;
import com.afterhugging.afterhugging.story.domain.BreakupStory;
import com.afterhugging.afterhugging.story.dto.request.BreakupStoryCreateRequest;
import com.afterhugging.afterhugging.story.dto.request.BreakupStoryUpdateRequest;
import com.afterhugging.afterhugging.story.dto.response.BreakupStoryDetailReadResponse;
import com.afterhugging.afterhugging.story.dto.response.BreakupStoryPreviewReadResponse;
import com.afterhugging.afterhugging.story.dto.response.BreakupStoryReadResponse;
import com.afterhugging.afterhugging.story.repository.BreakupStoryRepository;

@DataJpaTest
@Import({BreakupStoryService.class, JpaAuditingConfig.class, BreakupStoryQueryDSLRepository.class, QueryDSLConfig.class})
class BreakupStoryServiceIntegrationTest {
	@Autowired
	private BreakupStoryService breakupStoryService;
	@Autowired
	private BreakupStoryRepository breakupStoryRepository;

	@Test
	void should_createBreakupStory_when_givenValidInput() {
		// Given
		BreakupStory story = BreakupStoryMother.defaultStory();

		// When
		Long savedStoryId = breakupStoryService.createEntity(story.getMemberId(),
			new BreakupStoryCreateRequest(story.getTitle(),
				story.getContent()));

		// then
		Optional<BreakupStory> findStory = breakupStoryRepository.findById(savedStoryId);
		assertThat(findStory).isPresent();
		assertThat(findStory.get().getId()).isEqualTo(savedStoryId);
	}

	@Test
	void should_readBreakupStory_when_givenStoryDetailId() {
		// Given
		BreakupStory story = BreakupStoryMother.defaultStory();
		Long savedStoryId = breakupStoryRepository.save(story).getId();

		// When
		BreakupStoryDetailReadResponse result = breakupStoryService.readEntity(savedStoryId);

		// then
		assertThat(result).extracting(BreakupStoryDetailReadResponse::memberId, BreakupStoryDetailReadResponse::content,
				BreakupStoryDetailReadResponse::recommendCnt)
			.containsExactly(story.getMemberId(), story.getContent(), story.getRecommendCnt());
	}

	@Test
	void should_readRandomBreakupStoryPreviews_when_called() {
		// Given
		for (int i = 0; i < 20; i++) {
			breakupStoryRepository.save(BreakupStoryMother.defaultStory());
		}

		// When
		BreakupStoryPreviewReadResponse result = breakupStoryService.readBreakupStoryPreviews();

		// then
		assertThat(result.details()).hasSize(5);
	}

	@Test
	void should_readBreakupStoryDetailPreviews_when_called() {
		// Given
		int pageSize = 15;
		PageRequest pageable = PageRequest.of(0, pageSize);
		Long[] memberIds = new Long[] {1L, 2L};

		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 10; j++) {
				breakupStoryRepository.save(BreakupStoryMother.mock(memberIds[i]));
			}
		}

		// When
		PageResponse<BreakupStoryReadResponse> result1 = breakupStoryService.readBreakupStories(pageable);
		PageResponse<BreakupStoryReadResponse> result2 = breakupStoryService.readBreakupStories(memberIds[0],
			PageRequest.of(0, pageSize));

		// then
		Assertions.assertThat(result1.getDetails()).hasSize(15);
		Assertions.assertThat(result2.getDetails()).hasSize(10);
	}

	@Test
	void should_updateBreakupStory_when_givenValidInput() {
		// Given
		BreakupStory story = BreakupStoryMother.defaultStory();
		Long savedStoryId = breakupStoryRepository.save(story).getId();
		String updatedTitle = "Updated Title";
		String updatedContent = "Updated Content";

		// When
		breakupStoryService.updateEntity(
			new BreakupStoryUpdateRequest(savedStoryId, updatedTitle, updatedContent));

		// then
		Optional<BreakupStory> findStory = breakupStoryRepository.findById(savedStoryId);
		assertThat(findStory).isPresent();
		assertThat(findStory.get().getTitle()).isEqualTo(updatedTitle);
		assertThat(findStory.get().getContent()).isEqualTo(updatedContent);
	}

}
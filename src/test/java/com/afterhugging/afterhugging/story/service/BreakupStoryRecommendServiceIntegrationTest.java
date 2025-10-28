package com.afterhugging.afterhugging.story.service;

import static org.assertj.core.api.Assertions.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import com.afterhugging.afterhugging.global.config.JpaAuditingConfig;
import com.afterhugging.afterhugging.global.mothers.BreakupStoryMother;
import com.afterhugging.afterhugging.story.domain.BreakupStory;
import com.afterhugging.afterhugging.story.repository.BreakupStoryRecommendationRepository;
import com.afterhugging.afterhugging.story.repository.BreakupStoryRepository;

@DataJpaTest
@Import({BreakupStoryRecommendService.class, JpaAuditingConfig.class})
class BreakupStoryRecommendServiceIntegrationTest {
	@Autowired
	private BreakupStoryRecommendService breakupStoryRecommendService;
	@Autowired
	private BreakupStoryRecommendationRepository breakupStoryRecommendationRepository;
	@Autowired
	private BreakupStoryRepository breakupStoryRepository;

	@Test
	void should_recommendStory_when_givenValidMemberIdAndStoryId() {
		// Given
		BreakupStory savedStory = breakupStoryRepository.save(BreakupStoryMother.defaultStory());

		// When
		breakupStoryRecommendService.recommendStory(savedStory.getMemberId(), savedStory.getId());

		// Then
		Optional<BreakupStory> find = breakupStoryRepository.findById(savedStory.getId());
		boolean existed = breakupStoryRecommendationRepository.existsBreakupStoryRecommendationByMemberIdAndStoryId(
			savedStory.getMemberId(), savedStory.getId());
		assertThat(existed).isTrue();
		assertThat(find.get().getRecommendCnt()).isOne();
	}

	@Test
	void should_unrecommendStory_when_givenValidMemberIdAndStoryId() {
		// Given
		BreakupStory savedStory = breakupStoryRepository.save(BreakupStoryMother.defaultStory());
		breakupStoryRecommendService.recommendStory(savedStory.getMemberId(), savedStory.getId());

		// When
		breakupStoryRecommendService.recommendStory(savedStory.getMemberId(), savedStory.getId());

		// Then
		Optional<BreakupStory> find = breakupStoryRepository.findById(savedStory.getId());
		boolean existed = breakupStoryRecommendationRepository.existsBreakupStoryRecommendationByMemberIdAndStoryId(
			savedStory.getMemberId(), savedStory.getId());
		assertThat(existed).isFalse();
		assertThat(find.get().getRecommendCnt()).isZero();
	}

}
package com.afterhugging.afterhugging.story.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.afterhugging.afterhugging.story.domain.BreakupStoryRecommendation;
import com.afterhugging.afterhugging.story.repository.BreakupStoryRecommendationRepository;
import com.afterhugging.afterhugging.story.repository.BreakupStoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BreakupStoryRecommendService {
	private final BreakupStoryRepository breakupStoryRepository;
	private final BreakupStoryRecommendationRepository breakupStoryRecommendationRepository;

	public boolean isRecommended(Long memberId, Long storyId) {
		return breakupStoryRecommendationRepository.existsBreakupStoryRecommendationByMemberIdAndStoryId(memberId,
			storyId);
	}

	@Transactional
	public void recommendStory(Long memberId, Long storyId) {
		boolean existed = breakupStoryRecommendationRepository.existsBreakupStoryRecommendationByMemberIdAndStoryId(
			memberId,
			storyId);

		if (existed) {
			breakupStoryRecommendationRepository.deleteBreakupStoryRecommendationByMemberIdAndStoryId(memberId,
				storyId);
			breakupStoryRepository.decreaseRecommendCnt(storyId);
		} else {
			breakupStoryRecommendationRepository.save(
				BreakupStoryRecommendation.builder().memberId(memberId).storyId(storyId).build());
			breakupStoryRepository.increaseRecommendCnt(storyId);
		}
	}
}

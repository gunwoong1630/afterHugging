package com.afterhugging.afterhugging.story.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.afterhugging.afterhugging.story.domain.BreakupStoryRecommendation;

public interface BreakupStoryRecommendationRepository extends JpaRepository<BreakupStoryRecommendation, Long> {

	boolean existsBreakupStoryRecommendationByMemberIdAndStoryId(Long memberId, Long storyId);

	@Modifying(clearAutomatically = true)
	@Query("""
		DELETE FROM BreakupStoryRecommendation b
		WHERE b.memberId = :memberId AND b.storyId = :storyId
		""")
	void deleteBreakupStoryRecommendationByMemberIdAndStoryId(@Param("memberId") Long memberId,
		@Param("storyId") Long storyId);

}
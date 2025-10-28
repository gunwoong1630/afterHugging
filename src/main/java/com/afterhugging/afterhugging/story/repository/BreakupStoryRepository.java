package com.afterhugging.afterhugging.story.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.afterhugging.afterhugging.story.domain.BreakupStory;
import com.afterhugging.afterhugging.story.dto.projection.BreakupStoryDetailProjection;
import com.afterhugging.afterhugging.story.dto.projection.BreakupStoryPreviewProjection;
import com.afterhugging.afterhugging.story.dto.projection.BreakupStoryProjection;
import com.afterhugging.afterhugging.story.dto.response.BreakupStoryDetailReadResponse;

public interface BreakupStoryRepository extends JpaRepository<BreakupStory, Long> {
	@Query("""
			SELECT new com.afterhugging.afterhugging.story.dto.projection.BreakupStoryDetailProjection(
				b.id, b.memberId, m.nickname, b.title,b.content, b.recommendCnt,b.viewCnt,b.createdAt)
			FROM BreakupStory b
			LEFT JOIN Member m ON b.memberId = m.id
			WHERE b.id = :storyId
		""")
	Optional<BreakupStoryDetailProjection> findStoryById(@Param("storyId") Long storyId);

	@Query("""
			SELECT new com.afterhugging.afterhugging.story.dto.projection.BreakupStoryProjection(
				b.id, b.memberId, m.nickname, b.title, b.recommendCnt, b.viewCnt,b.createdAt
			)
			FROM BreakupStory b
			LEFT JOIN Member m ON b.memberId = m.id
			ORDER BY b.createdAt DESC
		""")
	Page<BreakupStoryProjection> findBreakupStoriesBy(Pageable pageable);

	@Query("""
			SELECT new com.afterhugging.afterhugging.story.dto.projection.BreakupStoryProjection(
				b.id, b.memberId, m.nickname, b.title, b.recommendCnt, b.viewCnt,b.createdAt
			)
			FROM BreakupStory b
			LEFT JOIN Member m ON b.memberId = m.id
			WHERE b.memberId = :memberId
			ORDER BY b.createdAt DESC
		""")
	Page<BreakupStoryProjection> findBreakupStoriesByMemberId(@Param("memberId") Long memberId, Pageable pageable);

	@Modifying(clearAutomatically = true)
	@Query("""
			UPDATE BreakupStory b SET b.content=:content, b.title=:title WHERE b.id=:storyId
		""")
	void updateBreakupStory(@Param("storyId") Long storyId, @Param("title") String title,
		@Param("content") String content);

	@Modifying(clearAutomatically = true)
	@Query("""
		UPDATE BreakupStory b SET b.recommendCnt = b.recommendCnt - 1 WHERE b.id = :storyId
		""")
	void decreaseRecommendCnt(@Param("storyId") Long storyId);

	@Modifying(clearAutomatically = true)
	@Query("""
		UPDATE BreakupStory b SET b.recommendCnt = b.recommendCnt + 1 WHERE b.id = :storyId
		""")
	void increaseRecommendCnt(@Param("storyId") Long storyId);

	@Query("""
		    SELECT new com.afterhugging.afterhugging.story.dto.projection.BreakupStoryPreviewProjection(
		        b.id, b.title,b.recommendCnt
		    )
		    FROM BreakupStory b
		    ORDER BY b.createdAt DESC
		""")
	List<BreakupStoryPreviewProjection> findTopByCreatedAtDesc(Pageable pageable);

	@Modifying
	@Query("UPDATE BreakupStory b SET b.createdAt = :createdAt WHERE b.id = :id")
	void updateCreatedAt(@Param("id") Long id, @Param("createdAt") LocalDateTime createdAt);


}
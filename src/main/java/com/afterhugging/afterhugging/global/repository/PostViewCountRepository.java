package com.afterhugging.afterhugging.global.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.afterhugging.afterhugging.global.domain.PostViewCount;

public interface PostViewCountRepository extends JpaRepository<PostViewCount, Long> {

	boolean existsByPostIdAndMemberId(Long postId, Long memberId);

	List<PostViewCount> findPostViewCountsByPostId(Long postId);

	@Modifying(clearAutomatically = true)
	@Query(value = """
		UPDATE breakup_stories p
		JOIN (
		    SELECT post_id, COUNT(*) AS cnt
		    FROM post_view_counts
		    GROUP BY post_id
		) pvc ON p.id = pvc.post_id
		SET p.view_cnt = p.view_cnt + pvc.cnt
		""", nativeQuery = true)
	void updateViewCountByBreakupStories();

	@Modifying(clearAutomatically = true)
	@Query(value = """
		UPDATE breakup_messages p
		JOIN (
		    SELECT post_id, COUNT(*) AS cnt
		    FROM post_view_counts
		    GROUP BY post_id
		) pvc ON p.id = pvc.post_id
		SET p.view_cnt = p.view_cnt + pvc.cnt
		""", nativeQuery = true)
	void updateViewCountByBreakupMessages();

}
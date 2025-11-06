package com.afterhugging.afterhugging.story.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.afterhugging.afterhugging.story.domain.BreakupStoryComment;
import com.afterhugging.afterhugging.story.dto.response.BreakupStoryCommentReadResponse;

public interface BreakupStoryCommentRepository extends JpaRepository<BreakupStoryComment, Long> {
	List<BreakupStoryComment> findBreakupStoryCommentsByParentId(Long parentId);

	@Query("""
		SELECT new com.afterhugging.afterhugging.story.dto.response.BreakupStoryCommentReadResponse(null,c.id,m.id,m.name,c.content)
		FROM BreakupStoryComment c
		LEFT JOIN Member m ON c.memberId = m.id
		WHERE c.parentId = :parentId
		""")
	Page<BreakupStoryCommentReadResponse> findBreakupStoryCommentsByParentId(@Param("parentId") Long parentId,
		Pageable pageable);

	@Modifying
	@Query("""
		UPDATE BreakupStoryComment c
		SET c.content = :content
		WHERE c.id = :commentId
		""")
	void updateBreakupStoryComment(@Param("commentId") Long commentId, @Param("content") String content);
}
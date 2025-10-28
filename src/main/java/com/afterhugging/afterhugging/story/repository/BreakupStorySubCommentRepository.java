package com.afterhugging.afterhugging.story.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.afterhugging.afterhugging.story.domain.BreakupStorySubComment;
import com.afterhugging.afterhugging.story.dto.response.BreakupStorySubCommentDetail;
import com.afterhugging.afterhugging.story.dto.response.BreakupStorySubCommentReplyInfoReadResponse;

public interface BreakupStorySubCommentRepository extends JpaRepository<BreakupStorySubComment, Long> {

	@Query("""
		SELECT new com.afterhugging.afterhugging.story.dto.response.BreakupStorySubCommentDetail(
			sc.parentId, sc.id, m.id, m.name, sc.content,sc.createdAt)
		FROM BreakupStorySubComment sc
		LEFT JOIN Member m ON sc.memberId = m.id
		WHERE sc.parentId IN :commentIds
		ORDER BY sc.createdAt ASC 
		""")
	List<BreakupStorySubCommentDetail> findBreakupStorySubCommentsByParentId(@Param("commentIds") List<Long> commentIds);

	@Modifying
	@Query("""
		UPDATE BreakupStorySubComment c SET c.content = :content WHERE c.id=:subCommentId
		""")
	void updateSubComment(@Param("subCommentId") Long subCommentId, @Param("content") String content);

	@Query(value = """
		SELECT new com.afterhugging.afterhugging.story.dto.response.BreakupStorySubCommentReplyInfoReadResponse(sc.memberId,m.name)
		FROM BreakupStorySubComment sc
		LEFT JOIN Member m ON sc.memberId = m.id
		""")
	BreakupStorySubCommentReplyInfoReadResponse findBreakupStorySubCommentReplyBySubCommentId(@Param("subCommentId") Long subCommentId);
}
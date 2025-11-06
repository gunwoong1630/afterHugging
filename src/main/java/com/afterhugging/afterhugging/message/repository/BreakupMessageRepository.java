package com.afterhugging.afterhugging.message.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.afterhugging.afterhugging.message.domain.BreakupMessage;
import com.afterhugging.afterhugging.message.dto.projection.BreakupMessageDetailProjection;
import com.afterhugging.afterhugging.message.dto.projection.BreakupMessagePreviewProjection;
import com.afterhugging.afterhugging.message.dto.projection.BreakupMessageProjection;

public interface BreakupMessageRepository extends JpaRepository<BreakupMessage, Long> {
	@Query("""
		SELECT new com.afterhugging.afterhugging.message.dto.projection.BreakupMessageProjection(b.id,b.title,b.createdAt)
		FROM BreakupMessage b
		ORDER BY b.createdAt DESC
		""")
	Page<BreakupMessageProjection> findBreakupMessages(Pageable pageable);

	@Query("""
		SELECT new com.afterhugging.afterhugging.message.dto.projection.BreakupMessageProjection(b.id,b.title,b.createdAt)
		FROM BreakupMessage b
		WHERE b.s2CellId IN :s2CellIds
		ORDER BY b.createdAt DESC
		""")
	Page<BreakupMessageProjection> findNearBreakupMessages(@Param("s2CellIds") List<Long> s2CellIds,
		Pageable pageable);

	@Query("""
		SELECT new com.afterhugging.afterhugging.message.dto.projection.BreakupMessageDetailProjection(
			b.id,
			b.title,
			b.content,
			b.s2CellId,
			b.createdAt
		) FROM BreakupMessage b
		WHERE b.id=:messageId
		""")
	Optional<BreakupMessageDetailProjection> findBreakupMessageDetailById(@Param("messageId") Long messageId);

	@Modifying
	@Query("""
		UPDATE BreakupMessage b SET b.title = ?2, b.content = ?3 WHERE b.id = ?1
		""")
	void updateBreakupMessage(Long messageId, String title, String content);

	@Query("""
		SELECT new com.afterhugging.afterhugging.message.dto.projection.BreakupMessagePreviewProjection(b.id,b.title,b.viewCnt)
		FROM BreakupMessage b
		ORDER BY b.viewCnt DESC, b.createdAt DESC
		""")
	List<BreakupMessagePreviewProjection> findBreakupMessagePreviews(Pageable pageable);
}
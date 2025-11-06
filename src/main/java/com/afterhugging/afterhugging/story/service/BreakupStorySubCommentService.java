package com.afterhugging.afterhugging.story.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.afterhugging.afterhugging.global.domain.EntityService;
import com.afterhugging.afterhugging.global.dto.EntityCreateRequest;
import com.afterhugging.afterhugging.story.domain.BreakupStorySubComment;
import com.afterhugging.afterhugging.story.dto.request.BreakupStoryCommentUpdateRequest;
import com.afterhugging.afterhugging.story.dto.response.BreakupStorySubCommentReplyInfoReadResponse;
import com.afterhugging.afterhugging.story.repository.BreakupStoryCommentRepository;
import com.afterhugging.afterhugging.story.repository.BreakupStorySubCommentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BreakupStorySubCommentService
	implements EntityService<BreakupStorySubComment, Void, BreakupStoryCommentUpdateRequest> {
	private final BreakupStorySubCommentRepository breakupStorySubCommentRepository;
	private final BreakupStoryCommentRepository breakupStoryCommentRepository;

	@Transactional
	@Override
	public Long createEntity(Long memberId, EntityCreateRequest<BreakupStorySubComment> request) {
		return breakupStorySubCommentRepository.save(request.toEntity(memberId)).getId();
	}

	@Override
	public Void readEntity(Long id) {
		return null;
	}

	@Override
	public List<Void> readEntities() {
		return List.of();
	}

	@Transactional
	@Override
	public void updateEntity(BreakupStoryCommentUpdateRequest request) {
		breakupStorySubCommentRepository.updateSubComment(request.commentId(), request.content());
	}

	@Transactional
	@Override
	public void deleteEntity(Long id) {
		breakupStorySubCommentRepository.deleteById(id);
	}

	public BreakupStorySubCommentReplyInfoReadResponse findSubCommentReplyInfo(Long subCommentId) {
		return breakupStorySubCommentRepository.findBreakupStorySubCommentReplyBySubCommentId(subCommentId);
	}
}

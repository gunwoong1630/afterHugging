package com.afterhugging.afterhugging.story.service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.afterhugging.afterhugging.global.domain.EntityService;
import com.afterhugging.afterhugging.global.dto.EntityCreateRequest;
import com.afterhugging.afterhugging.global.paging.PageResponse;
import com.afterhugging.afterhugging.story.domain.BreakupStoryComment;
import com.afterhugging.afterhugging.story.dto.request.BreakupStoryCommentUpdateRequest;
import com.afterhugging.afterhugging.story.dto.response.BreakupStoryCommentReadResponse;
import com.afterhugging.afterhugging.story.dto.response.BreakupStorySubCommentDetail;
import com.afterhugging.afterhugging.story.repository.BreakupStoryCommentRepository;
import com.afterhugging.afterhugging.story.repository.BreakupStorySubCommentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BreakupStoryCommentService implements
	EntityService<BreakupStoryComment, BreakupStoryCommentReadResponse, BreakupStoryCommentUpdateRequest> {
	private final BreakupStoryCommentRepository breakupStoryCommentRepository;
	private final BreakupStorySubCommentRepository breakupStorySubCommentRepository;

	@Transactional
	@Override
	public Long createEntity(Long memberId, EntityCreateRequest<BreakupStoryComment> request) {
		return breakupStoryCommentRepository.save(request.toEntity(memberId)).getId();
	}

	@Override
	public BreakupStoryCommentReadResponse readEntity(Long id) {
		return null;
	}

	@Override
	public List<BreakupStoryCommentReadResponse> readEntities() {
		return List.of();
	}

	@Transactional
	@Override
	public void updateEntity(BreakupStoryCommentUpdateRequest request) {
		breakupStoryCommentRepository.updateBreakupStoryComment(request.commentId(), request.content());
	}

	@Transactional
	@Override
	public void deleteEntity(Long id) {
		// TODO - 구현 예정
	}

	public PageResponse<BreakupStoryCommentReadResponse> readComments(Long storyId, Pageable pageable) {
		Page<BreakupStoryCommentReadResponse> comments = breakupStoryCommentRepository.findBreakupStoryCommentsByParentId(
			storyId, pageable);
		List<Long> commentIds = comments.getContent().stream().map(BreakupStoryCommentReadResponse::commentId).toList();

		List<BreakupStorySubCommentDetail> subComments = breakupStorySubCommentRepository.findBreakupStorySubCommentsByParentId(
			commentIds);
		Map<Long, List<BreakupStorySubCommentDetail>> subMap = subComments.stream()
			.collect(Collectors.groupingBy(BreakupStorySubCommentDetail::commentId));

		List<BreakupStoryCommentReadResponse> details = comments.getContent()
			.stream()
			.map(c -> new BreakupStoryCommentReadResponse(subMap.getOrDefault(c.commentId(),
				Collections.emptyList()), c.commentId(), c.memberId(), c.name(), c.content()))
			.toList();

		return PageResponse.of(
			details, comments.getNumber(), comments.getSize(), comments.getTotalElements(), comments.getTotalPages()
		);
	}

}

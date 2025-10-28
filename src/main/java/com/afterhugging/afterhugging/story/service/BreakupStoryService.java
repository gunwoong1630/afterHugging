package com.afterhugging.afterhugging.story.service;

import java.util.Collections;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.afterhugging.afterhugging.global.domain.EntityService;
import com.afterhugging.afterhugging.global.dto.EntityCreateRequest;
import com.afterhugging.afterhugging.global.exception.message.StoryExceptionMessage;
import com.afterhugging.afterhugging.global.exception.type.StoryException;
import com.afterhugging.afterhugging.global.paging.PageResponse;
import com.afterhugging.afterhugging.global.querydsl.enums.PostSearchRangeType;
import com.afterhugging.afterhugging.global.querydsl.enums.PostSortType;
import com.afterhugging.afterhugging.global.querydsl.repository.BreakupStoryQueryDSLRepository;
import com.afterhugging.afterhugging.story.domain.BreakupStory;
import com.afterhugging.afterhugging.story.dto.projection.BreakupStoryPreviewProjection;
import com.afterhugging.afterhugging.story.dto.projection.BreakupStoryProjection;
import com.afterhugging.afterhugging.story.dto.request.BreakupStoryUpdateRequest;
import com.afterhugging.afterhugging.story.dto.response.BreakupStoryDetailReadResponse;
import com.afterhugging.afterhugging.story.dto.response.BreakupStoryPreviewReadResponse;
import com.afterhugging.afterhugging.story.dto.response.BreakupStoryReadResponse;
import com.afterhugging.afterhugging.story.repository.BreakupStoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BreakupStoryService
	implements EntityService<BreakupStory, BreakupStoryDetailReadResponse, BreakupStoryUpdateRequest> {
	private static final int PREVIEW_STORY_CNT = 5;
	private final BreakupStoryRepository breakupStoryRepository;
	private final BreakupStoryQueryDSLRepository breakupStoryQueryDSLRepository;

	@Transactional
	@Override
	public Long createEntity(Long memberId, EntityCreateRequest<BreakupStory> request) {
		return breakupStoryRepository.save(request.toEntity(memberId)).getId();
	}

	@Override
	public BreakupStoryDetailReadResponse readEntity(Long id) {
		return breakupStoryRepository.findStoryById(id)
			.map(BreakupStoryDetailReadResponse::from)
			.orElseThrow(() -> new StoryException(StoryExceptionMessage.NO_STORY));
	}

	@Override
	public List<BreakupStoryDetailReadResponse> readEntities() {
		return List.of();
	}

	@Transactional
	@Override
	public void updateEntity(BreakupStoryUpdateRequest request) {
		breakupStoryRepository.updateBreakupStory(request.storyId(), request.title(), request.content());
	}

	@Override
	public void deleteEntity(Long id) {
		//TODO - 구현 필요
	}

	public BreakupStoryPreviewReadResponse readBreakupStoryPreviews() {
		return new BreakupStoryPreviewReadResponse(breakupStoryRepository.findTopByCreatedAtDesc(
			PageRequest.of(0, PREVIEW_STORY_CNT)));
	}

	public PageResponse<BreakupStoryReadResponse> readBreakupStories(Pageable pageable) {
		return PageResponse.of(
			breakupStoryRepository.findBreakupStoriesBy(pageable).map(BreakupStoryReadResponse::from));
	}

	public PageResponse<BreakupStoryReadResponse> readBreakupStories(Long memberId, Pageable pageable) {
		return PageResponse.of(breakupStoryRepository.findBreakupStoriesByMemberId(memberId, pageable)
			.map(BreakupStoryReadResponse::from));
	}

	public PageResponse<BreakupStoryProjection> searchBreakupStories(
		String keyword, PostSearchRangeType postSearchRangeType, PostSortType postSortType, Pageable pageable) {
		return PageResponse.of(
			breakupStoryQueryDSLRepository.search(keyword, postSearchRangeType, postSortType, pageable));
	}

}

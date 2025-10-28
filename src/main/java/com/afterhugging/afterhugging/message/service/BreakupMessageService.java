package com.afterhugging.afterhugging.message.service;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.afterhugging.afterhugging.global.domain.EntityService;
import com.afterhugging.afterhugging.global.dto.EntityCreateRequest;
import com.afterhugging.afterhugging.global.exception.message.MessageExceptionMessage;
import com.afterhugging.afterhugging.global.exception.type.MessageException;
import com.afterhugging.afterhugging.global.paging.PageResponse;
import com.afterhugging.afterhugging.global.s2.utils.S2Utils;
import com.afterhugging.afterhugging.message.domain.BreakupMessage;
import com.afterhugging.afterhugging.message.dto.request.BreakupMessageUpdateRequest;
import com.afterhugging.afterhugging.message.dto.response.BreakupMessageDetailReadResponse;
import com.afterhugging.afterhugging.message.dto.response.BreakupMessagePreviewReadResponse;
import com.afterhugging.afterhugging.message.dto.response.BreakupMessageReadResponse;
import com.afterhugging.afterhugging.message.repository.BreakupMessageRepository;
import com.afterhugging.afterhugging.story.dto.response.BreakupStoryPreviewReadResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BreakupMessageService
	implements EntityService<BreakupMessage, BreakupMessageDetailReadResponse, BreakupMessageUpdateRequest> {
	public static final int S2_LEVEL = 15;
	private static final int PREVIEW_CNT = 5;
	private final BreakupMessageRepository breakupMessageRepository;

	@Override
	public Long createEntity(Long memberId, EntityCreateRequest<BreakupMessage> request) {
		return breakupMessageRepository.save(request.toEntity(memberId)).getId();
	}

	@Override
	public BreakupMessageDetailReadResponse readEntity(Long id) {
		return breakupMessageRepository.findBreakupMessageDetailById(id)
			.map(BreakupMessageDetailReadResponse::from)
			.orElseThrow(() -> new MessageException(MessageExceptionMessage.NO_MESSAGE));

	}

	@Override
	public List<BreakupMessageDetailReadResponse> readEntities() {
		// TODO - 구현 예정
		return List.of();
	}

	@Override
	public void updateEntity(BreakupMessageUpdateRequest request) {
		breakupMessageRepository.updateBreakupMessage(request.messageId(), request.title(), request.content());
	}

	@Override
	public void deleteEntity(Long id) {
		// TODO - 구현 예정
	}

	public PageResponse<BreakupMessageReadResponse> readPageBreakupMessages(Pageable pageable) {
		return PageResponse.of(
			breakupMessageRepository.findBreakupMessages(pageable).map(BreakupMessageReadResponse::from));
	}

	public PageResponse<BreakupMessageReadResponse> readPageBreakupMessages(Double latitude, Double longitude,
		Pageable pageable) {
		return PageResponse.of(
			breakupMessageRepository.findNearBreakupMessages(S2Utils.getNearbyCellIds(latitude, longitude, S2_LEVEL),
				pageable).map(BreakupMessageReadResponse::from));
	}

	public BreakupMessagePreviewReadResponse readBreakupMessagePreviews() {
		return new BreakupMessagePreviewReadResponse(
			breakupMessageRepository.findBreakupMessagePreviews(PageRequest.of(0, PREVIEW_CNT)));
	}
}

package com.afterhugging.afterhugging.global.paging;

import java.util.List;

import org.springframework.data.domain.Page;

import lombok.Getter;

@Getter
public class PageResponse<T> {
	private final List<T> details;
	private final int page;
	private final int size;
	private final long totalElements;
	private final int totalPages;

	private PageResponse(List<T> details, int page, int size, long totalElements, int totalPages) {
		this.details = details;
		this.page = page;
		this.size = size;
		this.totalElements = totalElements;
		this.totalPages = totalPages;
	}

	public static <T> PageResponse of(List<T> details, int page, int size, long totalElements, int totalPages) {
		return new PageResponse<>(details, page, size, totalElements, totalPages);
	}

	public static <T> PageResponse of(Page<T> datails) {
		return new PageResponse<>(datails.getContent(), datails.getNumber(), datails.getSize(),
			datails.getTotalElements(), datails.getTotalPages());
	}

	public boolean hasPrevious() {
		return page > 0;
	}

	// 추가: 다음 페이지가 있는지
	public boolean hasNext() {
		return page < totalPages - 1;
	}


}

package com.afterhugging.afterhugging.global.domain;

import java.util.List;

import com.afterhugging.afterhugging.global.dto.EntityCreateRequest;

public interface EntityService<C, R, U> {

	Long createEntity(Long memberId, EntityCreateRequest<C> request);

	R readEntity(Long id);

	List<R> readEntities();

	void updateEntity(U request);

	void deleteEntity(Long id);
}

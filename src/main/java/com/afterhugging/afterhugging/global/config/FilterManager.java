package com.afterhugging.afterhugging.global.config;

import java.util.function.Supplier;

import org.hibernate.Session;
import org.springframework.context.annotation.Configuration;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class FilterManager {
	private final EntityManager entityManager;

	public <T> T executeWithSoftDeleteFilter(Supplier<T> action) {
		Session session = enableFilter("deletedFilter", "isDeleted", false);
		try {
			return action.get();
		} finally {
			disableFilter(session, "deletedFilter");
		}

	}

	private Session enableFilter(String filterName, String paramName, Object value) {
		Session session = this.entityManager.unwrap(Session.class);
		session.enableFilter(filterName)
			.setParameter(paramName, value);
		return session;
	}

	private void disableFilter(Session session, String filterName) {
		session.disableFilter(filterName);
	}
}

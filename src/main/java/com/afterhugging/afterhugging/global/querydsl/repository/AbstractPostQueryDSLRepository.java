package com.afterhugging.afterhugging.global.querydsl.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import com.afterhugging.afterhugging.member.domain.QMember;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.core.types.dsl.NumberPath;
import com.querydsl.jpa.impl.JPAQueryFactory;

/**
 *
 * @param <T> response type
 * @param <Q> Q클래스
 * @param <R> 검색 범위
 * @param <S> 정렬 타입
 */
public abstract class AbstractPostQueryDSLRepository<T, Q extends EntityPathBase<?>, R, S> {
	protected final JPAQueryFactory queryFactory;

	protected AbstractPostQueryDSLRepository(JPAQueryFactory queryFactory) {
		this.queryFactory = queryFactory;
	}

	/**
	 * 검색 + 정렬 + 페이징
	 */
	public Page<T> search(String keyword, R searchRange,
		S sortType, Pageable pageable) {

		Q root = getRoot();
		QMember member = QMember.member;

		// 검색 조건
		BooleanExpression whereCondition = where(keyword, searchRange, root);

		// 정렬 조건
		OrderSpecifier<?> orderSpecifier = getOrderSpecifier(sortType, root);

		// Projection 기반 데이터 조회
		List<T> contents = queryFactory.select(getProjection(root))
			.from(root)
			.leftJoin(member).on(getRootMemberId().eq(member.id))
			.where(whereCondition)
			.orderBy(orderSpecifier)
			.offset(pageable.getOffset())
			.limit(pageable.getPageSize())
			.fetch();

		// 전체 카운트
		Long totalCnt = queryFactory.select(root.count()).from(root).where(whereCondition).fetchOne();
		if (totalCnt == null)
			totalCnt = 0L;

		return new PageImpl<>(contents, pageable, totalCnt);
	}

	/**
	 * 각 엔티티별 Root Q클래스 제공
	 */
	protected abstract Q getRoot();

	protected abstract NumberPath<Long> getRootMemberId();

	/**
	 * 각 엔티티별 Projection 지정
	 */
	protected abstract com.querydsl.core.types.Expression<T> getProjection(Q root);

	/**
	 * 검색 조건 (title / content / title+content)
	 */
	protected abstract BooleanExpression where(String keyword, R searchRange, Q root);

	/**
	 * 정렬 조건
	 */
	protected abstract OrderSpecifier<?> getOrderSpecifier(S sortType, Q root);
}

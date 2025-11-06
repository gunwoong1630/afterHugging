package com.afterhugging.afterhugging.global.querydsl.repository;

import org.springframework.stereotype.Repository;

import com.afterhugging.afterhugging.global.querydsl.enums.PostSearchRangeType;
import com.afterhugging.afterhugging.global.querydsl.enums.PostSortType;
import com.afterhugging.afterhugging.member.domain.QMember;
import com.afterhugging.afterhugging.story.domain.QBreakupStory;
import com.afterhugging.afterhugging.story.dto.projection.BreakupStoryProjection;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.NumberPath;
import com.querydsl.jpa.impl.JPAQueryFactory;

@Repository
public class BreakupStoryQueryDSLRepository
	extends
	AbstractPostQueryDSLRepository<BreakupStoryProjection, QBreakupStory, PostSearchRangeType, PostSortType> {

	public BreakupStoryQueryDSLRepository(JPAQueryFactory queryFactory) {
		super(queryFactory);
	}

	@Override
	protected QBreakupStory getRoot() {
		return QBreakupStory.breakupStory;
	}

	@Override
	protected NumberPath<Long> getRootMemberId() {
		return QBreakupStory.breakupStory.memberId;
	}

	@Override
	protected Expression<BreakupStoryProjection> getProjection(QBreakupStory root) {
		QMember member = QMember.member;

		return Projections.constructor(
			BreakupStoryProjection.class,
			root.id,
			root.memberId,
			member.nickname,
			root.title,
			root.recommendCnt,
			root.viewCnt,
			root.createdAt
		);

	}

	@Override
	protected BooleanExpression where(String keyword, PostSearchRangeType searchRange, QBreakupStory root) {
		if (keyword == null || keyword.isBlank()) {
			return null;
		}

		return switch (searchRange) {
			case ONLY_TITLE -> getRoot().title.containsIgnoreCase(keyword);
			case ONLY_CONTENT -> getRoot().content.containsIgnoreCase(keyword);
			case TITLE_AND_CONTENT, NONE -> getRoot().title.containsIgnoreCase(keyword)
				.or(getRoot().content.containsIgnoreCase(keyword));
		};
	}

	@Override
	protected OrderSpecifier<?> getOrderSpecifier(PostSortType sortType, QBreakupStory root) {
		return switch (sortType) {
			// case CREATED_AT_ASC -> getRoot().createdAt.asc();
			case CREATED_AT_DESC, NONE -> getRoot().createdAt.desc();
			// case RECOMMEND_CNT_ASC -> getRoot().recommendCnt.asc();
			case RECOMMEND_CNT_DESC -> getRoot().recommendCnt.desc();
		};
	}

}

package com.afterhugging.afterhugging.global.repository;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.afterhugging.afterhugging.global.config.JpaAuditingConfig;
import com.afterhugging.afterhugging.global.config.QueryDSLConfig;
import com.afterhugging.afterhugging.global.mothers.BreakupStoryMother;
import com.afterhugging.afterhugging.global.mothers.MemberMother;
import com.afterhugging.afterhugging.global.querydsl.enums.PostSearchRangeType;
import com.afterhugging.afterhugging.global.querydsl.enums.PostSortType;
import com.afterhugging.afterhugging.global.querydsl.repository.BreakupStoryQueryDSLRepository;
import com.afterhugging.afterhugging.member.domain.Member;
import com.afterhugging.afterhugging.member.repository.MemberRepository;
import com.afterhugging.afterhugging.story.dto.projection.BreakupStoryProjection;
import com.afterhugging.afterhugging.story.repository.BreakupStoryRepository;

@DataJpaTest
@Import({JpaAuditingConfig.class, QueryDSLConfig.class, BreakupStoryQueryDSLRepository.class})
class PostRepositoryTest {
	@Autowired
	private BreakupStoryQueryDSLRepository breakupStoryQueryDSLRepository;
	@Autowired
	private BreakupStoryRepository breakupStoryRepository;
	@Autowired
	private MemberRepository memberRepository;

	private Long adminId;
	@BeforeEach
	void setup() {
		Member admin = memberRepository.save(MemberMother.admin());
		this.adminId = admin.getId();

		initBreakupStoires("titleA", "contentA", admin.getId(), 20);
		initBreakupStoires("titleB", "contentB", admin.getId(), 20);
		initBreakupStoires("titleC", "contentC", admin.getId(), 20);
	}

	private void initBreakupStoires(String prefixTitle, String prefixContent, Long memberId, int cnt) {
		for (int i = 0; i < cnt; i++) {
			breakupStoryRepository.save(
				BreakupStoryMother.mock(memberId, prefixTitle + i, prefixContent + i, i));
		}
	}

	@Test
	void should_searchPost_when_givenValidInput() {
		// given
		Pageable pageable = PageRequest.of(0, 30);

		// when
		Page<BreakupStoryProjection> searchTitleA = breakupStoryQueryDSLRepository.search("titleA",
			PostSearchRangeType.ONLY_TITLE, PostSortType.NONE, pageable);

		// then
		assertThat(searchTitleA.getTotalElements()).isEqualTo(20);
		assertThat(searchTitleA.getContent()).hasSize(20);
		assertThat(searchTitleA.getContent().get(0).memberId()).isEqualTo(adminId);

	}
}
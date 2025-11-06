package com.afterhugging.afterhugging.global.service;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import com.afterhugging.afterhugging.global.config.JpaAuditingConfig;
import com.afterhugging.afterhugging.global.domain.PostViewCount;
import com.afterhugging.afterhugging.global.enums.PostType;
import com.afterhugging.afterhugging.global.mothers.BreakupStoryMother;
import com.afterhugging.afterhugging.global.mothers.MemberMother;
import com.afterhugging.afterhugging.global.repository.PostViewCountRepository;
import com.afterhugging.afterhugging.global.utils.CookieUtils;
import com.afterhugging.afterhugging.member.domain.Member;
import com.afterhugging.afterhugging.member.oauth2.dto.details.CustomOAuth2User;
import com.afterhugging.afterhugging.member.repository.MemberRepository;
import com.afterhugging.afterhugging.story.domain.BreakupStory;
import com.afterhugging.afterhugging.story.repository.BreakupStoryRepository;

import jakarta.persistence.EntityManager;
import jakarta.servlet.http.Cookie;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import({JpaAuditingConfig.class, PostViewCountService.class, PostViewCountScheduler.class})
class PostViewCountServiceIntegrationTest {
	@Autowired
	private PostViewCountService postViewCountService;
	@Autowired
	private PostViewCountRepository postViewCountRepository;
	@Autowired
	private MemberRepository memberRepository;
	@Autowired
	private PostViewCountScheduler postViewCountScheduler;
	@Autowired
	private BreakupStoryRepository breakupStoryRepository;

	private MockHttpServletRequest request;
	private MockHttpServletResponse response;

	private BreakupStory savedStory;

	@BeforeEach
	void setUp() {
		request = new MockHttpServletRequest();
		response = new MockHttpServletResponse();
		savedStory = breakupStoryRepository.save(BreakupStoryMother.mock());
	}

	@Test
	void should_countView_when_anonymousViewBreakupStory() {
		PostType postType = PostType.STORY;

		// 첫 조회
		postViewCountService.viewPost(null, request, response, postType, savedStory.getId());

		// DB에 PostViewCount 생성 확인
		List<PostViewCount> counts = postViewCountRepository.findPostViewCountsByPostId(savedStory.getId());
		assertThat(counts).hasSize(1);

		// 쿠키로 조회 기록 유지
		Cookie cookie = response.getCookie(CookieUtils.POST_VIEW_COOKIE_NAME);
		assertThat(cookie).isNotNull();
		assertThat(cookie.getValue()).contains(savedStory.getId().toString());

		// 두번째 조회 (중복)
		MockHttpServletRequest secondRequest = new MockHttpServletRequest();
		secondRequest.setCookies(cookie); // 기존 쿠키 포함
		MockHttpServletResponse secondResponse = new MockHttpServletResponse();

		postViewCountService.viewPost(null, secondRequest, secondResponse, postType, savedStory.getId());

		// DB에 중복 저장 안 됨
		counts = postViewCountRepository.findPostViewCountsByPostId(savedStory.getId());
		assertThat(counts).hasSize(1);

		// 스케줄러 적용 전
		BreakupStory findStory = breakupStoryRepository.findById(savedStory.getId()).get();
		assertThat(findStory.getViewCnt()).isZero();

		postViewCountScheduler.updatePostViewCounts();
		assertThat(breakupStoryRepository.findById(savedStory.getId()).get().getViewCnt()).isOne();
	}

	@Test
	void should_countView_when_userViewBreakupStory() {
		CustomOAuth2User member = new CustomOAuth2User(
			memberRepository.save(MemberMother.mock()), null
		);
		PostType postType = PostType.STORY;

		// 첫 조회
		postViewCountService.viewPost(member, request, response, postType, savedStory.getId());

		// DB에 PostViewCount 생성 확인
		List<PostViewCount> counts = postViewCountRepository.findPostViewCountsByPostId(savedStory.getId());
		assertThat(counts).hasSize(1);

		postViewCountService.viewPost(member, request, response, postType, savedStory.getId());

		// DB에 중복 저장 안 됨
		counts = postViewCountRepository.findPostViewCountsByPostId(savedStory.getId());
		assertThat(counts).hasSize(1);

		// 스케줄러 적용 전
		BreakupStory findStory = breakupStoryRepository.findById(savedStory.getId()).get();
		assertThat(findStory.getViewCnt()).isZero();

		postViewCountScheduler.updatePostViewCounts();
		assertThat(breakupStoryRepository.findById(savedStory.getId()).get().getViewCnt()).isOne();
	}


}
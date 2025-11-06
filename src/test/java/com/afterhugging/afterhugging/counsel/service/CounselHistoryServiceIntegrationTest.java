package com.afterhugging.afterhugging.counsel.service;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import com.afterhugging.afterhugging.counsel.domain.UserCounselHistory;
import com.afterhugging.afterhugging.counsel.dto.enums.GeminiRole;
import com.afterhugging.afterhugging.counsel.dto.response.CounselReadResponse;
import com.afterhugging.afterhugging.counsel.repository.UserCounselHistoryRepository;
import com.afterhugging.afterhugging.global.mothers.MemberMother;
import com.afterhugging.afterhugging.global.utils.JsonUtils;
import com.afterhugging.afterhugging.member.domain.Member;
import com.afterhugging.afterhugging.member.repository.MemberRepository;
import com.google.genai.types.Content;

import lombok.extern.slf4j.Slf4j;

@SpringBootTest
@Disabled
@Slf4j
class CounselHistoryServiceIntegrationTest {
	@Autowired
	private CounselHistoryService counselHistoryService;
	@Autowired
	private MemberRepository memberRepository;
	@Autowired
	private UserCounselHistoryRepository userCounselHistoryRepository;
	@Autowired
	private JsonUtils jsonUtils;

	@Test
	@Rollback(value = true)
	@Transactional
	void should_counsel_when_givenValidQuestion() {
		// given
		Member member = memberRepository.save(MemberMother.mock());
		String question = "헤어졌어";

		// when & then
		String response = counselHistoryService.counsel(member.getId(), question);

		assertThat(response).isNotNull();
		Optional<UserCounselHistory> counselHistory = userCounselHistoryRepository.findCounselHistoryByMemberId(
			member.getId());
		assertThat(counselHistory).isNotNull();
		List<Content> contents = counselHistory.map(UserCounselHistory::getConversationJson)
			.map(jsonUtils::fromJson)
			.get();
		assertThat(contents.get(contents.size() - 2).text()).isEqualTo(question);
		assertThat(contents.get(contents.size() - 1).text()).isEqualTo(response);

		List<CounselReadResponse> result = counselHistoryService.readCounselHistory(member.getId());
		assertThat(result.get(contents.size() - 2).role()).isEqualTo(GeminiRole.USER);
		assertThat(result.get(contents.size() - 1).role()).isEqualTo(GeminiRole.ASSISTANT);
	}

	@Test
	@Rollback(value = true)
	@Transactional
	void should_counselWithUserHistory_when_givenValidQuestion() {
		// given
		Member member = memberRepository.save(MemberMother.mock());
		String legacyQuestion = "2025년 10월 31일에 헤어졌어";
		String question = "내가 헤어졌던 날은 몇월 몇일?";

		// when & then
		counselHistoryService.counsel(member.getId(), legacyQuestion);
		String response = counselHistoryService.counsel(member.getId(), question);

		assertThat(response).isNotNull().containsIgnoringCase("10월 31일");
	}
}
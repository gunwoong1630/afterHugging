package com.afterhugging.afterhugging.global.config;

import java.time.LocalDateTime;

import groovy.util.logging.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.afterhugging.afterhugging.global.mothers.BreakupStoryCommentMother;
import com.afterhugging.afterhugging.global.mothers.BreakupStoryMessageMother;
import com.afterhugging.afterhugging.global.mothers.BreakupStoryMother;
import com.afterhugging.afterhugging.global.mothers.BreakupStorySubCommentMother;
import com.afterhugging.afterhugging.global.mothers.MemberMother;
import com.afterhugging.afterhugging.member.domain.Member;
import com.afterhugging.afterhugging.member.repository.MemberRepository;
import com.afterhugging.afterhugging.message.repository.BreakupMessageRepository;
import com.afterhugging.afterhugging.story.domain.BreakupStory;
import com.afterhugging.afterhugging.story.domain.BreakupStoryComment;
import com.afterhugging.afterhugging.story.repository.BreakupStoryCommentRepository;
import com.afterhugging.afterhugging.story.repository.BreakupStoryRepository;
import com.afterhugging.afterhugging.story.repository.BreakupStorySubCommentRepository;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;

@lombok.extern.slf4j.Slf4j
@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {
	private final BreakupStoryRepository breakupStoryRepository;
	private final MemberRepository memberRepository;
	private final BreakupStoryCommentRepository breakupStoryCommentRepository;
	private final BreakupStorySubCommentRepository breakupStorySubCommentRepository;
	private final BreakupMessageRepository breakupMessageRepository;

	private final EntityManager entityManager;
	@Transactional
	@Override
	public void run(String... args) throws Exception {
		if (memberRepository.findAll().isEmpty()) {
			Member admin = memberRepository.save(MemberMother.admin());
			entityManager.flush();

			for (Long i = 2L; i < 12; i++) {
				Member member = memberRepository.save(MemberMother.testUser(i));

				// 1. 이번 년도 최근 날짜
				BreakupStory recentStory = breakupStoryRepository.save(
					BreakupStoryMother.mock(member.getId())
				);
				breakupStoryRepository.updateCreatedAt(recentStory.getId(), LocalDateTime.now().minusDays(i));

				// 2. 이번 년도가 아닌 과거 날짜 (예: 2020년)
				BreakupStory pastYearStory = breakupStoryRepository.save(
					BreakupStoryMother.mock(member.getId())
				);
				breakupStoryRepository.updateCreatedAt(pastYearStory.getId(), LocalDateTime.of(2020, 5, (int)(i % 28 + 1), 10, 0));

				// 3. 이번 년도지만 다른 달 날짜
				BreakupStory pastMonthStory = breakupStoryRepository.save(
					BreakupStoryMother.mock(member.getId())
				);
				breakupStoryRepository.updateCreatedAt(pastMonthStory.getId(), LocalDateTime.now().minusMonths(i));

				// 댓글과 대댓글 생성
				for (BreakupStory story : new BreakupStory[]{recentStory, pastYearStory, pastMonthStory}) {
					for (int j = 0; j < 5; j++) {
						BreakupStoryComment comment = breakupStoryCommentRepository.save(
							BreakupStoryCommentMother.mock(story.getId(), admin.getId()));
						for (int k = 0; k < 3; k++) {
							breakupStorySubCommentRepository.save(
								BreakupStorySubCommentMother.mock(comment.getId(), admin.getId())
							);
						}
					}
				}
			}
		}

		if (breakupMessageRepository.findAll().isEmpty()) {
			for (Long i = 1L; i < 12; i++) {
				breakupMessageRepository.save(BreakupStoryMessageMother.mock(i));
			}
		}

        log.debug("[gwj] : data init success");
	}

}

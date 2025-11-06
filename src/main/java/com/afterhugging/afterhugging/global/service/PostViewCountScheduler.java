package com.afterhugging.afterhugging.global.service;

import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.afterhugging.afterhugging.global.domain.PostViewCount;
import com.afterhugging.afterhugging.global.repository.PostViewCountRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PostViewCountScheduler {
	private final PostViewCountRepository postViewCountRepository;

	/**
	 * 5분마다 실행
	 */
	@Scheduled(fixedDelay = 5 * 60 * 1000) // 5분마다 실행
	public void updatePostViewCounts() {
		postViewCountRepository.updateViewCountByBreakupStories();
		postViewCountRepository.updateViewCountByBreakupMessages();

		// 처리 완료 후 PostViewCount 테이블 비우기
		// TODO - soft delete
		postViewCountRepository.deleteAll();
	}
}

package com.afterhugging.afterhugging.global.service;

import java.util.Queue;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.afterhugging.afterhugging.global.domain.PostViewCount;
import com.afterhugging.afterhugging.global.enums.PostType;
import com.afterhugging.afterhugging.global.repository.PostViewCountRepository;
import com.afterhugging.afterhugging.global.utils.CookieUtils;
import com.afterhugging.afterhugging.member.oauth2.dto.details.CustomOAuth2User;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PostViewCountService {

	private final PostViewCountRepository postViewCountRepository;

	public void viewPost(CustomOAuth2User user, HttpServletRequest request, HttpServletResponse response,
		PostType postType, Long postId) {
		if (user == null) {
			viewPostByAnonymous(request, response, postType, postId);
			return;
		}
		viewPostByMember(user.getMemberId(), postType, postId);
	}

	private void viewPostByAnonymous(HttpServletRequest request, HttpServletResponse response, PostType postType,
		Long postId) {
		Queue<String> viewedPostIds = CookieUtils.getRecentPostsFromCookie(request);

		if (!viewedPostIds.contains(postId.toString())) {
			postViewCountRepository.save(new PostViewCount(postId, postType));
			CookieUtils.addPostView(viewedPostIds, postId);
			CookieUtils.setRecentPostsFromCookie(response, viewedPostIds);
		}
	}

	private void viewPostByMember(Long memberId, PostType postType, Long postId) {
		if (!postViewCountRepository.existsByPostIdAndMemberId(postId, memberId)) {
			postViewCountRepository.save(new PostViewCount(postId, memberId, postType));
		}
	}

}

package com.afterhugging.afterhugging.global.utils;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CookieUtils {
	public static final String POST_VIEW_COOKIE_NAME = "pvc";
	private static final String POST_VIEW_COOKIE_DELIMITER = "/";
	private static final int MAX_RECENT_POST_CNT = 50;

	public Queue<String> getRecentPostsFromCookie(HttpServletRequest request) {
		Cookie cookie = getPostViewCookie(request);
		if (cookie == null) {
			return new ArrayDeque<>();
		}
		String value = cookie.getValue();
		return new ArrayDeque<>(Arrays.asList(value.split(POST_VIEW_COOKIE_DELIMITER)));
	}

	public Cookie getPostViewCookie(HttpServletRequest request) {
		return getCookie(request, POST_VIEW_COOKIE_NAME);
	}

	private Cookie getCookie(HttpServletRequest request, String cookieName) {
		Cookie[] cookies = request.getCookies();
		if (cookies != null) {
			for (Cookie cookie : cookies) {
				if (cookieName.equals(cookie.getName())) {
					return cookie;
				}
			}
		}
		return null;
	}

	public void addPostView(Queue<String> viewedPostIds, Long postId) {
		if (viewedPostIds.size() > MAX_RECENT_POST_CNT) {
			viewedPostIds.poll();
		}
		viewedPostIds.add(postId.toString());

	}

	public void setRecentPostsFromCookie(HttpServletResponse response, Queue<String> recentStories) {
		String value = String.join(POST_VIEW_COOKIE_DELIMITER, recentStories);
		Cookie cookie = new Cookie(POST_VIEW_COOKIE_NAME, value);
		cookie.setPath("/"); // 사이트 전체에서 사용 가능
		cookie.setMaxAge(60 * 60 * 24 * 30); // 30일 유지
		response.addCookie(cookie);
	}

}

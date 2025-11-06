package com.afterhugging.afterhugging.member.oauth2.filter;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.afterhugging.afterhugging.member.domain.Member;
import com.afterhugging.afterhugging.member.oauth2.dto.details.CustomOAuth2User;
import com.afterhugging.afterhugging.member.repository.MemberRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CustomOAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

	private final MemberRepository memberRepository;

	@Override
	@Transactional
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
		Authentication authentication) throws IOException {

		CustomOAuth2User oAuth2User = (CustomOAuth2User) authentication.getPrincipal();
		Member member = memberRepository.findById(oAuth2User.getMemberId()).orElseThrow();

		if (member.isFirstLogin()) {
			// ✅ 이름 변경 페이지로 이동
			member.updateFirstLoginFalse();
			getRedirectStrategy().sendRedirect(request, response, "/profile/setup");
		} else {
			// ✅ 일반 사용자라면 메인 페이지로 이동
			getRedirectStrategy().sendRedirect(request, response, "/");
		}
	}
}

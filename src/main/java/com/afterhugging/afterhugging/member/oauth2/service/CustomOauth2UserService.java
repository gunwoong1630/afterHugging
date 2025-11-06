package com.afterhugging.afterhugging.member.oauth2.service;

import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.afterhugging.afterhugging.member.domain.Member;
import com.afterhugging.afterhugging.member.oauth2.dto.details.CustomOAuth2ProviderDetails;
import com.afterhugging.afterhugging.member.oauth2.dto.details.CustomOAuth2User;
import com.afterhugging.afterhugging.member.service.MemberService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomOauth2UserService extends DefaultOAuth2UserService {
	private final MemberService memberService;

	@Override
	public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
		OAuth2User oAuth2User = super.loadUser(userRequest);
		CustomOAuth2ProviderDetails oAuth2Details = CustomOAuth2ProviderDetails.fromProvider(userRequest,
			oAuth2User);
		Member member = memberService.findOrCreateMember(oAuth2Details.getUsername(),
			oAuth2Details.getEmail(), oAuth2Details.getType(), oAuth2Details.getId());

		return new CustomOAuth2User(member, oAuth2Details);
	}

}

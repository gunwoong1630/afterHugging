package com.afterhugging.afterhugging.member.service;

import java.util.Random;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.afterhugging.afterhugging.global.enums.OAuthProviderType;
import com.afterhugging.afterhugging.global.enums.UserRole;
import com.afterhugging.afterhugging.global.exception.message.MemberExceptionMessage;
import com.afterhugging.afterhugging.global.exception.type.MemberException;
import com.afterhugging.afterhugging.member.domain.Member;
import com.afterhugging.afterhugging.member.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {
	private final MemberRepository memberRepository;
	private final Random random;

	@Transactional
	public Member findOrCreateMember(String name, String email,OAuthProviderType oAuthProviderType,
		String providerId) {
		return memberRepository.findMemberByOAuthTypeAndProviderId(oAuthProviderType, providerId)
			.orElseGet(() -> memberRepository.save(Member.builder()
				.name(name)
				.nickname("유저-" + random.nextInt(100000))
				.email(email)
				.role(UserRole.USER)
				.oAuthProviderType(oAuthProviderType)
				.providerId(providerId)
				.build()));
	}

	public String findNickname(Long memberId) {
		return memberRepository.findById(memberId)
			.map(Member::getNickname)
			.orElseThrow(() -> new MemberException(MemberExceptionMessage.INVALID_NICKNAME));
	}

	@Transactional
	public void updateNickname(Long memberId, String nickname) {
		Member member = memberRepository.findById(memberId)
			.orElseThrow(() -> new MemberException(MemberExceptionMessage.INVALID_NICKNAME));
		member.updateNickname(nickname);
	}

}

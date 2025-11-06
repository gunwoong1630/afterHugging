package com.afterhugging.afterhugging.member.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.afterhugging.afterhugging.global.enums.OAuthProviderType;
import com.afterhugging.afterhugging.member.domain.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {

	@Query("""
		SELECT m FROM Member m WHERE m.oAuthProviderType = :oAuthProviderType AND m.providerId = :providerId
		""")
	Optional<Member> findMemberByOAuthTypeAndProviderId(@Param("oAuthProviderType") OAuthProviderType oAuthProviderType,
		@Param("providerId") String providerId);


}
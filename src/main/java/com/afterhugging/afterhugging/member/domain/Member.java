package com.afterhugging.afterhugging.member.domain;

import java.util.Random;

import com.afterhugging.afterhugging.global.domain.BaseEntity;
import com.afterhugging.afterhugging.global.enums.OAuthProviderType;
import com.afterhugging.afterhugging.global.enums.UserRole;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "members")
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
@Getter
public class Member extends BaseEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;
	private String nickname;
	private boolean firstLogin;
	private String email;
	private UserRole role;
	@Enumerated(EnumType.STRING)
	private OAuthProviderType oAuthProviderType;
	private String providerId;

	@Builder
	public Member(String name, String nickname, String email, UserRole role, OAuthProviderType oAuthProviderType,
		String providerId) {
		this.name = name;
		this.nickname = nickname;
		this.firstLogin = true;
		this.email = email;
		this.role = role;
		this.oAuthProviderType = oAuthProviderType;
		this.providerId = providerId;
	}

	public void updateNickname(String nickname) {
		this.nickname = nickname;
	}

	public void updateFirstLoginFalse() {
		this.firstLogin = false;
	}
}

// TODO - oauthprovidertype and providerId index

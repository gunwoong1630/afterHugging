package com.afterhugging.afterhugging.global.mothers;

import com.afterhugging.afterhugging.global.enums.UserRole;
import com.afterhugging.afterhugging.member.domain.Member;

import lombok.experimental.UtilityClass;

@UtilityClass
public class MemberMother extends EntityMother {
	public static Member admin() {
		return Member.builder()
			.name("admin")
			.email("admin@gamil.com")
			.build();
	}

	public static Member testUser(Long id) {
		return Member.builder()
			.name("testUser " + id)
			.nickname("user-" + getRandomInt())
			.email("testUserEmail " + id + "@gamil.com")
			.role(UserRole.USER)
			.build();
	}

	public static Member mock() {
		return Member.builder()
			.name("name " + getRandomInt(100))
			.email("email " + getRandomInt(100))
			.role(UserRole.USER)
			.build();
	}

}

package com.afterhugging.afterhugging.global.enums;

import lombok.Getter;

@Getter
public enum UserRole {
	ADMIN("ROLE_ADMIN"), USER("ROLE_USER"), VISITOR("ROLE_VISITOR");

	private final String authority;

	UserRole(String authority) {
		this.authority = authority;
	}
}

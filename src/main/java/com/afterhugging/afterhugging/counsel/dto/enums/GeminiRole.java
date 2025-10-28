package com.afterhugging.afterhugging.counsel.dto.enums;

import com.google.genai.types.Content;
import com.google.genai.types.Part;

import lombok.Getter;

@Getter
public enum GeminiRole {
	SYSTEM("system"),
	USER("user"),
	ASSISTANT("model"),
	NONE(null);

	private final String roleName;

	GeminiRole(String roleName) {
		this.roleName = roleName;
	}

	public static Content userQuestion(String question) {
		return talk(USER, question);
	}

	public static Content modelAnswer(String answer) {
		return talk(ASSISTANT, answer);
	}

	public static GeminiRole search(Content content) {
		for (GeminiRole value : values()) {
			if (value.roleName.equals(content.role().get())) {
				return value;
			}
		}
		return NONE;
	}

	private static Content talk(GeminiRole role, String content) {
		return Content.builder().role(role.getRoleName()).parts(Part.builder().text(content).build()).build();
	}
}

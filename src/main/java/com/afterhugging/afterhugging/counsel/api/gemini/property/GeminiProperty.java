package com.afterhugging.afterhugging.counsel.api.gemini.property;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("gemini")
public record GeminiProperty(
	String apiKey,
	String model,
	String role,
	String systemInstruction,
	Float temperature
) {
}

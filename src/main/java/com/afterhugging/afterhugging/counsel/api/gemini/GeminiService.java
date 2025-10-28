package com.afterhugging.afterhugging.global.api.gemini;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.afterhugging.afterhugging.global.api.gemini.property.GeminiProperty;
import com.google.genai.Client;
import com.google.genai.Models;
import com.google.genai.types.Content;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Part;

@Service
public class GeminiService {
	private final GeminiProperty geminiProperty;
	private final Models models;
	private final GenerateContentConfig geminiModelConfig;

	public GeminiService(GeminiProperty geminiProperty) {
		this.geminiProperty = geminiProperty;
		this.models = Client.builder().apiKey(geminiProperty.apiKey()).build().models;
		this.geminiModelConfig = GenerateContentConfig.builder()
			.temperature(geminiProperty.temperature())
			.systemInstruction(
				Content.builder().role(geminiProperty.role()).parts(Part.builder().text(
					geminiProperty.systemInstruction()).build()).build())
			.build();
	}

	public GenerateContentResponse answerQuestion(List<Content> contents) {
		return models.generateContent(geminiProperty.model(), contents, geminiModelConfig);
	}

}

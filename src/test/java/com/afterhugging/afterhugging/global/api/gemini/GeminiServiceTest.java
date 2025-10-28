package com.afterhugging.afterhugging.global.api.gemini;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.afterhugging.afterhugging.counsel.api.gemini.GeminiService;
import com.afterhugging.afterhugging.counsel.api.gemini.property.GeminiProperty;
import com.google.genai.types.Content;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Part;

import lombok.extern.slf4j.Slf4j;

@SpringBootTest
@Slf4j
class GeminiServiceTest {
	@Autowired
	private GeminiProperty geminiProperty;

	@Test
	void test2(@Autowired GeminiService geminiService) {
		Content startContent = Content.builder().role("user").parts(Part.builder().text("나 지금 헤어졌어 어떻게 해야해?").build()).build();

		GenerateContentResponse generateContentResponse = geminiService.answerQuestion(List.of(startContent));
		log.info("[gwj] : " + generateContentResponse);
	}
}
package com.afterhugging.afterhugging.counsel.service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.afterhugging.afterhugging.counsel.api.gemini.GeminiService;
import com.afterhugging.afterhugging.counsel.domain.UserCounselHistory;
import com.afterhugging.afterhugging.counsel.dto.enums.GeminiRole;
import com.afterhugging.afterhugging.counsel.dto.response.CounselReadResponse;
import com.afterhugging.afterhugging.counsel.repository.UserCounselHistoryRepository;
import com.afterhugging.afterhugging.global.utils.JsonUtils;
import com.google.genai.types.Content;
import com.google.genai.types.GenerateContentResponse;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class CounselHistoryService {
	private final UserCounselHistoryRepository userCounselHistoryRepository;
	private final GeminiService geminiService;
	private final JsonUtils jsonUtils;

	public List<CounselReadResponse> readCounselHistory(Long memberId) {
		Optional<UserCounselHistory> history = userCounselHistoryRepository.findCounselHistoryByMemberId(
			memberId);
		if (history.isPresent()) {
			List<Content> contents = jsonUtils.fromJson(history.get().getConversationJson());
			return contents.stream().map(content -> new CounselReadResponse(GeminiRole.search(content), content.text())).toList();
		}
		return Collections.emptyList();
	}

	@Transactional
	public String counsel(Long memberId, String question) {
		// 1. 기존 데이터 조회
		UserCounselHistory history = userCounselHistoryRepository.findCounselHistoryByMemberId(memberId)
			.orElseGet(() -> new UserCounselHistory(memberId, "[]")); // 없으면 새 객체 생성

		// 2. JSON을 List<Content>로 변환
		List<Content> contents = jsonUtils.fromJson(history.getConversationJson());

		// 3. 새로운 대화 내용 추가 / 전처리 가능
		String answer = questionAndAnswer(question, contents);
		// 필요하다면 모델 답변이나 다른 전처리 작업 수행

		// 4. 다시 JSON으로 변환 후 update
		history.setConversationJson(jsonUtils.toJson(contents));

		// 5. DB에 저장 (새 객체면 insert, 기존 객체면 update)
		userCounselHistoryRepository.save(history);

		return answer;
	}

	private String questionAndAnswer(String question, List<Content> contents) {
		contents.add(GeminiRole.userQuestion(question));
		GenerateContentResponse response = geminiService.answerQuestion(contents);
		String answer = response.text();
		contents.add(GeminiRole.modelAnswer(answer));
		return answer;
	}

	@Transactional
	public void deleteCounselHistory(Long memberId) {
		userCounselHistoryRepository.deleteByMemberId(memberId);
	}

}

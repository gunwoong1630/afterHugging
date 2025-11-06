package com.afterhugging.afterhugging.global.mothers;

import static com.afterhugging.afterhugging.global.mothers.EntityMother.*;

import java.time.LocalDateTime;

import com.afterhugging.afterhugging.story.domain.BreakupStory;

import lombok.experimental.UtilityClass;

@UtilityClass
public class BreakupStoryMother extends EntityMother{

	public static BreakupStory defaultStory() {
		return BreakupStory.builder()
			.memberId(-1L)
			.title("첫사랑")
			.content("헤어졌어요")
			.recommendCnt(0)
			.build();
	}

	public static BreakupStory mock(Long memberId) {
		return BreakupStory.builder()
			.memberId(memberId)
			.title("첫사랑")
			.content("헤어졌어요")
			.recommendCnt(0)
			.build();
	}

	public static BreakupStory mock() {
		return BreakupStory.builder()
			.memberId(getRandomLong(100))
			.title("test title " + getRandomInt(1000))
			.content("test content " + getRandomInt(1000))
			.recommendCnt(getRandomInt(100))
			.build();
	}

	public static BreakupStory mock(Long memberId, String title, String content, int recommendCnt) {
		return BreakupStory.builder()
			.memberId(memberId)
			.title(title)
			.content(content)
			.recommendCnt(recommendCnt)
			.build();
	}

}

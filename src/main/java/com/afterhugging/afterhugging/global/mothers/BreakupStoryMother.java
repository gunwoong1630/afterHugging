package com.afterhugging.afterhugging.global.mother;

import java.util.Random;

import com.afterhugging.afterhugging.story.domain.BreakupStory;

public class BreakupStoryMother {
	public static Random RANDOM = new Random();

	public static BreakupStory defaultStory() {
		return BreakupStory.builder()
			.memberId(0L)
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
			.memberId(RANDOM.nextLong())
			.title("test title " + RANDOM.nextInt(1000))
			.content("test content " + RANDOM.nextInt(1000))
			.recommendCnt(RANDOM.nextInt(100))
			.build();
	}
}

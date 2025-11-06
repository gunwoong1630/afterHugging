package com.afterhugging.afterhugging.global.mothers;

import static com.afterhugging.afterhugging.global.mothers.EntityMother.*;
import static com.afterhugging.afterhugging.message.service.BreakupMessageService.*;

import java.util.concurrent.ThreadLocalRandom;

import com.afterhugging.afterhugging.global.s2.utils.S2Utils;
import com.afterhugging.afterhugging.message.domain.BreakupMessage;
import com.afterhugging.afterhugging.story.domain.BreakupStory;

import lombok.experimental.UtilityClass;

@UtilityClass
public class BreakupStoryMessageMother extends EntityMother {

	public static BreakupMessage mock(Long memberId) {
		double swLat = 36.280;
		double swLng = 127.300;
		double neLat = 36.450;
		double neLng = 127.480;

		double lat = random(swLat, neLat);
		double lng = random(swLng, neLng);

		return BreakupMessage.builder()
			.memberId(memberId)
			.title("첫사랑")
			.content("헤어졌어요")
			.s2CellId(S2Utils.getCellId(lat, lng, S2_LEVEL))
			.build();
	}

	private static double random(double min, double max) {
		return ThreadLocalRandom.current().nextDouble(min, max);
	}

	public static BreakupStory mock() {
		return BreakupStory.builder()
			.memberId(getRandomLong(100))
			.title("test title " + getRandomInt(1000))
			.content("test content " + getRandomInt(1000))
			.recommendCnt(getRandomInt(100))
			.build();
	}
}

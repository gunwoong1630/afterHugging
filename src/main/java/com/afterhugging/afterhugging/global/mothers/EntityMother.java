package com.afterhugging.afterhugging.global.mothers;

import java.util.Random;

public class EntityMother {
	private static final Random RANDOM = new Random();

	protected static int getRandomInt() {
		return RANDOM.nextInt();
	}

	protected static int getRandomInt(int max) {
		return RANDOM.nextInt(max);
	}

	protected static long getRandomLong() {
		return RANDOM.nextLong();
	}

	protected static long getRandomLong(long max) {
		return RANDOM.nextLong(max);
	}

}

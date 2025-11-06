package com.afterhugging.afterhugging.global.utils;

import lombok.experimental.UtilityClass;

@UtilityClass
public class StringUtils {

	/**
	 * 주어진 길이보다 긴 문자열을 잘라내고 "..."을 붙여 반환합니다.
	 *
	 * @param line   원본 문자열
	 * @param length 최대 길이
	 * @return 잘린 문자열 또는 원본 문자열
	 */
	public String shortFormatBuilder(String line, int length) {
		if (line == null)
			return "";
		if (line.length() <= length)
			return line;
		StringBuilder sb = new StringBuilder();
		sb.append(line, 0, length);
		sb.append("...");
		return sb.toString();
	}

}

package com.afterhugging.afterhugging.global.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.experimental.UtilityClass;

@UtilityClass
public class TimeUtils {

	public String dateFormatFrom(LocalDateTime time) {
		return time.format(DateTimeFormatter.ofPattern("yyyy.MM.dd HH:mm:ss"));
	}

	public String friendlyDateFormatFrom(LocalDateTime time) {
		LocalDate today = LocalDate.now();
		LocalDate createdDate = time.toLocalDate();

		if (createdDate.isEqual(today)) {
			return time.format(DateTimeFormatter.ofPattern("HH:mm"));
		} else if (createdDate.getYear() == today.getYear()) {
			return time.format(DateTimeFormatter.ofPattern("MM-dd"));
		} else {
			return time.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		}
	}
}

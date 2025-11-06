package com.afterhugging.afterhugging.counsel.api.kakao.property;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("kakao")
public record KakaoProperty(
	String javascriptKey
) {
}

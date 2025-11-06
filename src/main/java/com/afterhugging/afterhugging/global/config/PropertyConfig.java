package com.afterhugging.afterhugging.global.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import com.afterhugging.afterhugging.counsel.api.gemini.property.GeminiProperty;
import com.afterhugging.afterhugging.counsel.api.kakao.property.KakaoProperty;

@Configuration
@EnableConfigurationProperties({GeminiProperty.class, KakaoProperty.class})
public class PropertyConfig {
}

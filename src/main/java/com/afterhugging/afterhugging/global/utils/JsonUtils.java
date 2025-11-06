package com.afterhugging.afterhugging.global.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.afterhugging.afterhugging.global.exception.message.GlobalExceptionMessage;
import com.afterhugging.afterhugging.global.exception.type.GlobalException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.genai.types.Content;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JsonUtils {
    private final ObjectMapper objectMapper;

    /**
     * Part 리스트를 JSON 문자열로 변환하여 저장용으로 반환
     */
    public String toJson(List<Content> histories) {
        return histories.stream().map(Content::toJson).collect(Collectors.joining(",", "[", "]"));
    }

    /**
     * DB에서 가져온 JSON 문자열을 Part 리스트로 변환
     */
    public List<Content> fromJson(String json) {
        try {
            List<Content> contents = new ArrayList<>();
            JsonNode jsonNode = objectMapper.readTree(json);
            for (JsonNode node : jsonNode) {
                contents.add(Content.fromJson(node.toString()));
            }
            return contents;
        } catch (JsonProcessingException e) {
            throw new GlobalException(GlobalExceptionMessage.JSON_EXCEPTION);
        }
    }

    public InputStream getInputStream(String filePath) {
        try {
            return new ClassPathResource(filePath).getInputStream();
        } catch (IOException e) {
            throw new GlobalException(GlobalExceptionMessage.JSON_EXCEPTION);
        }
    }

    public <T> List<T> readValues(String filePath, Class<T> clazz) {
        try {
            return objectMapper.readValue(getInputStream(filePath),
                    objectMapper.getTypeFactory().constructCollectionType(List.class, clazz)
            );
        } catch (IOException e) {
            throw new GlobalException(GlobalExceptionMessage.JSON_EXCEPTION);
        }

    }

}

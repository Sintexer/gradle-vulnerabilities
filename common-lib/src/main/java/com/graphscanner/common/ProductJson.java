package com.graphscanner.common;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;

public final class ProductJson {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private ProductJson() {
    }

    public static String toJson(ProductDto dto) {
        try {
            return MAPPER.writeValueAsString(dto);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Failed to serialize ProductDto", e);
        }
    }

    public static ProductDto fromJson(String json) {
        try {
            return MAPPER.readValue(json, ProductDto.class);
        } catch (IOException e) {
            throw new IllegalArgumentException("Failed to deserialize ProductDto", e);
        }
    }
}

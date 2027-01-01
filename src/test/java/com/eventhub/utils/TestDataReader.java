package com.eventhub.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;

public class TestDataReader {
    public static <T> T read(String path, Class<T> type) {
        try (InputStream stream = TestDataReader.class.getClassLoader().getResourceAsStream(path)) {
            if (stream == null) {
                throw new RuntimeException("Test data not found: " + path);
            }
            return new ObjectMapper().readValue(stream, type);
        } catch (IOException e) {
            throw new RuntimeException("Could not read " + path, e);
        }
    }
}

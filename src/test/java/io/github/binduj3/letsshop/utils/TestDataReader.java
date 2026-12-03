package io.github.binduj3.letsshop.utils;

import io.github.binduj3.letsshop.models.UserTestData;
import tools.jackson.databind.json.JsonMapper;

import java.io.File;

public class TestDataReader {
    public static JsonMapper MAPPER =JsonMapper.builder().build();

    public static UserTestData Users = load(Constants.USER_JSON, UserTestData.class);

    public static final <T> T load(String fileName, Class<T> classType) {
        T data = MAPPER.readValue(
                new File(fileName),
                classType
        );

        return data;
    }
}

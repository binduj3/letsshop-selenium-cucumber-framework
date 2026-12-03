package io.github.binduj3.letsshop.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Properties;

public class Reader {

    public static Properties load(String CONFIG_FILE) {
        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE)) {
            properties.load(fis);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read config file: " + CONFIG_FILE
                    + " (run from the project root folder)", e);
        }
        return properties;
    }
}

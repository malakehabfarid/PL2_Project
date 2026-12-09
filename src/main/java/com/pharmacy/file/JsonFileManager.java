package com.pharmacy.file;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JsonFileManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static <T> List<T> readFromFile(String filePath, Class<T[]> type) {
        File file = new File(filePath);
        if (!file.exists() || file.length() == 0) return new ArrayList<>();
        try (FileReader reader = new FileReader(file)) {
            T[] result = GSON.fromJson(reader, type);
            return result == null ? new ArrayList<>() : new ArrayList<>(Arrays.asList(result));
        } catch (IOException | RuntimeException e) {
            throw new RuntimeException("Could not read " + filePath + ": " + e.getMessage(), e);
        }
    }

    public static <T> void writeToFile(String filePath, List<T> data) {
        File file = new File(filePath);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs())
            throw new RuntimeException("Could not create folder: " + parent);
        try (FileWriter writer = new FileWriter(file)) {
            GSON.toJson(data, writer);
        } catch (IOException e) {
            throw new RuntimeException("Could not write " + filePath + ": " + e.getMessage(), e);
        }
    }

    public static boolean fileExists(String filePath) { return new File(filePath).exists(); }
}

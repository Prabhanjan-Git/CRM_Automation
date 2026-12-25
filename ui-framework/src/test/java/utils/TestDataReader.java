package utils;

import java.io.InputStream;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import core.LoggerUtils;

public final class TestDataReader {

    private static final ObjectMapper OBJECT_MAPPER =
            new ObjectMapper();

    private static JsonNode testData;

    private TestDataReader() {
        // Prevent object creation
    }

    /**
     * Loads test data according to the environment configured
     * in config.properties.
     *
     * Supported examples:
     * env=sit
     * env=uat
     */
    private static JsonNode getTestData() {

        if (testData != null) {
            return testData;
        }

        String environment =
                ConfigReader.get("env");

        if (environment == null
                || environment.isBlank()) {

            throw new IllegalStateException(
                    "Environment is missing in config.properties"
            );
        }

        String filePath =
                "testdata/"
                        + environment.trim().toLowerCase()
                        + "-testdata.json";

        LoggerUtils.info(
                "Loading test data from: " + filePath
        );

        try (InputStream inputStream =
                TestDataReader.class
                        .getClassLoader()
                        .getResourceAsStream(filePath)) {

            if (inputStream == null) {
                throw new IllegalStateException(
                        "Test data file was not found: "
                                + filePath
                );
            }

            testData =
                    OBJECT_MAPPER.readTree(inputStream);

            return testData;

        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Unable to load test data file: "
                            + filePath,
                    exception
            );
        }
    }

    /**
     * Reads a String value using a dot-separated JSON path.
     *
     * Example:
     * getString("dashboardSearch.msisdn")
     */
    public static String getString(String jsonPath) {

        JsonNode currentNode = getNode(jsonPath);

        if (!currentNode.isValueNode()) {
            throw new IllegalArgumentException(
                    "JSON path does not contain a simple value: "
                            + jsonPath
            );
        }

        String value = currentNode.asText();

        LoggerUtils.info(
                "Test data loaded for key: " + jsonPath
        );

        return value;
    }

    public static int getInt(String jsonPath) {

        JsonNode currentNode = getNode(jsonPath);

        if (!currentNode.isNumber()) {
            throw new IllegalArgumentException(
                    "JSON path is not numeric: " + jsonPath
            );
        }

        return currentNode.asInt();
    }

    public static boolean getBoolean(String jsonPath) {

        JsonNode currentNode = getNode(jsonPath);

        if (!currentNode.isBoolean()) {
            throw new IllegalArgumentException(
                    "JSON path is not Boolean: " + jsonPath
            );
        }

        return currentNode.asBoolean();
    }

    private static JsonNode getNode(String jsonPath) {

        if (jsonPath == null || jsonPath.isBlank()) {
            throw new IllegalArgumentException(
                    "JSON path cannot be null or blank"
            );
        }

        JsonNode currentNode = getTestData();

        for (String key : jsonPath.split("\\.")) {

            currentNode = currentNode.get(key);

            if (currentNode == null
                    || currentNode.isMissingNode()
                    || currentNode.isNull()) {

                throw new IllegalArgumentException(
                        "Test data was not found for JSON path: "
                                + jsonPath
                );
            }
        }

        return currentNode;
    }

    /**
     * Clears cached test data when switching environments
     * inside the same JVM.
     */
    public static void clearCache() {
        testData = null;
    }
}

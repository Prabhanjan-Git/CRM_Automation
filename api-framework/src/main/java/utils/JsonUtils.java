package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public final class JsonUtils {

    private static final ObjectMapper MAPPER =
            new ObjectMapper();

    private JsonUtils() {
    }

    public static String removeField(
            String json,
            String parentPath,
            String fieldName) {

        try {
            JsonNode rootNode =
                    MAPPER.readTree(json);

            ObjectNode parentNode;

            if (parentPath == null
                    || parentPath.trim().isEmpty()
                    || "root".equalsIgnoreCase(parentPath)) {

                parentNode = (ObjectNode) rootNode;

            } else {
                JsonNode selectedNode =
                        rootNode.at(
                                toJsonPointer(parentPath)
                        );

                if (!selectedNode.isObject()) {
                    throw new IllegalArgumentException(
                            "JSON parent path is not an object: "
                                    + parentPath
                    );
                }

                parentNode = (ObjectNode) selectedNode;
            }

            parentNode.remove(fieldName);

            return MAPPER.writeValueAsString(rootNode);

        } catch (Exception exception) {
            throw new RuntimeException(
                    "Unable to remove field "
                            + fieldName
                            + " under "
                            + parentPath,
                    exception
            );
        }
    }

    public static String setStringField(
            String json,
            String jsonPath,
            String value) {

        try {
            JsonNode rootNode =
                    MAPPER.readTree(json);

            int finalDot =
                    jsonPath.lastIndexOf('.');

            String parentPath;
            String fieldName;

            if (finalDot < 0) {
                parentPath = "root";
                fieldName = jsonPath;
            } else {
                parentPath = jsonPath.substring(
                        0,
                        finalDot
                );

                fieldName = jsonPath.substring(
                        finalDot + 1
                );
            }

            ObjectNode parentNode;

            if ("root".equalsIgnoreCase(parentPath)) {

                parentNode = (ObjectNode) rootNode;

            } else {
                JsonNode selectedNode =
                        rootNode.at(
                                toJsonPointer(parentPath)
                        );

                if (!selectedNode.isObject()) {
                    throw new IllegalArgumentException(
                            "JSON parent path is not an object: "
                                    + parentPath
                    );
                }

                parentNode = (ObjectNode) selectedNode;
            }

            parentNode.put(fieldName, value);

            return MAPPER.writeValueAsString(rootNode);

        } catch (Exception exception) {
            throw new RuntimeException(
                    "Unable to update JSON field: "
                            + jsonPath,
                    exception
            );
        }
    }

    public static String prettify(
            String json) {

        try {
            Object jsonObject =
                    MAPPER.readValue(
                            json,
                            Object.class
                    );

            return MAPPER
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(jsonObject);

        } catch (Exception exception) {
            return json;
        }
    }

    private static String toJsonPointer(
            String dotPath) {

        if (dotPath == null
                || dotPath.trim().isEmpty()
                || "root".equalsIgnoreCase(dotPath)) {

            return "";
        }

        return "/"
                + dotPath.trim()
                .replace(".", "/");
    }
}

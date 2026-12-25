package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigManager {

    private static final Properties PROPERTIES =
            new Properties();

    private static final String ENVIRONMENT;

    static {

        ENVIRONMENT =
                System.getProperty("env", "qa");

        loadConfiguration();
    }

    private ConfigManager() {
    }

    private static void loadConfiguration() {

        String fileName =
                "config/"
                        + ENVIRONMENT
                        + ".properties";

        System.out.println(
                "Loading configuration file: "
                        + fileName
        );

        try (InputStream inputStream =
                     ConfigManager.class
                             .getClassLoader()
                             .getResourceAsStream(fileName)) {

            if (inputStream == null) {
                throw new IllegalStateException(
                        "Configuration file was not found "
                                + "on the classpath: "
                                + fileName
                );
            }

            PROPERTIES.load(inputStream);

            System.out.println(
                    "Configuration loaded successfully: "
                            + fileName
            );

            System.out.println(
                    "Configured CRM base URL: "
                            + PROPERTIES.getProperty(
                                    "crmBaseUrl"
                            )
            );

        } catch (IOException exception) {

            throw new IllegalStateException(
                    "Unable to load configuration: "
                            + fileName,
                    exception
            );
        }
    }

    public static String get(String key) {

        /*
         * First priority: Java system property.
         * Example: -DcrmBaseUrl=https://...
         */
        String systemProperty =
                System.getProperty(key);

        if (isNotBlank(systemProperty)) {
            return systemProperty.trim();
        }

        /*
         * Second priority: operating-system environment variable.
         */
        String environmentVariable =
                System.getenv(
                        toEnvironmentVariableName(key)
                );

        if (isNotBlank(environmentVariable)) {
            return environmentVariable.trim();
        }

        /*
         * Third priority: environment property file.
         */
        String propertyValue =
                PROPERTIES.getProperty(key);

        return isNotBlank(propertyValue)
                ? propertyValue.trim()
                : null;
    }

    public static String getRequired(String key) {

        String value = get(key);

        if (!isNotBlank(value)) {

            throw new IllegalStateException(
                    "Required configuration is missing: "
                            + key
                            + ". Loaded environment: "
                            + ENVIRONMENT
                            + ". Expected file: config/"
                            + ENVIRONMENT
                            + ".properties"
            );
        }

        return value;
    }

    public static boolean getBoolean(
            String key,
            boolean defaultValue) {

        String value = get(key);

        return isNotBlank(value)
                ? Boolean.parseBoolean(value)
                : defaultValue;
    }

    private static String toEnvironmentVariableName(
            String key) {

        if ("clientId".equals(key)) {
            return "API_CLIENT_ID";
        }

        if ("clientSecret".equals(key)) {
            return "API_CLIENT_SECRET";
        }

        if ("tokenUrl".equals(key)) {
            return "API_TOKEN_URL";
        }

        if ("crmBaseUrl".equals(key)) {
            return "CRM_BASE_URL";
        }

        if ("umBaseUrl".equals(key)) {
            return "UM_BASE_URL";
        }

        return key
                .replaceAll(
                        "([a-z])([A-Z])",
                        "$1_$2"
                )
                .toUpperCase();
    }

    private static boolean isNotBlank(
            String value) {

        return value != null
                && !value.trim().isEmpty();
    }
}

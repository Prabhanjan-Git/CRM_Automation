package utils;

import java.io.FileInputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import core.LoggerUtils;

public final class ConfigReader {

    private static final Properties prop =
            new Properties();

    private static String activeEnvironment;

    static {
        loadConfiguration();
    }

    private ConfigReader() {
    }

    private static void loadConfiguration() {

        try {
            /*
             * Load the common config file first.
             *
             * Example:
             * src/test/resources/config/config.properties
             */
            Path commonConfigPath =
                    Paths.get(
                            Constants.CONFIG_TXT_FILE
                    );

            try (FileInputStream commonInput =
                    new FileInputStream(
                            commonConfigPath.toFile()
                    )) {

                prop.load(commonInput);
            }

            /*
             * Command-line environment takes priority.
             *
             * Example:
             * mvn clean test -Denv=uat
             */
            String configuredEnvironment =
                    System.getProperty(
                            "env",
                            prop.getProperty(
                                    "env",
                                    "sit"
                            )
                    );

            LoggerUtils.info(
                    "Environment resolution"
                            + " | JVM env property: "
                            + System.getProperty("env")
                            + " | Config file env: "
                            + prop.getProperty("env")
                            + " | Resolved env: "
                            + configuredEnvironment
            );

            activeEnvironment =
                    configuredEnvironment
                            .trim()
                            .toLowerCase();

            validateEnvironment(
                    activeEnvironment
            );

            /*
             * Find sit.properties or uat.properties
             * in the same folder as config.properties.
             */
            Path configDirectory =
                    commonConfigPath.getParent();

            if (configDirectory == null) {
                configDirectory =
                        Paths.get(".");
            }

            Path environmentConfigPath =
                    configDirectory.resolve(
                            activeEnvironment
                                    + ".properties"
                    );

            /*
             * Load environment-specific configuration.
             *
             * These values are added to the same property
             * collection. If the same key exists in both
             * files, the environment-specific value wins.
             */
            try (FileInputStream environmentInput =
                    new FileInputStream(
                            environmentConfigPath.toFile()
                    )) {

                prop.load(environmentInput);
            }

            /*
             * Store the resolved environment so that
             * ConfigReader.get("env") returns the
             * command-line override when used.
             */
            prop.setProperty(
                    "env",
                    activeEnvironment
            );

            LoggerUtils.info(
                    "Configuration loaded successfully"
                            + " | Environment: "
                            + activeEnvironment
                            + " | Browser: "
                            + prop.getProperty("browser")
                            + " | Mode: "
                            + prop.getProperty("mode")
                            + " | Environment file: "
                            + environmentConfigPath
            );

        } catch (Exception e) {

            throw new ExceptionInInitializerError(
                    "Unable to load configuration: "
                            + e.getMessage()
            );
        }
    }

    private static void validateEnvironment(
            String environment) {

        if (!"sit".equalsIgnoreCase(environment)
                && !"uat".equalsIgnoreCase(environment)
                && !"preprod".equalsIgnoreCase(environment)) {

            throw new IllegalArgumentException(
                    "Unsupported environment: "
                            + environment
                            + ". Supported environments are "
                            + "sit, uat and preprod."
            );
        }
    }
    public static String get(String key) {

        /*
         * Individual JVM properties take priority.
         *
         * Examples:
         * -Dbrowser=chrome
         * -Dmode=headless
         */
        String systemValue =
                System.getProperty(key);

        if (systemValue != null
                && !systemValue.isBlank()) {

            return systemValue.trim();
        }

        String value =
                prop.getProperty(key);

        if (value == null || value.isBlank()) {

            throw new RuntimeException(
                    "Configuration key is missing or blank: "
                            + key
                            + " | Environment: "
                            + activeEnvironment
            );
        }

        return value.trim();
    }

    public static String getOptional(String key) {

        String systemValue =
                System.getProperty(key);

        if (systemValue != null
                && !systemValue.isBlank()) {

            return systemValue.trim();
        }

        String value =
                prop.getProperty(key);

        return value == null
                ? null
                : value.trim();
    }

    public static String getEnvironment() {

        return activeEnvironment;
    }

    public static List<Map<String, String>>
            getAllUsers() {

        List<Map<String, String>> users =
                new ArrayList<>();

        int index = 1;

        while (true) {

            String prefix =
                    "user" + index;

            String username =
                    prop.getProperty(
                            prefix + ".username"
                    );

            /*
             * Stop when the next numbered user
             * is not available.
             */
            if (username == null
                    || username.isBlank()) {

                break;
            }

            String password =
                    prop.getProperty(
                            prefix + ".password"
                    );

            String answer =
                    prop.getProperty(
                            prefix + ".answer"
                    );

            if (password == null
                    || password.isBlank()) {

                throw new RuntimeException(
                        "Password is unavailable for "
                                + prefix
                                + " in environment: "
                                + activeEnvironment
                );
            }

            if (answer == null
                    || answer.isBlank()) {

                throw new RuntimeException(
                        "Security answer is unavailable for "
                                + prefix
                                + " in environment: "
                                + activeEnvironment
                );
            }

            Map<String, String> user =
                    new HashMap<>();

            user.put(
                    "username",
                    username.trim()
            );

            user.put(
                    "password",
                    password.trim()
            );

            user.put(
                    "answer",
                    answer.trim()
            );

            users.add(user);

            index++;
        }

        if (users.isEmpty()) {

            throw new RuntimeException(
                    "No automation users were found"
                            + " | Environment: "
                            + activeEnvironment
            );
        }

        LoggerUtils.info(
                "Automation users loaded"
                        + " | Environment: "
                        + activeEnvironment
                        + " | User count: "
                        + users.size()
        );

        return users;
    }
}

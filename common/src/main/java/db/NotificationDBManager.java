package db;

import java.sql.Connection;
import java.sql.DriverManager;

//import utils.ConfigReader;
import utils.LoggerUtils;

public final class NotificationDBManager {

	private static final ThreadLocal<Connection> threadConnection =
            new ThreadLocal<>();

    /*
     * Temporary local DB configuration.
     * Do not commit actual credentials to Git.
     */
    private static final String DB_URL =
            "jdbc:postgresql://<db-host>:5432/<db-name>";

    private static final String DB_USERNAME =
            "CHANGE_ME";

    private static final String DB_PASSWORD =
            "CHANGE_ME";

    private NotificationDBManager() {
    }

    public static Connection getConnection() {
        try {
            Connection currentConnection =
                    threadConnection.get();

            if (currentConnection == null
                    || currentConnection.isClosed()) {

                Connection connection =
                        DriverManager.getConnection(
                                DB_URL,
                                DB_USERNAME,
                                DB_PASSWORD
                        );

                threadConnection.set(connection);

                LoggerUtils.info(
                        "Thread: "
                                + Thread.currentThread().getId()
                                + " | Notification DB connection created"
                );

                logConnectionDetails(connection);
            }

            return threadConnection.get();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Notification DB connection failed: "
                            + e.getMessage(),
                    e
            );
        }
    }

    private static void logConnectionDetails(
            Connection connection) {

        try {
            String databaseName =
                    connection.getCatalog();

            String schemaName =
                    connection.getSchema();

            LoggerUtils.info(
                    "Notification DB connection details"
                            + " | Database: "
                            + databaseName
                            + " | Schema: "
                            + schemaName
            );

        } catch (Exception e) {

            LoggerUtils.info(
                    "Unable to log Notification DB metadata: "
                            + e.getMessage()
            );
        }
    }

    public static void closeConnection() {

        try {
            Connection connection =
                    threadConnection.get();

            if (connection != null
                    && !connection.isClosed()) {

                connection.close();
            }

        } catch (Exception e) {

            LoggerUtils.error(
                    "Unable to close Notification DB connection: "
                            + e.getMessage()
            );

        } finally {

            threadConnection.remove();

            LoggerUtils.info(
                    "Thread: "
                            + Thread.currentThread().getId()
                            + " | Notification DB connection cleared"
            );
        }
    }
    public static void validateNotificationTableAccess() {

        String diagnosticSql =
                "SELECT "
                        + "current_database() AS database_name, "
                        + "current_schema() AS schema_name, "
                        + "to_regclass("
                        + "'notification.cmn_ntfctn_sms_audit'"
                        + ") AS relation_name";

        try {
            Connection connection =
                    getConnection();

            try (
                    java.sql.PreparedStatement statement =
                            connection.prepareStatement(
                                    diagnosticSql
                            );

                    java.sql.ResultSet resultSet =
                            statement.executeQuery()
            ) {

                if (!resultSet.next()) {

                    throw new IllegalStateException(
                            "Notification DB diagnostic "
                                    + "returned no result"
                    );
                }

                String databaseName =
                        resultSet.getString(
                                "database_name"
                        );

                String schemaName =
                        resultSet.getString(
                                "schema_name"
                        );

                String relationName =
                        resultSet.getString(
                                "relation_name"
                        );

                LoggerUtils.info(
                        "Notification DB diagnostic"
                                + " | Database: "
                                + databaseName
                                + " | Current schema: "
                                + schemaName
                                + " | Audit relation: "
                                + relationName
                );

                if (relationName == null
                        || relationName.isBlank()) {

                    throw new IllegalStateException(
                            "Notification audit relation is unavailable"
                                    + " | Connected database: "
                                    + databaseName
                                    + " | Expected database: common_sit"
                                    + " | Expected relation: "
                                    + "notification.cmn_ntfctn_sms_audit"
                    );
                }
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Notification DB diagnostic failed: "
                            + e.getMessage(),
                    e
            );
        }
    }
}

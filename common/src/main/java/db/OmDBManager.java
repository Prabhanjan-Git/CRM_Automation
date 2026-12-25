package db;

import java.sql.Connection;
import java.sql.DriverManager;

import utils.LoggerUtils;

public final class OmDBManager {

    private static final ThreadLocal<Connection>
            THREAD_CONNECTION =
            new ThreadLocal<>();

    private static final String DB_URL =
            "jdbc:postgresql://<db-host>:5432/<db-name>";

    /*
     * Temporarily use the approved OM DB credentials.
     * Move them to environment properties afterward.
     */
    private static final String DB_USERNAME =
            "CHANGE_ME";

    private static final String DB_PASSWORD =
            "CHANGE_ME";

    private OmDBManager() {
        // Prevent object creation.
    }

    public static Connection getConnection() {

        try {
            Connection connection =
                    THREAD_CONNECTION.get();

            if (connection == null
                    || connection.isClosed()) {

                connection =
                        DriverManager.getConnection(
                                DB_URL,
                                DB_USERNAME,
                                DB_PASSWORD
                        );

                THREAD_CONNECTION.set(
                        connection
                );

                LoggerUtils.info(
                        "Thread: "
                                + Thread.currentThread().getId()
                                + " | OM DB connection created"
                                + " | Database: "
                                + connection.getCatalog()
                                + " | Current schema: "
                                + connection.getSchema()
                );
            }

            return THREAD_CONNECTION.get();

        } catch (Exception exception) {

            throw new RuntimeException(
                    "OM DB connection failed"
                            + " | Reason: "
                            + exception.getMessage(),
                    exception
            );
        }
    }

    public static void closeConnection() {

        try {
            Connection connection =
                    THREAD_CONNECTION.get();

            if (connection != null
                    && !connection.isClosed()) {

                connection.close();
            }

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Unable to close OM DB connection"
                            + " | Reason: "
                            + exception.getMessage()
            );

        } finally {

            THREAD_CONNECTION.remove();

            LoggerUtils.info(
                    "Thread: "
                            + Thread.currentThread().getId()
                            + " | OM DB connection cleared"
            );
        }
    }
    public static void validateOmOrderTableAccess() {

        String sql =
                "SELECT "
                        + "current_database() AS database_name, "
                        + "current_schema() AS schema_name, "
                        + "to_regclass('ordermanagement.om_ord') "
                        + "AS relation_name";

        try {
            Connection connection =
                    getConnection();

            try (
                    java.sql.PreparedStatement statement =
                            connection.prepareStatement(
                                    sql
                            );

                    java.sql.ResultSet resultSet =
                            statement.executeQuery()
            ) {
                if (!resultSet.next()) {

                    throw new IllegalStateException(
                            "OM DB diagnostic returned no result"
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
                        "OM DB diagnostic"
                                + " | Database: "
                                + databaseName
                                + " | Schema: "
                                + schemaName
                                + " | OM order relation: "
                                + relationName
                );

                if (relationName == null
                        || relationName.isBlank()) {

                    throw new IllegalStateException(
                            "OM order relation is unavailable"
                                    + " | Database: "
                                    + databaseName
                                    + " | Expected relation: "
                                    + "ordermanagement.om_ord"
                    );
                }
            }

        } catch (Exception exception) {

            throw new RuntimeException(
                    "OM DB diagnostic failed"
                            + " | Reason: "
                            + exception.getMessage(),
                    exception
            );
        }
    }

}

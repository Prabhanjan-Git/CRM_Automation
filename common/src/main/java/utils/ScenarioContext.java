package utils;

public final class ScenarioContext {

    private static final ThreadLocal<String> USERNAME =
            new ThreadLocal<>();

    private static final ThreadLocal<String> SR =
            new ThreadLocal<>();

    private static final ThreadLocal<String> NAME =
            new ThreadLocal<>();

    private static final ThreadLocal<String> SEARCHED_MSISDN =
            new ThreadLocal<>();

    private static final ThreadLocal<String> ORDER_ID =
            new ThreadLocal<>();

    private ScenarioContext() {
        // Prevent instantiation
    }

    /**
     * Stores logged-in username.
     *
     * @param username user name
     */
    public static void setUsername(
            String username) {

        USERNAME.set(username);

        LoggerUtils.info(
                "Username stored"
                        + " | Username available: "
                        + (username != null
                        && !username.isBlank())
        );
    }

    /**
     * Returns logged-in username.
     *
     * @return username
     */
    public static String getUsername() {
        return USERNAME.get();
    }

    /**
     * Stores generated SR number.
     *
     * @param sr service request number
     */
    public static void setSR(
            String sr) {

        SR.set(sr);

        LoggerUtils.info(
                "SR number stored"
                        + " | SR Number: "
                        + sr
        );
    }

    /**
     * Returns generated SR number.
     *
     * @return SR number
     */
    public static String getSR() {
        String sr = SR.get();

        LoggerUtils.info(
                "SR number retrieved"
                        + " | SR Number: "
                        + sr
        );

        return sr;
    }

    /**
     * Stores customer/agent name.
     *
     * @param name customer/agent name
     */
    public static void setName(
            String name) {

        NAME.set(name);

        LoggerUtils.info(
                "Name stored"
                        + " | Name available: "
                        + (name != null
                        && !name.isBlank())
        );
    }

    /**
     * Returns customer/agent name.
     *
     * @return name
     */
    public static String getName() {
        return NAME.get();
    }

    /**
     * Stores the MSISDN searched during the current scenario.
     *
     * @param msisdn searched customer MSISDN
     */
    public static void setSearchedMsisdn(
            String msisdn) {

        if (msisdn == null
                || msisdn.isBlank()) {

            throw new IllegalArgumentException(
                    "Searched MSISDN cannot be blank"
            );
        }

        String normalizedMsisdn = msisdn.trim();

        SEARCHED_MSISDN.set(
                normalizedMsisdn
        );

        LoggerUtils.info(
                "Searched customer MSISDN stored"
                        + " | MSISDN: "
                        + normalizedMsisdn
        );
    }

    /**
     * Returns the MSISDN searched during the current scenario.
     *
     * @return searched customer MSISDN
     * @throws IllegalStateException if the searched MSISDN is unavailable
     */
    public static String getSearchedMsisdn() {
        String msisdn =
                SEARCHED_MSISDN.get();

        if (msisdn == null
                || msisdn.isBlank()) {

            throw new IllegalStateException(
                    "Searched customer MSISDN is not "
                            + "available for the current scenario"
            );
        }

        LoggerUtils.info(
                "Searched customer MSISDN retrieved"
                        + " | MSISDN: "
                        + msisdn
        );

        return msisdn;
    }

    public static void setOrderId(
            String orderId) {

        if (orderId == null
                || orderId.isBlank()) {

            throw new IllegalArgumentException(
                    "Order ID cannot be blank"
            );
        }

        ORDER_ID.set(
                orderId.trim()
        );

        LoggerUtils.info(
                "Order ID stored in Scenario Context"
                        + " | Order ID available: true"
        );
    }

    public static String getOrderId() {

        String orderId =
                ORDER_ID.get();

        if (orderId == null
                || orderId.isBlank()) {

            throw new IllegalStateException(
                    "Order ID is unavailable for "
                            + "the current scenario"
            );
        }

        LoggerUtils.info(
                "Order ID retrieved from Scenario Context"
                        + " | Order ID available: true"
        );

        return orderId;
    }

    /**
     * Clears all thread-local data.
     */
    public static void clear() {
        LoggerUtils.info(
                "Clearing Scenario Context"
                        + " | Username available: "
                        + (USERNAME.get() != null)
                        + " | SR Number: "
                        + SR.get()
                        + " | Name available: "
                        + (NAME.get() != null)
                        + " | Searched MSISDN: "
                        + SEARCHED_MSISDN.get()
        );

        USERNAME.remove();
        SR.remove();
        NAME.remove();
        SEARCHED_MSISDN.remove();
        ORDER_ID.remove();

        LoggerUtils.info(
                "Scenario Context cleared successfully"
        );
    }

}

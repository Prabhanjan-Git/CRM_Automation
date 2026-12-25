package core;

public final class GetResourceContext {

    private static final ThreadLocal<String>
            TRANSACTION_ID = new ThreadLocal<>();

    private static final ThreadLocal<String>
            RESOURCE_TYPE = new ThreadLocal<>();

    private static final ThreadLocal<String>
            RESOURCE_VALUE = new ThreadLocal<>();

    private GetResourceContext() {
    }

    public static void setTransactionId(
            String transactionId) {

        if (transactionId == null
                || transactionId.isBlank()) {

            throw new IllegalArgumentException(
                    "GetResource transaction ID cannot be blank"
            );
        }

        TRANSACTION_ID.set(
                transactionId.trim()
        );
    }

    public static String getTransactionId() {

        String transactionId =
                TRANSACTION_ID.get();

        if (transactionId == null
                || transactionId.isBlank()) {

            throw new IllegalStateException(
                    "GetResource transaction ID "
                            + "is unavailable for current scenario"
            );
        }

        return transactionId;
    }

    public static void setResourceType(
            String resourceType) {

        RESOURCE_TYPE.set(resourceType);
    }

    public static String getResourceType() {

        return RESOURCE_TYPE.get();
    }

    public static void setResourceValue(
            String resourceValue) {

        RESOURCE_VALUE.set(resourceValue);
    }

    public static String getResourceValue() {

        return RESOURCE_VALUE.get();
    }

    public static void reset() {

        TRANSACTION_ID.remove();
        RESOURCE_TYPE.remove();
        RESOURCE_VALUE.remove();
    }
}

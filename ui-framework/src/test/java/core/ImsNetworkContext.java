package core;

public final class ImsNetworkContext {

    private static final ThreadLocal<Long>
            CAPTURE_START_TIME = new ThreadLocal<>();

    private static final ThreadLocal<String>
            REQUEST_BODY = new ThreadLocal<>();

    private static final ThreadLocal<String>
            RESPONSE_BODY = new ThreadLocal<>();

    private static final ThreadLocal<Integer>
            RESPONSE_STATUS = new ThreadLocal<>();

    private static final ThreadLocal<String>
            REQUEST_METHOD = new ThreadLocal<>();

    private static final ThreadLocal<String>
            REQUEST_URL = new ThreadLocal<>();

    private static final ThreadLocal<String>
            REQUEST_ID = new ThreadLocal<>();

    private ImsNetworkContext() {
    }

    public static void startCapture() {

        CAPTURE_START_TIME.set(
                System.currentTimeMillis()
        );

        REQUEST_BODY.remove();
        RESPONSE_BODY.remove();
        RESPONSE_STATUS.remove();
        REQUEST_METHOD.remove();
        REQUEST_URL.remove();
        REQUEST_ID.remove();
    }

    public static Long getCaptureStartTime() {
        return CAPTURE_START_TIME.get();
    }

    public static void setRequestBody(
            String requestBody) {

        REQUEST_BODY.set(requestBody);
    }

    public static String getRequestBody() {
        return REQUEST_BODY.get();
    }

    public static void setResponseBody(
            String responseBody) {

        RESPONSE_BODY.set(responseBody);
    }

    public static String getResponseBody() {
        return RESPONSE_BODY.get();
    }

    public static void setResponseStatus(
            Integer status) {

        RESPONSE_STATUS.set(status);
    }

    public static Integer getResponseStatus() {
        return RESPONSE_STATUS.get();
    }

    public static void setRequestMethod(
            String method) {

        REQUEST_METHOD.set(method);
    }

    public static String getRequestMethod() {
        return REQUEST_METHOD.get();
    }

    public static void setRequestUrl(
            String requestUrl) {

        REQUEST_URL.set(requestUrl);
    }

    public static String getRequestUrl() {
        return REQUEST_URL.get();
    }

    public static void setRequestId(
            String requestId) {

        REQUEST_ID.set(requestId);
    }

    public static String getRequestId() {
        return REQUEST_ID.get();
    }

    public static void clear() {

        CAPTURE_START_TIME.remove();
        REQUEST_BODY.remove();
        RESPONSE_BODY.remove();
        RESPONSE_STATUS.remove();
        REQUEST_METHOD.remove();
        REQUEST_URL.remove();
        REQUEST_ID.remove();
    }
}

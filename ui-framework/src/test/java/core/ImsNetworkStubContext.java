package core;

import org.openqa.selenium.devtools.NetworkInterceptor;

public final class ImsNetworkStubContext {

    private static final ThreadLocal<NetworkInterceptor>
            INTERCEPTOR = new ThreadLocal<>();

    private static final ThreadLocal<Boolean>
            REQUEST_INTERCEPTED = new ThreadLocal<>();

    private static final ThreadLocal<String>
            INTERCEPTED_REQUEST_BODY = new ThreadLocal<>();

    private ImsNetworkStubContext() {
    }

    public static void setInterceptor(
            NetworkInterceptor interceptor) {

        INTERCEPTOR.set(interceptor);
    }

    public static void markRequestIntercepted(
            String requestBody) {

        REQUEST_INTERCEPTED.set(true);
        INTERCEPTED_REQUEST_BODY.set(requestBody);
    }

    public static boolean wasRequestIntercepted() {

        return Boolean.TRUE.equals(
                REQUEST_INTERCEPTED.get()
        );
    }

    public static String getRequestBody() {

        return INTERCEPTED_REQUEST_BODY.get();
    }

    public static void clear() {

        NetworkInterceptor interceptor =
                INTERCEPTOR.get();

        if (interceptor != null) {

            try {
                interceptor.close();

            } catch (Exception ignored) {
                // Cleanup should continue.
            }
        }

        INTERCEPTOR.remove();
        REQUEST_INTERCEPTED.remove();
        INTERCEPTED_REQUEST_BODY.remove();
    }
}

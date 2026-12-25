package core;

import io.restassured.response.Response;

public final class ResponseBuilder {

    private static final ThreadLocal<Response> RESPONSE =
            new ThreadLocal<>();

    private ResponseBuilder() {
    }

    public static void setResponse(
            Response response) {

        if (response == null) {
            throw new IllegalArgumentException(
                    "API response cannot be null"
            );
        }

        RESPONSE.set(response);
    }

    public static Response getResponse() {

        Response response = RESPONSE.get();

        if (response == null) {
            throw new IllegalStateException(
                    "No API response is available for current scenario"
            );
        }

        return response;
    }

    public static void reset() {
        RESPONSE.remove();
    }
}

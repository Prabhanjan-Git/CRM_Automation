package helper;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import base.DriverFactory;
import core.ImsNetworkContext;
import utils.LoggerUtils;

public final class ImsNetworkMonitor {

    private static final String IMS_ENDPOINT =
            "/mobility-crm/api/simHistory/fetchImsDetails";

    private static final ObjectMapper OBJECT_MAPPER =
            new ObjectMapper();

    private ImsNetworkMonitor() {
    }

    public static void startMonitoring() {
        WebDriver driver =
                DriverFactory.getDriver();

        if (!(driver instanceof ChromiumDriver)) {
            throw new IllegalStateException(
                    "IMS network monitoring requires "
                            + "a Chromium-based driver"
            );
        }

        ChromiumDriver chromiumDriver =
                (ChromiumDriver) driver;

        chromiumDriver.executeCdpCommand(
                "Network.enable",
                new HashMap<>()
        );

        /*
         * Clear old performance events so previous requests
         * cannot be mistaken for the current test flow.
         */
        driver.manage()
                .logs()
                .get(LogType.PERFORMANCE);

        ImsNetworkContext.startCapture();

        LoggerUtils.info(
                "IMS details network monitoring started"
        );
    }

    public static boolean captureImsRequestAndResponse() {
        LoggerUtils.info(
                "Waiting for IMS fetchImsDetails network call"
        );

        WebDriver driver =
                DriverFactory.getDriver();

        if (!(driver instanceof ChromiumDriver)) {
            LoggerUtils.error(
                    "Driver does not support Chromium CDP commands"
            );
            return false;
        }

        ChromiumDriver chromiumDriver =
                (ChromiumDriver) driver;

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(30)
        );

        try {
            Boolean captured = wait.until(currentDriver -> {
                for (LogEntry logEntry
                        : currentDriver.manage()
                                .logs()
                                .get(LogType.PERFORMANCE)) {

                    try {
                        JsonNode root =
                                OBJECT_MAPPER.readTree(
                                        logEntry.getMessage()
                                );

                        JsonNode message =
                                root.path("message");

                        String method =
                                message.path("method")
                                        .asText();

                        JsonNode params =
                                message.path("params");

                        if ("Network.requestWillBeSent"
                                .equals(method)) {
                            captureRequest(params);

                        } else if ("Network.responseReceived"
                                .equals(method)) {
                            captureResponseMetadata(params);
                        }

                    } catch (Exception ignored) {
                        /*
                         * Ignore unrelated or malformed
                         * performance events.
                         */
                    }
                }

                String requestId =
                        ImsNetworkContext.getRequestId();

                Integer responseStatus =
                        ImsNetworkContext
                                .getResponseStatus();

                if (requestId == null
                        || responseStatus == null) {
                    return null;
                }

                String responseBody =
                        getResponseBody(
                                chromiumDriver,
                                requestId
                        );

                if (responseBody == null
                        || responseBody.isBlank()) {
                    return null;
                }

                ImsNetworkContext.setResponseBody(
                        responseBody
                );

                return true;
            });

            LoggerUtils.info(
                    "IMS network call captured"
                            + " | Method: "
                            + ImsNetworkContext
                                    .getRequestMethod()
                            + " | HTTP status: "
                            + ImsNetworkContext
                                    .getResponseStatus()
                            + " | Request body available: "
                            + isNonBlank(
                                    ImsNetworkContext
                                            .getRequestBody()
                            )
                            + " | Response body available: "
                            + isNonBlank(
                                    ImsNetworkContext
                                            .getResponseBody()
                            )
            );

            return Boolean.TRUE.equals(captured);

        } catch (Exception exception) {
            LoggerUtils.error(
                    "IMS network capture failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    private static void captureRequest(
            JsonNode params) {

        JsonNode request =
                params.path("request");

        String requestUrl =
                request.path("url").asText();

        if (!requestUrl.contains(IMS_ENDPOINT)) {
            return;
        }

        String requestMethod =
                request.path("method").asText();

        String requestId =
                params.path("requestId").asText();

        String requestBody =
                request.has("postData")
                        ? request.path("postData").asText()
                        : "";

        ImsNetworkContext.setRequestUrl(
                requestUrl
        );

        ImsNetworkContext.setRequestMethod(
                requestMethod
        );

        ImsNetworkContext.setRequestId(
                requestId
        );

        ImsNetworkContext.setRequestBody(
                requestBody
        );

        LoggerUtils.info(
                "IMS fetchImsDetails request detected"
                        + " | Method: "
                        + requestMethod
                        + " | Request body available: "
                        + !requestBody.isBlank()
        );
    }

    private static void captureResponseMetadata(
            JsonNode params) {

        JsonNode response =
                params.path("response");

        String responseUrl =
                response.path("url").asText();

        if (!responseUrl.contains(IMS_ENDPOINT)) {
            return;
        }

        String requestId =
                params.path("requestId").asText();

        int responseStatus =
                response.path("status").asInt();

        ImsNetworkContext.setRequestId(
                requestId
        );

        ImsNetworkContext.setResponseStatus(
                responseStatus
        );

        LoggerUtils.info(
                "IMS fetchImsDetails response detected"
                        + " | HTTP status: "
                        + responseStatus
        );
    }

    private static String getResponseBody(
            ChromiumDriver driver,
            String requestId) {

        try {
            Map<String, Object> parameters =
                    new HashMap<>();

            parameters.put(
                    "requestId",
                    requestId
            );

            Map<String, Object> result =
                    driver.executeCdpCommand(
                            "Network.getResponseBody",
                            parameters
                    );

            Object responseBody =
                    result.get("body");

            return responseBody == null
                    ? null
                    : responseBody.toString();

        } catch (Exception exception) {
            /*
             * The response may not have finished loading.
             * WebDriverWait will retry.
             */
            return null;
        }
    }

    private static boolean isNonBlank(
            String value) {

        return value != null
                && !value.isBlank();
    }
    public static boolean captureImsRequestAndErrorResponse() {

        LoggerUtils.info(
                "Waiting for IMS fetchImsDetails error response"
        );

        WebDriver driver =
                DriverFactory.getDriver();

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );

        try {
            Boolean captured = wait.until(currentDriver -> {

                for (LogEntry logEntry
                        : currentDriver.manage()
                                .logs()
                                .get(LogType.PERFORMANCE)) {

                    try {
                        JsonNode root =
                                OBJECT_MAPPER.readTree(
                                        logEntry.getMessage()
                                );

                        JsonNode message =
                                root.path("message");

                        String eventMethod =
                                message.path("method")
                                        .asText();

                        JsonNode params =
                                message.path("params");

                        if ("Network.requestWillBeSent"
                                .equals(eventMethod)) {

                            captureRequest(params);

                        } else if ("Network.responseReceived"
                                .equals(eventMethod)) {

                            captureResponseMetadata(params);
                        }

                    } catch (Exception ignored) {
                        // Ignore unrelated events.
                    }
                }

                Integer responseStatus =
                        ImsNetworkContext
                                .getResponseStatus();

                return responseStatus != null
                        ? true
                        : null;
            });

            return Boolean.TRUE.equals(captured);

        } catch (Exception exception) {

            LoggerUtils.error(
                    "IMS error-response capture failed: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    public static boolean verifyImsRequestNotInvoked(
            Duration observationDuration) {

        LoggerUtils.info(
                "Validating IMS fetchImsDetails API "
                        + "is not invoked"
                        + " | Observation duration: "
                        + observationDuration.getSeconds()
                        + " seconds"
        );

        WebDriver driver =
                DriverFactory.getDriver();

        if (driver == null) {

            LoggerUtils.error(
                    "WebDriver is unavailable for "
                            + "IMS negative network validation"
            );

            return false;
        }

        long observationEndTime =
                System.currentTimeMillis()
                        + observationDuration.toMillis();

        try {
            while (System.currentTimeMillis()
                    < observationEndTime) {

                /*
                 * Reading performance logs clears the entries
                 * already returned by the browser.
                 */
                for (LogEntry logEntry
                        : driver.manage()
                                .logs()
                                .get(
                                        LogType.PERFORMANCE
                                )) {

                    if (isFetchImsDetailsRequest(
                            logEntry)) {

                        LoggerUtils.error(
                                "Unexpected IMS fetchImsDetails "
                                        + "API request was detected "
                                        + "after authentication failure"
                        );

                        return false;
                    }
                }

                /*
                 * Avoid continuously polling the browser.
                 */
                Thread.sleep(500);
            }

            /*
             * Perform one final read so a request triggered
             * near the end of the observation window is
             * not missed.
             */
            for (LogEntry logEntry
                    : driver.manage()
                            .logs()
                            .get(
                                    LogType.PERFORMANCE
                            )) {

                if (isFetchImsDetailsRequest(
                        logEntry)) {

                    LoggerUtils.error(
                            "Unexpected IMS fetchImsDetails "
                                    + "API request was detected "
                                    + "at the end of the "
                                    + "observation window"
                    );

                    return false;
                }
            }

            LoggerUtils.info(
                    "IMS negative network validation passed"
                            + " | fetchImsDetails invoked: false"
            );

            return true;

        } catch (InterruptedException exception) {

            Thread.currentThread()
                    .interrupt();

            LoggerUtils.error(
                    "IMS negative network validation "
                            + "was interrupted"
            );

            return false;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "IMS negative network validation failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    private static boolean isFetchImsDetailsRequest(
            LogEntry logEntry) {

        try {
            JsonNode root =
                    OBJECT_MAPPER.readTree(
                            logEntry.getMessage()
                    );

            JsonNode message =
                    root.path("message");

            String eventName =
                    message.path("method")
                            .asText();

            /*
             * Validate only outgoing request events.
             * Do not treat response events as separate calls.
             */
            if (!"Network.requestWillBeSent"
                    .equals(eventName)) {

                return false;
            }

            JsonNode request =
                    message.path("params")
                            .path("request");

            String requestUrl =
                    request.path("url")
                            .asText();

            String requestMethod =
                    request.path("method")
                            .asText();

            boolean endpointMatches =
                    requestUrl != null
                            && requestUrl.contains(
                                    IMS_ENDPOINT
                            );

            if (endpointMatches) {

                LoggerUtils.info(
                        "IMS endpoint network event detected"
                                + " | Request method: "
                                + requestMethod
                                + " | POST method: "
                                + "POST".equalsIgnoreCase(
                                        requestMethod
                                )
                );
            }

            return endpointMatches;

        } catch (Exception exception) {

            /*
             * Performance logs contain many unrelated events.
             * An unrelated malformed event should not fail
             * the scenario.
             */
            return false;
        }
    }
    public static boolean captureIms500RequestAndResponse() {
        LoggerUtils.info(
                "Waiting for real IMS fetchImsDetails "
                        + "HTTP 500 response"
        );

        WebDriver driver =
                DriverFactory.getDriver();

        if (!(driver instanceof ChromiumDriver)) {
            LoggerUtils.error(
                    "IMS network capture requires "
                            + "a Chromium-based driver"
            );
            return false;
        }

        ChromiumDriver chromiumDriver =
                (ChromiumDriver) driver;

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(30)
        );

        try {
            Boolean captured = wait.until(currentDriver -> {
                for (LogEntry logEntry
                        : currentDriver.manage()
                                .logs()
                                .get(LogType.PERFORMANCE)) {

                    try {
                        JsonNode root =
                                OBJECT_MAPPER.readTree(
                                        logEntry.getMessage()
                                );

                        JsonNode message =
                                root.path("message");

                        String eventMethod =
                                message.path("method")
                                        .asText();

                        JsonNode params =
                                message.path("params");

                        if ("Network.requestWillBeSent"
                                .equals(eventMethod)) {

                            captureRequest(params);

                        } else if ("Network.responseReceived"
                                .equals(eventMethod)) {

                            captureResponseMetadata(params);
                        }

                    } catch (Exception ignored) {
                        // Ignore unrelated browser events.
                    }
                }

                String requestId =
                        ImsNetworkContext.getRequestId();

                Integer responseStatus =
                        ImsNetworkContext
                                .getResponseStatus();

                if (requestId == null
                        || responseStatus == null) {

                    return null;
                }

                /*
                 * This method is specifically for the
                 * documented IMS HTTP 500 response.
                 */
                if (responseStatus != 500) {
                    LoggerUtils.error(
                            "IMS response captured with "
                                    + "unexpected HTTP status: "
                                    + responseStatus
                    );

                    return false;
                }

                String responseBody =
                        getResponseBody(
                                chromiumDriver,
                                requestId
                        );

                if (responseBody == null
                        || responseBody.isBlank()) {

                    /*
                     * Response body may not be ready yet.
                     * Let WebDriverWait retry.
                     */
                    return null;
                }

                ImsNetworkContext.setResponseBody(
                        responseBody
                );

                return true;
            });

            LoggerUtils.info(
                    "Real IMS HTTP 500 evidence captured"
                            + " | Method: "
                            + ImsNetworkContext
                                    .getRequestMethod()
                            + " | HTTP status: "
                            + ImsNetworkContext
                                    .getResponseStatus()
                            + " | Request body available: "
                            + isNonBlank(
                                    ImsNetworkContext
                                            .getRequestBody()
                            )
                            + " | Response body available: "
                            + isNonBlank(
                                    ImsNetworkContext
                                            .getResponseBody()
                            )
            );

            return Boolean.TRUE.equals(captured);

        } catch (Exception exception) {
            LoggerUtils.error(
                    "Real IMS HTTP 500 capture failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

}

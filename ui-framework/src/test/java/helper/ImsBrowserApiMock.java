package helper;

import java.util.LinkedHashMap;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import base.DriverFactory;
import utils.LoggerUtils;

public final class ImsBrowserApiMock {

    private static final String IMS_ENDPOINT =
            "/mobility-crm/api/simHistory/fetchImsDetails";

    private ImsBrowserApiMock() {
    }

    public static void configure404Response() {

        configureXhrErrorResponse(
                404,
                "PIN_PUK_404",
                "Invalid IMS resource details",
                "INVALID-DETAIL",
                "__ims404Evidence"
        );

        LoggerUtils.info(
                "IMS fetchImsDetails XHR 404 mock "
                        + "configured successfully"
        );
    }


    @SuppressWarnings("unchecked")
    public static Map<String, Object> getEvidence() {

        WebDriver driver =
                DriverFactory.getDriver();

        Object result =
                ((JavascriptExecutor) driver)
                        .executeScript(
                                "return window.__ims404Evidence || null;"
                        );

        if (result instanceof Map) {

            return (Map<String, Object>) result;
        }

        return new LinkedHashMap<>();
    }

    public static void clear() {

        WebDriver driver =
                DriverFactory.getDriver();

        if (!(driver instanceof JavascriptExecutor)) {
            return;
        }

        try {
            ((JavascriptExecutor) driver)
                    .executeScript(
                            "if (window.__originalImsFetch) {"
                            + " window.fetch = "
                            + "     window.__originalImsFetch;"
                            + "}"

                            + "if (window.__OriginalImsXHR) {"
                            + " window.XMLHttpRequest = "
                            + "     window.__OriginalImsXHR;"
                            + "}"

                            + "delete window.__originalImsFetch;"
                            + "delete window.__OriginalImsXHR;"
                            + "delete window.__ims404Evidence;"
                            + "delete window.__ims500Evidence;"
                    );

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Unable to clear IMS browser mock: "
                            + exception.getMessage()
            );
        }
    }
    public static void configure500Response() {

        configureXhrErrorResponse(
                500,
                "PIN_PUK_500",
                "No response received from IMS "
                        + "for PIN/PUK details",
                "PLATFORM-EXCEPTION",
                "__ims500Evidence"
        );

        LoggerUtils.info(
                "IMS fetchImsDetails XHR 500 mock "
                        + "configured successfully"
        );
    }
    @SuppressWarnings("unchecked")
    public static Map<String, Object> get500Evidence() {

        WebDriver driver =
                DriverFactory.getDriver();

        Object result =
                ((JavascriptExecutor) driver)
                        .executeScript(
                                "return "
                                        + "window.__ims500Evidence "
                                        + "|| null;"
                        );

        if (result instanceof Map) {

            return (Map<String, Object>) result;
        }

        return new LinkedHashMap<>();
    }
    public static boolean is500MockConfigured() {

        WebDriver driver =
                DriverFactory.getDriver();

        if (!(driver instanceof JavascriptExecutor)) {

            return false;
        }

        Object configured =
                ((JavascriptExecutor) driver)
                        .executeScript(
                                "return Boolean("
                                        + "window.__ims500Evidence"
                                        + " && "
                                        + "window.__ims500Evidence.configured"
                                        + " === true"
                                        + ");"
                        );

        return Boolean.TRUE.equals(
                configured
        );
    }
    public void configureImsInternalServerErrorResponse() {

        LoggerUtils.info(
                "Configuring IMS HTTP 500 "
                        + "internal server error response"
        );

        ImsBrowserApiMock.configure500Response();

        boolean configured =
                ImsBrowserApiMock.is500MockConfigured();

        LoggerUtils.info(
                "IMS HTTP 500 mock configuration status: "
                        + configured
        );

        if (!configured) {

            throw new IllegalStateException(
                    "IMS HTTP 500 browser mock "
                            + "was not configured successfully"
            );
        }
    }
    private static void configureXhrErrorResponse(
            int responseStatus,
            String statusCode,
            String statusDescription,
            String errorType,
            String evidenceVariable) {

        WebDriver driver =
                DriverFactory.getDriver();

        if (!(driver instanceof JavascriptExecutor)) {

            throw new IllegalStateException(
                    "Current driver does not support "
                            + "JavaScript execution"
            );
        }

        String script =
                "const endpoint = arguments[0];"
                + "const responseStatus = arguments[1];"
                + "const statusCode = arguments[2];"
                + "const statusDescription = arguments[3];"
                + "const errorType = arguments[4];"
                + "const evidenceVariable = arguments[5];"

                /*
                 * Preserve the real XMLHttpRequest once.
                 */
                + "if (!window.__OriginalImsXHR) {"
                + "  window.__OriginalImsXHR = "
                + "      window.XMLHttpRequest;"
                + "}"

                + "const OriginalXHR = "
                + "    window.__OriginalImsXHR;"

                /*
                 * Create evidence before overriding XHR.
                 */
                + "window[evidenceVariable] = {"
                + "  configured: true,"
                + "  openMatched: false,"
                + "  intercepted: false,"
                + "  requestCount: 0,"
                + "  transport: null,"
                + "  method: null,"
                + "  url: null,"
                + "  requestBody: null,"
                + "  responseStatus: null,"
                + "  responseBody: null"
                + "};"

                + "window.XMLHttpRequest = function() {"

                + "  const xhr = new OriginalXHR();"
                + "  let requestMethod = null;"
                + "  let requestUrl = null;"
                + "  let isImsRequest = false;"

                + "  const originalOpen = xhr.open;"
                + "  const originalSend = xhr.send;"

				+ "  xhr.open = function(method, url) {"
				+ "    requestMethod = method;"
				+ "    requestUrl = String(url || '');"
				+ "    isImsRequest = "
				+ "        requestUrl.includes(endpoint);"
				+ "    if (isImsRequest) {"
				+ "      window[evidenceVariable].openMatched = true;"
				+ "      window[evidenceVariable].method = method;"
				+ "      window[evidenceVariable].url = requestUrl;"
				+ "    }"
				+ "    return originalOpen.apply("
				+ "        xhr,"
				+ "        arguments"
				+ "    );"
				+ "  };"

                + "  xhr.send = function(body) {"

                + "    if (!isImsRequest) {"
                + "      return originalSend.call(xhr, body);"
                + "    }"

                + "    const responsePayload = {"
                + "      status: 'FAILURE',"
                + "      statusCode: statusCode,"
                + "      statusDesc: statusDescription,"
                + "      errorType: errorType,"
                + "      correlationId: "
                + "          'AUTOMATION-' + responseStatus,"
                + "      path: "
                + "          '/mobility-crm/api/simHistory/"
                + "fetchImsDetails'"
                + "    };"

                + "    const evidence = "
                + "        window[evidenceVariable];"

                + "    evidence.configured = true;"
                + "    evidence.intercepted = true;"
                + "    evidence.requestCount += 1;"
                + "    evidence.transport = 'xhr';"
                + "    evidence.method = requestMethod;"
                + "    evidence.url = requestUrl;"
                + "    evidence.requestBody = body;"
                + "    evidence.responseStatus = "
                + "        responseStatus;"
                + "    evidence.responseBody = "
                + "        JSON.stringify(responsePayload);"

                + "    Object.defineProperty("
                + "        xhr,"
                + "        'readyState',"
                + "        {"
                + "          configurable: true,"
                + "          get: function() { return 4; }"
                + "        }"
                + "    );"

                + "    Object.defineProperty("
                + "        xhr,"
                + "        'status',"
                + "        {"
                + "          configurable: true,"
                + "          get: function() {"
                + "            return responseStatus;"
                + "          }"
                + "        }"
                + "    );"

                + "    Object.defineProperty("
                + "        xhr,"
                + "        'statusText',"
                + "        {"
                + "          configurable: true,"
                + "          get: function() {"
                + "            return responseStatus === 500"
                + "              ? 'Internal Server Error'"
                + "              : 'Not Found';"
                + "          }"
                + "        }"
                + "    );"

                + "    Object.defineProperty("
                + "        xhr,"
                + "        'responseText',"
                + "        {"
                + "          configurable: true,"
                + "          get: function() {"
                + "            return evidence.responseBody;"
                + "          }"
                + "        }"
                + "    );"

                + "    Object.defineProperty("
                + "        xhr,"
                + "        'response',"
                + "        {"
                + "          configurable: true,"
                + "          get: function() {"
                + "            return xhr.responseType === 'json'"
                + "              ? JSON.parse("
                + "                  evidence.responseBody"
                + "                )"
                + "              : evidence.responseBody;"
                + "          }"
                + "        }"
                + "    );"

                + "    setTimeout(function() {"

                + "      if (typeof xhr.onreadystatechange "
                + "          === 'function') {"
                + "        xhr.onreadystatechange("
                + "          new Event('readystatechange')"
                + "        );"
                + "      }"

                + "      xhr.dispatchEvent("
                + "        new Event('readystatechange')"
                + "      );"

                + "      if (typeof xhr.onload === "
                + "          'function') {"
                + "        xhr.onload("
                + "          new Event('load')"
                + "        );"
                + "      }"

                + "      xhr.dispatchEvent("
                + "        new Event('load')"
                + "      );"

                + "      if (typeof xhr.onloadend === "
                + "          'function') {"
                + "        xhr.onloadend("
                + "          new Event('loadend')"
                + "        );"
                + "      }"

                + "      xhr.dispatchEvent("
                + "        new Event('loadend')"
                + "      );"

                + "    }, 100);"

                + "    return;"
                + "  };"

                + "  return xhr;"
                + "};"

                + "window.XMLHttpRequest.prototype = "
                + "    OriginalXHR.prototype;"

                + "return Boolean("
                + "    window[evidenceVariable]"
                + "    && window[evidenceVariable].configured"
                + ");";

        Object configured =
                ((JavascriptExecutor) driver)
                        .executeScript(
                                script,
                                "/mobility-crm/api/simHistory/"
                                        + "fetchImsDetails",
                                responseStatus,
                                statusCode,
                                statusDescription,
                                errorType,
                                evidenceVariable
                        );

        if (!Boolean.TRUE.equals(configured)) {

            throw new IllegalStateException(
                    "IMS XHR error mock could not be configured"
                            + " | HTTP status: "
                            + responseStatus
            );
        }
    }


}

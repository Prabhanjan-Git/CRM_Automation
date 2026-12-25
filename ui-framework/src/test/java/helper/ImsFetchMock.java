package helper;

import java.util.LinkedHashMap;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import base.DriverFactory;
import utils.LoggerUtils;

public final class ImsFetchMock {

    private static final String IMS_ENDPOINT =
            "/mobility-crm/api/simHistory/fetchImsDetails";

    private ImsFetchMock() {
    }

    public static void configure404Response() {

        WebDriver driver =
                DriverFactory.getDriver();

        if (driver == null) {

            throw new IllegalStateException(
                    "WebDriver is unavailable while configuring "
                            + "the IMS 404 response"
            );
        }

        if (!(driver instanceof JavascriptExecutor)) {

            throw new IllegalStateException(
                    "Current WebDriver does not support "
                            + "JavaScript execution"
            );
        }

        String script =
                "const endpoint = arguments[0];"

                + "if (!window.__originalImsFetch) {"
                + "  window.__originalImsFetch = window.fetch.bind(window);"
                + "}"

                + "window.__ims404Evidence = {"
                + "  configured: true,"
                + "  intercepted: false,"
                + "  method: null,"
                + "  url: null,"
                + "  requestBody: null,"
                + "  responseStatus: null"
                + "};"

                + "window.fetch = async function(input, init) {"

                + "  const requestUrl = "
                + "      typeof input === 'string' "
                + "      ? input "
                + "      : input.url;"

                + "  if (requestUrl.includes(endpoint)) {"

                + "    const method = "
                + "        init && init.method "
                + "        ? init.method "
                + "        : 'GET';"

                + "    const requestBody = "
                + "        init && init.body "
                + "        ? init.body "
                + "        : null;"

                + "    window.__ims404Evidence = {"
                + "      configured: true,"
                + "      intercepted: true,"
                + "      method: method,"
                + "      url: requestUrl,"
                + "      requestBody: requestBody,"
                + "      responseStatus: 404"
                + "    };"

                + "    const responseBody = {"
                + "      status: 'FAILURE',"
                + "      statusCode: 'PIN_PUK_404',"
                + "      statusDesc: 'Invalid IMS resource details',"
                + "      correlationId: 'AUTOMATION-404',"
                + "      data: null"
                + "    };"

                + "    return new Response("
                + "      JSON.stringify(responseBody),"
                + "      {"
                + "        status: 404,"
                + "        statusText: 'Not Found',"
                + "        headers: {"
                + "          'Content-Type': 'application/json'"
                + "        }"
                + "      }"
                + "    );"
                + "  }"

                + "  return window.__originalImsFetch(input, init);"
                + "};"

                + "return window.__ims404Evidence.configured;";

        Object configured =
                ((JavascriptExecutor) driver)
                        .executeScript(
                                script,
                                IMS_ENDPOINT
                        );

        boolean mockConfigured =
                Boolean.TRUE.equals(configured);

        if (!mockConfigured) {

            throw new IllegalStateException(
                    "IMS fetch 404 mock could not be configured"
            );
        }

        LoggerUtils.info(
                "IMS fetchImsDetails JavaScript 404 mock configured"
        );
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Object> getEvidence() {

        WebDriver driver =
                DriverFactory.getDriver();

        if (!(driver instanceof JavascriptExecutor)) {

            throw new IllegalStateException(
                    "Current WebDriver does not support "
                            + "JavaScript execution"
            );
        }

        Object result =
                ((JavascriptExecutor) driver)
                        .executeScript(
                                "return window.__ims404Evidence || null;"
                        );

        if (!(result instanceof Map)) {
            return new LinkedHashMap<>();
        }

        return (Map<String, Object>) result;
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
                            + "  window.fetch = "
                            + "      window.__originalImsFetch;"
                            + "}"
                            + "delete window.__originalImsFetch;"
                            + "delete window.__ims404Evidence;"
                    );

            LoggerUtils.info(
                    "IMS fetchImsDetails JavaScript mock cleared"
            );

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Unable to clear IMS fetch mock: "
                            + exception.getMessage()
            );
        }
    }
}

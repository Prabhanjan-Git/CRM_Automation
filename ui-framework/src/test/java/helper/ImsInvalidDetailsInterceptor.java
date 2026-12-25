package helper;

import static org.openqa.selenium.remote.http.HttpMethod.POST;

import java.nio.charset.StandardCharsets;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.devtools.NetworkInterceptor;
import org.openqa.selenium.remote.http.Contents;
import org.openqa.selenium.remote.http.Filter;
import org.openqa.selenium.remote.http.HttpRequest;
import org.openqa.selenium.remote.http.HttpResponse;

import base.DriverFactory;
import core.ImsNetworkStubContext;
import utils.LoggerUtils;

public final class ImsInvalidDetailsInterceptor {

    private static final String IMS_ENDPOINT =
            "/mobility-crm/api/simHistory/fetchImsDetails";

    private ImsInvalidDetailsInterceptor() {
    }

    public static void configure404Response() {

        WebDriver driver =
                DriverFactory.getDriver();

        if (driver == null) {

            throw new IllegalStateException(
                    "WebDriver is unavailable while configuring "
                            + "the IMS invalid-detail stub"
            );
        }

        Filter filter = next -> request -> {

            if (isFetchImsDetailsRequest(request)) {

                String requestBody =
                        readRequestBody(request);

                ImsNetworkStubContext
                        .markRequestIntercepted(
                                requestBody
                        );

                LoggerUtils.info(
                        "IMS fetchImsDetails request intercepted"
                                + " | Method: "
                                + request.getMethod()
                                + " | Request body available: "
                                + !requestBody.isBlank()
                );

                String mockedResponse =
                        "{"
                        + "\"status\":\"FAILURE\","
                        + "\"statusCode\":\"PIN_PUK_404\","
                        + "\"statusDesc\":\"Invalid IMS resource details\","
                        + "\"correlationId\":\"AUTOMATION-404\","
                        + "\"data\":null"
                        + "}";

                return new HttpResponse()
                        .setStatus(404)
                        .addHeader(
                                "Content-Type",
                                "application/json"
                        )
                        .setContent(
                                Contents.utf8String(
                                        mockedResponse
                                )
                        );
            }

            return next.execute(request);
        };

        NetworkInterceptor interceptor =
                new NetworkInterceptor(
                        driver,
                        filter
                );

        ImsNetworkStubContext.setInterceptor(
                interceptor
        );

        LoggerUtils.info(
                "IMS fetchImsDetails 404 stub configured"
        );
    }

    private static boolean isFetchImsDetailsRequest(
            HttpRequest request) {

        return POST == request.getMethod()
                && request.getUri() != null
                && request.getUri()
                        .contains(IMS_ENDPOINT);
    }

    private static String readRequestBody(
            HttpRequest request) {

        try {
            byte[] content =
                    Contents.bytes(
                            request.getContent()
                    );

            return new String(
                    content,
                    StandardCharsets.UTF_8
            );

        } catch (Exception exception) {

            LoggerUtils.info(
                    "Unable to read intercepted IMS request body"
            );

            return "";
        }
    }
}

package clients;

import java.io.InputStream;
import java.time.Instant;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import config.ConfigManager;
import core.AuthTokenManager;
import core.GetResourceContext;
import core.ResponseBuilder;
import io.restassured.RestAssured;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utils.LoggerUtils;

public class GetResourceClient {

    private final ObjectMapper objectMapper =
            new ObjectMapper();

    public void getResource(
            String payloadFile,
            String resourceType,
            String resourceValue) {

        validateInput(
                payloadFile,
                resourceType,
                resourceValue
        );

        String baseUrl =
                ConfigManager.getRequired(
                        "getResourceBaseUrl"
                );

        String endpoint =
                ConfigManager.getRequired(
                        "getResourceEndpoint"
                );

        boolean relaxedSsl =
                ConfigManager.getBoolean(
                        "getResourceRelaxedSsl",
                        false
                );

        String accessToken =
                AuthTokenManager.getAccessToken();

        String transactionId =
                generateTransactionId();

        GetResourceContext.setTransactionId(
                transactionId
        );

        GetResourceContext.setResourceType(
                resourceType
        );

        GetResourceContext.setResourceValue(
                resourceValue
        );

        Map<String, Object> requestBody =
                loadPayload(payloadFile);

        requestBody.put(
                "transactionId",
                transactionId
        );

        requestBody.put(
                "@type",
                resourceType
        );

        requestBody.put(
                "resourceValue",
                resourceValue
        );

        RestAssuredConfig configuration =
                RestAssured.config();

        if (relaxedSsl) {

            configuration = configuration.sslConfig(
                    SSLConfig.sslConfig()
                            .relaxedHTTPSValidation()
            );
        }

        LoggerUtils.info(
                "Invoking IMS GetResource API"
                        + " | Type: "
                        + resourceType
                        + " | Transaction generated: true"
                        + " | OAuth token available: "
                        + (accessToken != null
                        && !accessToken.isBlank())
        );

        Response response;

        try {
            response = RestAssured
                    .given()
                    .config(configuration)
                    .baseUri(baseUrl)
                    .contentType(ContentType.JSON)
                    .accept(ContentType.JSON)
                    .header(
                            "Authorization",
                            "Bearer " + accessToken
                    )
                    .body(requestBody)
                    .when()
                    .post(endpoint)
                    .then()
                    .extract()
                    .response();

        } catch (Exception exception) {

            LoggerUtils.error(
                    "GetResource API invocation failed: "
                            + exception.getMessage()
            );

            throw new IllegalStateException(
                    "GetResource API invocation failed",
                    exception
            );
        }

        ResponseBuilder.setResponse(response);

        LoggerUtils.info(
                "GetResource API completed"
                        + " | Status: "
                        + response.getStatusCode()
                        + " | Time: "
                        + response.getTime()
                        + " ms"
        );
    }

    private Map<String, Object> loadPayload(
            String payloadFile) {

        String resourcePath =
                "payloads/" + payloadFile;

        try (InputStream inputStream =
                Thread.currentThread()
                        .getContextClassLoader()
                        .getResourceAsStream(
                                resourcePath
                        )) {

            if (inputStream == null) {

                throw new IllegalArgumentException(
                        "Payload file was not found: "
                                + resourcePath
                );
            }

            return objectMapper.readValue(
                    inputStream,
                    new TypeReference<
                            Map<String, Object>>() {
                    }
            );

        } catch (Exception exception) {

            throw new IllegalStateException(
                    "Unable to load GetResource payload: "
                            + payloadFile,
                    exception
            );
        }
    }

    private String generateTransactionId() {

        return "AUT"
                + Instant.now()
                        .toEpochMilli();
    }

    private void validateInput(
            String payloadFile,
            String resourceType,
            String resourceValue) {

        if (payloadFile == null
                || payloadFile.isBlank()) {

            throw new IllegalArgumentException(
                    "Payload file cannot be blank"
            );
        }

        if (resourceType == null
                || resourceType.isBlank()) {

            throw new IllegalArgumentException(
                    "Resource type cannot be blank"
            );
        }

        if (resourceValue == null
                || resourceValue.isBlank()) {

            throw new IllegalArgumentException(
                    "Resource value cannot be blank"
            );
        }
    }
}

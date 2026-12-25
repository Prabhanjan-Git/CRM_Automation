package clients;

import config.ConfigManager;
import core.RequestBuilder;
import core.ResponseBuilder;
import io.restassured.response.Response;
import utils.FileUtils;
import utils.LoggerUtils;
import utils.TestDataFactory;

public class CreateCustomerOnboardingClient {

    private static final ThreadLocal<String>
            LAST_REQUEST =
            new ThreadLocal<>();

    public void createCustomerOnboarding(
            String payloadFile) {

        String requestBody =
                preparePayload(payloadFile);

        RequestBuilder.initRequest(
                ConfigManager.getRequired(
                        "createCustomerOnboardingBaseUrl"
                ),
                ConfigManager.getRequired(
                        "createCustomerOnboardingServiceName"
                ),
                null,
                ConfigManager.getRequired(
                        "createCustomerOnboardingChannelId"
                ),
                ConfigManager.getRequired(
                        "createCustomerOnboardingCircleId"
                )
        );

        execute(requestBody);
    }

    private String preparePayload(
            String payloadFile) {

        String requestBody =
                FileUtils.readFile(
                        "payloads/"
                                + payloadFile
                );

        String email =
                TestDataFactory.getEmail();

        String msisdn =
                TestDataFactory.getMSISDN();

        String alternateMobile =
                TestDataFactory.getMSISDN();

        String iccid =
                TestDataFactory.getICCID();

        String cafNumber =
                TestDataFactory.getCAFNumber();

        String correlationId =
                "23_"
                        + java.time.LocalDate.now()
                                .format(java.time.format.DateTimeFormatter.ofPattern("ddMMyy"))
                        + "_CREATECSTMRACCT_"
                        + System.currentTimeMillis();

        String externalReferenceId =
                "12_"
                        + java.time.LocalDate.now()
                                .format(java.time.format.DateTimeFormatter.ofPattern("yyMMdd"))
                        + "_CREATECSTMRACCT_"
                        + TestDataFactory.generateNumeric(10);
        requestBody =
                requestBody.replace(
                        "${EMAIL_ID}",
                        email
                );

        requestBody =
                requestBody.replace(
                        "${MSISDN}",
                        msisdn
                );

        requestBody =
                requestBody.replace(
                        "${ALT_MOBILE}",
                        alternateMobile
                );

        requestBody =
                requestBody.replace(
                        "${ICCID}",
                        iccid
                );

        requestBody =
                requestBody.replace(
                        "${CAF_NUMBER}",
                        cafNumber
                );

        requestBody =
                requestBody.replace(
                        "${CORRELATION_ID}",
                        correlationId
                );

        requestBody =
                requestBody.replace(
                        "${EXTERNAL_REFERENCE_ID}",
                        externalReferenceId
                );

        LoggerUtils.info(
                "Generated Email : "
                        + email
        );

        LoggerUtils.info(
                "Generated MSISDN : "
                        + msisdn
        );

        LoggerUtils.info(
                "Generated ICCID : "
                        + iccid
        );

        LoggerUtils.info(
                "Generated CAF : "
                        + cafNumber
        );

        return requestBody;
    }

    private void execute(
            String requestBody) {

        String endpoint =
                ConfigManager.getRequired(
                        "createCustomerOnboardingEndpoint"
                );
        
        
        LoggerUtils.info("======Endpoints=======" + endpoint);

        LAST_REQUEST.set(requestBody);

        LoggerUtils.info(
                "========== CUSTOMER ONBOARDING REQUEST =========="
        );

        System.out.print(
                requestBody
        );

        Response response =
                RequestBuilder.getRequest()
                        .body(requestBody)
                        .when()
                        .post(endpoint)
                        .then()
                        .extract()
                        .response();

        ResponseBuilder.setResponse(
                response
        );

        LoggerUtils.info(
                "========== CUSTOMER ONBOARDING RESPONSE =========="
        );

        System.out.print(
                response.asPrettyString()
        );
    }

    public static void reset() {

        LAST_REQUEST.remove();
    }
}

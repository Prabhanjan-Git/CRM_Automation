package core;

import config.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.config.HeaderConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;
import io.restassured.specification.RequestSpecification;
import utils.LoggerUtils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public final class RequestBuilder {

	private static final ThreadLocal<RequestSpecification> REQUEST = new ThreadLocal<>();

	private static final ThreadLocal<String> CORRELATION_ID = new ThreadLocal<>();

	private static final ThreadLocal<String> EXTERNAL_REFERENCE_ID = new ThreadLocal<>();

	private RequestBuilder() {
	}

	/*
	 * Existing createUser code can continue using this method.
	 */
	public static void initRequest() {

//		initRequest(ConfigManager.getRequired("umBaseUrl"), "createUser", "createUser",
//				ConfigManager.getRequired("channelId"), null);

		initRequest2(ConfigManager.getRequired("umBaseUrl"), "createUser",
				ConfigManager.getRequired("createUserExternalReferenceCode"),
				ConfigManager.getRequired("createUserChannelId"), null);

	}

	/*
	 * Generic method for createCustomer and all future APIs.
	 */
//	public static void initRequest(String baseUrl, String serviceName, String externalRefId, String channelId, String circleId) {
//
//		validateRequired(baseUrl, "baseUrl");
//		validateRequired(serviceName, "serviceName");
//		validateRequired(channelId, "channelId");
//
//		String token = AuthTokenManager.getAccessToken();
//
//		String correlationId = generateCorrelationId();
//
//		String externalReferenceId = generateExternalReferenceId(externalRefId);
//
//		CORRELATION_ID.set(correlationId);
//
//		EXTERNAL_REFERENCE_ID.set(externalReferenceId);
//
//		RestAssuredConfig configuration = RestAssured.config()
//				.headerConfig(HeaderConfig.headerConfig().overwriteHeadersWithName("Authorization", "Content-Type",
//						"Accept", "X-Correlation-ID", "X-Service-Name", "X-Channel-ID", "X-Circle-ID",
//						"X-External-Reference-ID"));
//
//		if (ConfigManager.getBoolean("relaxedSsl", false)) {
//
//			configuration = configuration.sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation());
//		}
//
//		RequestSpecification requestSpecification = RestAssured.given().baseUri(baseUrl).config(configuration)
//				.header("Content-Type", "application/json").header("Accept", "application/json")
//				.header("Authorization", "Bearer " + token).header("X-Service-Name", serviceName)
//				.header("X-Channel-ID", channelId).header("X-Correlation-ID", correlationId)
//				.header("Authorization", token.startsWith("Bearer ") ? token : "Bearer " + token)
//				.header("X-External-Reference-ID", externalReferenceId);
//
//		if (circleId != null && !circleId.trim().isEmpty()) {
//
//			requestSpecification.header("X-Circle-ID", circleId.trim());
//		}
//
//		REQUEST.set(requestSpecification);
//	}
	
	public static void initRequest2(
	        String baseUrl,
	        String serviceName,
	        String externalReferenceCode,
	        String channelId,
	        String circleId) {

	    validateRequired(baseUrl, "baseUrl");
	    validateRequired(serviceName, "serviceName");
	    validateRequired(channelId, "channelId");

	    String token = AuthTokenManager.getAccessToken();
	    String correlationId = generateCorrelationId();

	    CORRELATION_ID.set(correlationId);

	    RestAssuredConfig configuration =
	            RestAssured.config()
	                    .headerConfig(
	                            HeaderConfig.headerConfig()
	                                    .overwriteHeadersWithName(
	                                            "Authorization",
	                                            "Content-Type",
	                                            "Accept",
	                                            "X-Correlation-ID",
	                                            "X-Service-Name",
	                                            "X-Channel-ID",
	                                            "X-Circle-ID",
	                                            "X-External-Reference-ID"
	                                    )
	                    );

	    if (ConfigManager.getBoolean("relaxedSsl", false)) {
	        configuration = configuration.sslConfig(
	                SSLConfig.sslConfig()
	                        .relaxedHTTPSValidation()
	        );
	    }

	    RequestSpecification requestSpecification =
	            RestAssured.given()
	                    .baseUri(baseUrl.trim())
	                    .config(configuration)
	                    .header("Content-Type", "application/json")
	                    .header("Accept", "application/json")
	                    .header(
	                            "Authorization",
	                            token.startsWith("Bearer ")
	                                    ? token
	                                    : "Bearer " + token
	                    )
	                    .header(
	                            "X-Service-Name",
	                            serviceName.trim()
	                    )
	                    .header(
	                            "X-Channel-ID",
	                            channelId.trim()
	                    )
	                    .header(
	                            "X-Correlation-ID",
	                            correlationId
	                    );

	    if (circleId != null && !circleId.trim().isEmpty()) {
	        requestSpecification.header(
	                "X-Circle-ID",
	                circleId.trim()
	        );
	    }

	    /*
	     * Add X-External-Reference-ID only for APIs that require it.
	     */
	    if (externalReferenceCode != null
	            && !externalReferenceCode.trim().isEmpty()) {

	        String externalReferenceId =
	                generateExternalReferenceId(
	                        externalReferenceCode.trim()
	                );

	        EXTERNAL_REFERENCE_ID.set(externalReferenceId);

	        requestSpecification.header(
	                "X-External-Reference-ID",
	                externalReferenceId
	        );

	        LoggerUtils.info(
	                "X-External-Reference-ID added: "
	                        + externalReferenceId
	        );

	    } else {

	        EXTERNAL_REFERENCE_ID.remove();

	        LoggerUtils.info(
	                "X-External-Reference-ID omitted for service: "
	                        + serviceName
	        );
	    }

	    REQUEST.set(requestSpecification);
	}
	
	
	
	/**
	 * Initializes the request parameters required for API execution.
	 *
	 * @param baseUrl The base URL of the target service endpoint.
	 * @param serviceName The name of the service/API being invoked.
	 * @param externalReferenceCode A unique reference code used to identify the request transaction.
	 * @param channelId The channel identifier from which the request is initiated
	 *                  (e.g., WEB, MOBILE, IVR).
	 * @param circleId The circle/region identifier used for request routing and validation.
	 */
	public static void initRequest(String baseUrl,
	                               String serviceName,
	                               String externalReferenceCode,
	                               String channelId,
	                               String circleId) {


		String token = AuthTokenManager.getAccessToken();

		String correlationId = generateCorrelationId();

		CORRELATION_ID.set(correlationId);

		RequestSpecification requestSpecification = RestAssured.given().baseUri(baseUrl).config(RestAssured.config()
				.sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation())
				.headerConfig(HeaderConfig.headerConfig().overwriteHeadersWithName("Authorization", "Content-Type",
						"Accept", "X-Correlation-ID", "X-Service-Name", "X-Channel-ID", "X-Circle-ID")))
				.header("Content-Type", "application/json").header("Accept", "application/json")
				.header("Authorization", token.startsWith("Bearer ") ? token : "Bearer " + token)
				.header("X-Service-Name", serviceName.trim()).header("X-Channel-ID", channelId.trim())
				.header("X-Correlation-ID", correlationId);

		if (circleId != null && !circleId.trim().isEmpty()) {

			requestSpecification.header("X-Circle-ID", circleId.trim());
		}

		/*
		 * createCustomer requires this header. createBillingAccount does not send it.
		 */
//		if (externalReferenceCode != null && !externalReferenceCode.trim().isEmpty()) {
//
//			String externalReferenceId = generateExternalReferenceId(externalReferenceCode);
//
//			EXTERNAL_REFERENCE_ID.set(externalReferenceId);
//
//			requestSpecification.header("X-External-Reference-ID", externalReferenceId);
//
//		} else {
//
//			EXTERNAL_REFERENCE_ID.remove();
//
//			LoggerUtils.info("X-External-Reference-ID not sent for service: " + serviceName);
//		}

		REQUEST.set(requestSpecification);
	}

	private static String generateCorrelationId() {

		String prefix = ConfigManager.get("correlationPrefix");

		if (prefix == null || prefix.trim().isEmpty()) {
			prefix = "23";
		}

		String date = LocalDate.now().format(DateTimeFormatter.ofPattern("ddMMyy"));

		long uniqueValue = System.currentTimeMillis();

		return prefix + "-" + date + "-COID-" + (uniqueValue / 10) % 1_000_000_0000L;
	}

	private static String generateExternalReferenceId(String extRefId) {

		String prefix = ConfigManager.get("externalReferencePrefix");

		if (prefix == null || prefix.trim().isEmpty()) {
			prefix = "12";
		}

		String normalizeExtRefId = extRefId.replaceAll("[^a-zA-Z0-9]", "").toUpperCase();

		long millis = System.currentTimeMillis();

		return prefix + "-" + LocalDate.now().format(DateTimeFormatter.ofPattern("ddMMyy")) + "-" + normalizeExtRefId
				+ "-" + (millis / 10) % 1_000_000_0000L;
	}

	public static RequestSpecification getRequest() {

		RequestSpecification currentRequest = REQUEST.get();

		if (currentRequest == null) {
			throw new IllegalStateException("Request has not been initialized");
		}

		return currentRequest;
	}

	public static void replaceHeader(String headerName, String headerValue) {

		validateRequired(headerName, "headerName");

		if (headerValue == null) {
			throw new IllegalArgumentException("Header value cannot be null: " + headerName);
		}

		RequestSpecification currentRequest = getRequest();

		currentRequest.header(headerName, headerValue);

		REQUEST.set(currentRequest);
	}

	public static String getCorrelationId() {
		return CORRELATION_ID.get();
	}

	public static String getExternalReferenceId() {

		String externalReferenceId = EXTERNAL_REFERENCE_ID.get();

		return externalReferenceId == null ? "Not sent" : externalReferenceId;
	}

	public static void reset() {

		REQUEST.remove();
		CORRELATION_ID.remove();
		EXTERNAL_REFERENCE_ID.remove();
	}

	private static void validateRequired(String value, String fieldName) {

		if (value == null || value.trim().isEmpty()) {

			throw new IllegalArgumentException(fieldName + " cannot be null or empty");
		}
	}
}

package clients;

import config.ConfigManager;
import core.RequestBuilder;
import core.ResponseBuilder;
import core.ScenarioContext;
import io.restassured.response.Response;
import utils.FileUtils;
import utils.HexUtils;
import utils.JsonUtils;
import utils.LoggerUtils;
import utils.PayloadUtils;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;

public class BillingAccountClient {

	private static final SecureRandom RANDOM = new SecureRandom();

	private static final ThreadLocal<String> LAST_REQUEST = new ThreadLocal<>();

	public void createBillingAccount(String payloadFile) {

		String customerId = ScenarioContext.getRequiredString("custId");

		String contactId = ScenarioContext.getRequiredString("contactId");

		String addressId = ScenarioContext.getRequiredString("addressId");

		String requestBody = preparePayload(payloadFile, customerId);

		RequestBuilder.initRequest(ConfigManager.getRequired("crmGatewayBaseUrl"),
				ConfigManager.getRequired("createBillingAccountServiceName"),
				ConfigManager.getRequired("createBillingAccountExternalReferenceCode"),
				ConfigManager.getRequired("createBillingAccountChannelId"),
				ConfigManager.getRequired("createBillingAccountCircleId"));

		executeCreateBillingAccount(requestBody);
	}

	private String preparePayload(String payloadFile, String customerId) {

		String template = FileUtils.readFile("src/test/resources/payloads/" + payloadFile);

		String uniqueReference = generateNumericValue(10);

		String email = "billing" + generateNumericValue(6) + "@gmail.com";

		String accountName = "Automation Postpaid Account " + generateNumericValue(5);

		String requestId = "REQBA" + generateNumericValue(10);
		

		Map<String, String> values = new HashMap<>();

		values.put("CUST_ID", customerId);

		values.put("ACCOUNT_NAME", accountName);

		values.put("BILLING_REQUEST_ID", requestId);

		values.put("REGISTERED_EMAIL_HEX", HexUtils.encode(email));

		values.put("ALTERNATE_EMAIL_HEX", HexUtils.encode(email));

		values.put("ACCOUNT_EXTERNAL_REF_ID", uniqueReference);
		
		

		String requestBody = PayloadUtils.replace(template, values);

		LoggerUtils.info("Billing payload prepared for customer: " + maskCustomerId(customerId));

		return requestBody;
	}

	private void executeCreateBillingAccount(String requestBody) {

		String endpoint = ConfigManager.getRequired("createBillingAccountEndpoint");

		LAST_REQUEST.set(requestBody);

		LoggerUtils.info("========== CREATE BILLING ACCOUNT REQUEST ==========");

		LoggerUtils.info("Endpoint: " + endpoint);

		LoggerUtils.info("Correlation ID: " + RequestBuilder.getCorrelationId());

		LoggerUtils.info("External Reference ID: " + RequestBuilder.getExternalReferenceId());

		LoggerUtils.info("Billing request body:\n" + JsonUtils.prettify(requestBody));

		attach("Create Billing Account Request", "application/json", JsonUtils.prettify(requestBody), ".json");

		attach("Billing Correlation ID", "text/plain", RequestBuilder.getCorrelationId(), ".txt");

		Response response = RequestBuilder.getRequest().body(requestBody).when().post(endpoint).then().extract()
				.response();

		ResponseBuilder.setResponse(response);

		String responseBody = getResponseBody(response);

		LoggerUtils.info("========== CREATE BILLING ACCOUNT RESPONSE ==========");

		LoggerUtils.info("HTTP status: " + response.getStatusCode());

		LoggerUtils.info("Response time: " + response.getTime() + " ms");

		LoggerUtils.info("Response body:\n" + responseBody);

		attach("Create Billing Account Response", responseIsJson(response) ? "application/json" : "text/plain",
				responseBody, responseIsJson(response) ? ".json" : ".txt");

		attach("Billing HTTP Status", "text/plain", String.valueOf(response.getStatusCode()), ".txt");

		attach("Billing Response Time", "text/plain", response.getTime() + " ms", ".txt");


		if (response.getStatusCode() >= 200
		        && response.getStatusCode() < 300) {

		    saveBillingAccountId(response);
		}
	}



	private void saveBillingAccountId(Response response) {

		if (response.getStatusCode() < 200 || response.getStatusCode() >= 300) {
			return;
		}

		String baIdHex = response.jsonPath().getString(ConfigManager.getRequired("billingAccountIdJsonPath"));

		if (baIdHex == null || baIdHex.isBlank()) {
			throw new IllegalStateException(
					"baId not found in createBillingAccount response:\n" + response.asPrettyString());
		}

		String billingAccId = HexUtils.decode(baIdHex);

		ScenarioContext.put("billingAccId", billingAccId);

		LoggerUtils.info("Captured billingAccId: " + billingAccId);
	}

	private String generateNumericValue(int length) {

		StringBuilder value = new StringBuilder(length);

		for (int index = 0; index < length; index++) {

			value.append(RANDOM.nextInt(10));
		}

		return value.toString();
	}

	private String maskCustomerId(String customerId) {

		if (customerId == null || customerId.length() <= 4) {

			return "****";
		}

		return "********" + customerId.substring(customerId.length() - 4);
	}

	private String getResponseBody(Response response) {

		if (responseIsJson(response)) {
			return response.asPrettyString();
		}

		return response.asString();
	}

	private boolean responseIsJson(Response response) {

		String contentType = response.getContentType();

		return contentType != null && contentType.toLowerCase().contains("json");
	}

	private void attach(String name, String contentType, String content, String extension) {

		String safeContent = content == null ? "null" : content;

		
	}

	public static String getLastRequest() {
		return LAST_REQUEST.get();
	}

	public static void reset() {
		LAST_REQUEST.remove();
	}
}

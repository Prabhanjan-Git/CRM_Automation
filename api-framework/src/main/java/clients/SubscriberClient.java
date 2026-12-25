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

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.poi.ss.formula.functions.Replace;

public class SubscriberClient {

	private static final SecureRandom RANDOM = new SecureRandom();

	private static final ThreadLocal<String> LAST_REQUEST = new ThreadLocal<>();

	public void addSubscriber(String payloadFile, String custType, String treatmentClass, String priorityClass) {
		

		
		
		String requestBody = preparePayload(payloadFile, custType, treatmentClass, priorityClass);

		RequestBuilder.initRequest(ConfigManager.getRequired("addSubscriberBaseUrl"),
				ConfigManager.getRequired("addSubscriberServiceName"),
				ConfigManager.getRequired("addSubscriberExternalReferenceCode"),
				ConfigManager.getRequired("addSubscriberChannelId"),
				ConfigManager.getRequired("addSubscriberCircleId"));

		executeAddSubscriber(requestBody);
	}
	/**
	 * Creates a dynamic payload.
	 *
	 * @param payloadFile     String Payload template file name
	 * @param custType        String Customer type
	 * @param treatmentClass  String Treatment class
	 * @param priorityClass   String priorityClass
	 * @return Generated payload
	 * 
	 */
	private String preparePayload(
				String payloadFile, 
				String custType, 
				String treatmentClass,
				String priorityClass
			) {
		
		// add default value for parms with null value 
		custType = (custType == null)? "P" : custType;
		treatmentClass = (treatmentClass == null)? "VIP" : treatmentClass;
		priorityClass = (priorityClass == null)? "HVP" : priorityClass;


		String requestBody = FileUtils.readFile("src/test/resources/payloads/" + payloadFile);

		String custId = ScenarioContext.getRequiredString("custId");

		String billingAccId = ScenarioContext.getRequiredString("billingAccId");
		String contactId = ScenarioContext.getRequiredString("contactId");

		String addressId = ScenarioContext.getRequiredString("addressId");

		String primaryMsisdn = generateMobileNumber();

		String resourceMsisdn = generateMobileNumber();

		String imsi = generateNumericValue(15);

		String simCardNumber = generateNumericValue(19);

		String existingSimNumber = generateNumericValue(20);

		String email = "subscriber" + generateNumericValue(6) + "@gmail.com";

		String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));

		
		requestBody = requestBody
				.replace("${CUSTOMER_ID}", custId)
				.replace("${BILLING_ACCOUNT_ID}", billingAccId)
				.replace("${CONTACT_ID}", contactId).replace("${ADDRESS_ID}", addressId)
				.replace("${ACTIVATION_DATE}", now)
				.replace("${SUBSCRIBER_EXTERNAL_REF}", generateNumericValue(10))
				.replace("${PRIMARY_MSISDN_HEX}", HexUtils.encode(primaryMsisdn))
				.replace("${CAF_NUMBER}", "CAF-MUM-" + generateNumericValue(8)).replace("${CAF_DATE}", now)
				.replace("${ORDER_ID}", generateNumericValue(10))
				.replace("${EXISTING_SIM_HEX}", HexUtils.encode(existingSimNumber))
				.replace("${IMSI_HEX}", HexUtils.encode(imsi))
				.replace("${RESOURCE_MSISDN_HEX}", HexUtils.encode(resourceMsisdn))
				.replace("${SIM_CARD_HEX}", HexUtils.encode(simCardNumber))
				.replace("${SUBSCRIBER_EMAIL_HEX}", HexUtils.encode(email))
				.replace("${NETWORK_PID}", generateNumericValue(6))
				.replace("${TREATMENT_CLASS}", treatmentClass)
				.replace("${PRIORITY_CLASS}", priorityClass)
		        .replace("${SUBSCRIBER_TYPE}", custType);

		validateNoPlaceholders(requestBody);

		ScenarioContext.put("primaryMsisdn", primaryMsisdn);

		return requestBody;
	}

	private void executeAddSubscriber(String requestBody) {

		String endpoint = ConfigManager.getRequired("addSubscriberEndpoint");

		LAST_REQUEST.set(requestBody);

		LoggerUtils.info("========== ADD SUBSCRIBER REQUEST ==========");

		LoggerUtils.info("Endpoint: " + endpoint);

		LoggerUtils.info("Correlation ID: " + RequestBuilder.getCorrelationId());

		LoggerUtils.info("Request body:\n" + JsonUtils.prettify(requestBody));

		attach("Add Subscriber Request", "application/json", JsonUtils.prettify(requestBody), ".json");

		Response response = RequestBuilder.getRequest().body(requestBody).when().post(endpoint).then().extract()
				.response();

		ResponseBuilder.setResponse(response);

		LoggerUtils.info("========== ADD SUBSCRIBER RESPONSE ==========");

		LoggerUtils.info("HTTP status: " + response.getStatusCode());

		LoggerUtils.info("Response time: " + response.getTime() + " ms");

		LoggerUtils.info("Response body:\n" + response.asPrettyString());

		attach("Add Subscriber Response", "application/json", response.asPrettyString(), ".json");
	}

	private String generateMobileNumber() {

		int firstDigit = 6 + RANDOM.nextInt(4);

		return firstDigit + generateNumericValue(9);
	}

	private String generateNumericValue(int length) {

		StringBuilder value = new StringBuilder(length);

		for (int index = 0; index < length; index++) {

			value.append(RANDOM.nextInt(10));
		}

		return value.toString();
	}

	private void validateNoPlaceholders(String requestBody) {

		if (requestBody.matches("(?s).*\\$\\{[^}]+}.*")) {

			throw new IllegalStateException("Subscriber payload contains " + "unresolved placeholders");
		}
	}

	private void attach(String name, String contentType, String content, String extension) {

//		Allure.addAttachment(name, contentType, new ByteArrayInputStream(content.getBytes(StandardCharsets.UTF_8)),
//				extension);
	}

	public static String getLastRequest() {
		return LAST_REQUEST.get();
	}

	public static void reset() {
		LAST_REQUEST.remove();
	}
}

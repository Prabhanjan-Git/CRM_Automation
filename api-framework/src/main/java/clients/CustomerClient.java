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
import utils.TestDataFactory;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CustomerClient {

	private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\$\\{[^}]+}");

	private static final ThreadLocal<String> LAST_REQUEST = new ThreadLocal<>();

	private static final ThreadLocal<String> GENERATED_EMAIL = new ThreadLocal<>();

	private static final ThreadLocal<String> GENERATED_MOBILE = new ThreadLocal<>();

	private static final ThreadLocal<String> GENERATED_DOCUMENT = new ThreadLocal<>();

	/**
	 * Creates a customer using a payload file.
	 *
	 * @param payloadFile payload filename under src/test/resources/payloads
	 */
	public void createCustomer(String payloadFile) {

		String requestBody = preparePayload(payloadFile);

		RequestBuilder.initRequest(ConfigManager.getRequired("crmBaseUrl"),
				ConfigManager.getRequired("createCustomerServiceName"),
				ConfigManager.getRequired("createCustomerExternalReferenceID"),
				ConfigManager.getRequired("createCustomerChannelId"),
				ConfigManager.getRequired("createCustomerCircleId"));

		executeCreateCustomer(requestBody);
	}

	/**
	 * Loads the JSON payload, generates unique test data, converts configured
	 * plain-text values to hexadecimal, and replaces all placeholders.
	 */
	private String preparePayload(String payloadFile) {

		String requestBody = FileUtils.readFile("src/test/resources/payloads/" + payloadFile);

		String unique = UUID.randomUUID().toString().replace("-", "").substring(0, 10);

		String customerFirstName = TestDataFactory.getFirstName();

		String customerLastName = TestDataFactory.getLastName();

		String customerEmail = "customer." + unique + "@gmail.com";

		String personalEmail = "personal." + unique + "@gmail.com";

		String officialEmail = "official." + unique + "@vil.com";

		String primaryMobile = TestDataFactory.getMobileNumber();

		String alternateMobile = generateDifferentMobile(primaryMobile);

		String customerDocument = generateNumericDocument(12);

		String contactDocument = "MH01" + generateNumericDocument(10);

		String employeeId = "EMP" + unique.toUpperCase();

		GENERATED_EMAIL.set(customerEmail);
		GENERATED_MOBILE.set(primaryMobile);
		GENERATED_DOCUMENT.set(customerDocument);

		/*
		 * Customer details
		 */
		requestBody = replaceHex(requestBody, "CUSTOMER_FIRST_NAME_HEX", customerFirstName);

		requestBody = replaceHex(requestBody, "CUSTOMER_MIDDLE_NAME_HEX", "Kumar");

		requestBody = replaceHex(requestBody, "CUSTOMER_LAST_NAME_HEX", customerLastName);

		requestBody = replaceHex(requestBody, "GENDER_HEX", "M");

		requestBody = replaceHex(requestBody, "NATIONALITY_HEX", "IN");

		requestBody = replaceHex(requestBody, "BIRTH_PLACE_HEX", "Mumbai");

		requestBody = replaceHex(requestBody, "SPOUSE_NAME_HEX", "Anita Sharma");

		requestBody = replaceHex(requestBody, "FATHER_NAME_HEX", "Suresh Sharma");

		requestBody = replaceHex(requestBody, "PROFESSION_HEX", "Engineer");

		requestBody = replaceHex(requestBody, "EDUCATION_HEX", "Graduate");

		requestBody = replaceHex(requestBody, "CUSTOMER_DOB_HEX", "14-JAN-1990");

		requestBody = replaceHex(requestBody, "EMPLOYER_NAME_HEX", "ABC Technologies Pvt Ltd");

		requestBody = replaceHex(requestBody, "EMPLOYEE_ID_HEX", employeeId);

		requestBody = replaceHex(requestBody, "DEPARTMENT_HEX", "IT");

		requestBody = replaceHex(requestBody, "DESIGNATION_HEX", "Senior Developer");

		requestBody = replaceHex(requestBody, "CUSTOMER_EMAIL_HEX", customerEmail);
		
		

		/*
		 * Customer identification
		 */
		requestBody = replaceHex(requestBody, "CUSTOMER_DOCUMENT_HEX", customerDocument);

		requestBody = replaceHex(requestBody, "ISSUING_AUTHORITY_HEX", "UIDAI");

		requestBody = replaceHex(requestBody, "PLACE_OF_ISSUE_HEX", "Mumbai");

		/*
		 * Contact details
		 */
		requestBody = replaceHex(requestBody, "CONTACT_ROLE_HEX", "Family");

		requestBody = replaceHex(requestBody, "CONTACT_FIRST_NAME_HEX", "Rahul");

		requestBody = replaceHex(requestBody, "CONTACT_MIDDLE_NAME_HEX", "Kumar");

		requestBody = replaceHex(requestBody, "CONTACT_LAST_NAME_HEX", customerLastName);

		requestBody = replaceHex(requestBody, "HOBBY_HEX", "Cricket");

		requestBody = replaceHex(requestBody, "CONTACT_DOB_HEX", "14-JAN-1990");

		requestBody = replaceHex(requestBody, "BLOOD_GROUP_HEX", "O+");

		requestBody = replaceHex(requestBody, "PRIMARY_MOBILE_HEX", primaryMobile);

		requestBody = replaceHex(requestBody, "ALTERNATE_MOBILE_HEX", alternateMobile);

		requestBody = replaceHex(requestBody, "CONTACT_REMARKS_HEX", "Primary contact");

		requestBody = replaceHex(requestBody, "PERSONAL_EMAIL_HEX", personalEmail);

		requestBody = replaceHex(requestBody, "OFFICIAL_EMAIL_HEX", officialEmail);

		/*
		 * Contact identification
		 */
		requestBody = replaceHex(requestBody, "CONTACT_DOCUMENT_HEX", contactDocument);

		requestBody = replaceHex(requestBody, "RTO_AUTHORITY_HEX", "RTO Mumbai");

		requestBody = replaceHex(requestBody, "CONTACT_ATTACHMENT_URL_HEX", "https://filenet/sample/dl.pdf");

		requestBody = replaceHex(requestBody, "DL_REMARKS_HEX", "Valid DL");

		requestBody = replaceHex(requestBody, "VEHICLE_TYPE_HEX", "LMV");

		/*
		 * Address details
		 */
		requestBody = replaceHex(requestBody, "ADDRESS_LINE_1_HEX", "Flat 101, Sunshine Apartments");

		requestBody = replaceHex(requestBody, "ADDRESS_LINE_2_HEX", "MG Road");

		requestBody = replaceHex(requestBody, "ADDRESS_LINE_3_HEX", "Andheri East");

		requestBody = replaceHex(requestBody, "LANDMARK_HEX", "Near Metro Station");

		requestBody = replaceHex(requestBody, "COUNTRY_HEX", "IND");

		requestBody = replaceHex(requestBody, "POA_ISSUE_DATE_HEX", "10-JAN-2015");

		validateNoUnresolvedPlaceholders(requestBody);

		return requestBody;
	}

	/**
	 * Replaces a placeholder with a hexadecimal-encoded value.
	 */
	private String replaceHex(String requestBody, String placeholderName, String plainTextValue) {

		if (plainTextValue == null) {
			throw new IllegalArgumentException("Value cannot be null for placeholder: " + placeholderName);
		}

		String placeholder = "${" + placeholderName + "}";

		if (!requestBody.contains(placeholder)) {
			LoggerUtils.warn("Placeholder not found in payload: " + placeholder);

			return requestBody;
		}

		String hexValue = HexUtils.encode(plainTextValue);

		return requestBody.replace(placeholder, hexValue);
	}

	/**
	 * Generates a numeric value with the requested number of digits.
	 */
	private String generateNumericDocument(int length) {

		if (length <= 0) {
			throw new IllegalArgumentException("Document length must be greater than zero");
		}

		String value = UUID.randomUUID().toString().replaceAll("[^0-9]", "");

		while (value.length() < length) {

			value = value + Math.abs(System.nanoTime());
		}

		return value.substring(0, length);
	}

	/**
	 * Generates a mobile number different from the primary mobile number.
	 */
	private String generateDifferentMobile(String primaryMobile) {

		String alternateMobile = TestDataFactory.getMobileNumber();

		int attempt = 0;

		while (alternateMobile.equals(primaryMobile) && attempt < 5) {

			alternateMobile = TestDataFactory.getMobileNumber();

			attempt++;
		}

		if (alternateMobile.equals(primaryMobile)) {

			char finalDigit = alternateMobile.charAt(alternateMobile.length() - 1);

			char replacementDigit = finalDigit == '9' ? '8' : (char) (finalDigit + 1);

			alternateMobile = alternateMobile.substring(0, alternateMobile.length() - 1) + replacementDigit;
		}

		return alternateMobile;
	}

	/**
	 * Fails before sending the API request when a payload placeholder has not been
	 * replaced.
	 */
	private void validateNoUnresolvedPlaceholders(String requestBody) {

		Matcher matcher = PLACEHOLDER_PATTERN.matcher(requestBody);

		if (matcher.find()) {
			throw new IllegalStateException("Unresolved payload placeholder: " + matcher.group());
		}
	}

	/**
	 * Executes the createCustomer POST request.
	 */
	private void executeCreateCustomer(String requestBody) {

		String endpoint = ConfigManager.getRequired("createCustomerEndpoint");

		LAST_REQUEST.set(requestBody);

		LoggerUtils.info("========== CREATE CUSTOMER REQUEST ==========");

		LoggerUtils.info("Endpoint: " + endpoint);

		LoggerUtils.info("Correlation ID: " + RequestBuilder.getCorrelationId());

		LoggerUtils.info("External Reference ID: " + RequestBuilder.getExternalReferenceId());

		String prettyRequest = JsonUtils.prettify(requestBody);

		LoggerUtils.info("Request body:\n" + prettyRequest);

		attach("Create Customer Request", "application/json", prettyRequest, ".json");

		attach("Create Customer Correlation ID", "text/plain", RequestBuilder.getCorrelationId(), ".txt");

		attach("Create Customer External Reference ID", "text/plain", RequestBuilder.getExternalReferenceId(), ".txt");

		Response response;

		try {
			response = RequestBuilder.getRequest().body(requestBody).when().post(endpoint).then().extract().response();

		} catch (Exception exception) {

			LoggerUtils.error("createCustomer API execution failed: " + exception.getMessage());

			attach("Create Customer Execution Error", "text/plain", exception.toString(), ".txt");

			throw exception;
		}

		ResponseBuilder.setResponse(response);

		if (response.getStatusCode() >= 200 && response.getStatusCode() < 300) {

			saveCreatedCustomerId(response);
		}

		String responseBody = getResponseBody(response);

		LoggerUtils.info("========== CREATE CUSTOMER RESPONSE ==========");

		LoggerUtils.info("HTTP status: " + response.getStatusCode());

		LoggerUtils.info("Response time: " + response.getTime() + " ms");

		LoggerUtils.info("Response body:\n" + responseBody);

		attach("Create Customer Response", detectResponseContentType(response), responseBody,
				responseIsJson(response) ? ".json" : ".txt");

		attach("Create Customer HTTP Status", "text/plain", String.valueOf(response.getStatusCode()), ".txt");

		attach("Create Customer Response Time", "text/plain", response.getTime() + " ms", ".txt");
	}

	/**
	 * Returns a pretty JSON response when possible. Falls back to the raw response
	 * body for HTML or text.
	 */
	private String getResponseBody(Response response) {

		if (response == null) {
			return "Response is null";
		}

		if (responseIsJson(response)) {

			try {
				return response.asPrettyString();
			} catch (Exception exception) {
				return response.asString();
			}
		}

		return response.asString();
	}

	private boolean responseIsJson(Response response) {

		String contentType = response.getContentType();

		return contentType != null && contentType.toLowerCase().contains("json");
	}

	private String detectResponseContentType(Response response) {

		String contentType = response.getContentType();

		if (contentType == null || contentType.trim().isEmpty()) {

			return "text/plain";
		}

		return contentType;
	}

	/**
	 * Adds request/response information to the Allure report.
	 */
	private void attach(String name, String contentType, String content, String extension) {

		String safeContent = content == null ? "null" : content;

//		Allure.addAttachment(name, contentType, new ByteArrayInputStream(safeContent.getBytes(StandardCharsets.UTF_8)),
//				extension);
	}

	public static String getGeneratedEmail() {
		return GENERATED_EMAIL.get();
	}

	public static String getGeneratedMobile() {
		return GENERATED_MOBILE.get();
	}

	public static String getGeneratedDocument() {
		return GENERATED_DOCUMENT.get();
	}

	public static String getLastRequest() {
		return LAST_REQUEST.get();
	}

	/**
	 * Cleans ThreadLocal values after each Cucumber scenario.
	 */
	public static void reset() {

		LAST_REQUEST.remove();
		GENERATED_EMAIL.remove();
		GENERATED_MOBILE.remove();
		GENERATED_DOCUMENT.remove();
	}

	private void saveCreatedCustomerId(Response response) {

		String basePath = "createCustomerResponse.customerDetails";

		String custId = response.jsonPath().getString(basePath + ".custId");

		String contactId = response.jsonPath().getString(basePath + ".contactIds[0].contactId");

		String addressId = response.jsonPath().getString(basePath + ".addressIds[0].addressId");

		if (custId == null || custId.isBlank()) {
			throw new IllegalStateException(
					"custId not found in createCustomer response:\n" + response.asPrettyString());
		}

		ScenarioContext.put("custId", custId);
		ScenarioContext.put("contactId", contactId);
		ScenarioContext.put("addressId", addressId);

		LoggerUtils.info("Captured custId: " + custId);
		LoggerUtils.info("Captured contactId: " + contactId);
		LoggerUtils.info("Captured addressId: " + addressId);
	}

	private String maskCustomerId(String customerId) {

		if (customerId == null || customerId.length() <= 4) {

			return "****";
		}

		return "********" + customerId.substring(customerId.length() - 4);
	}
	
	/*
	 * 
	 */
	
	public void createCustomerWithSegmentation(
	        String payloadFile,
	        String customerType,
	        String customerSubType,
	        String serviceClass,
	        String mktSegmentType
			) {

		String requestBody =
	            preparePayload(payloadFile);
		
		if (customerType != null) {
			requestBody = JsonUtils.setStringField(
		            requestBody,
		            "customerDetails.custTypeCode",
		            customerType
		    );
		}
	    

		if (customerSubType != null) {
			requestBody = JsonUtils.setStringField(
		            requestBody,
		            "customerDetails.custSubTypeCode",
		            customerSubType
		    );
		}
		
		
		if (serviceClass != null) {
			requestBody = JsonUtils.setStringField(
	    			requestBody,
	    			"customerDetails.custSegmentCode",
	    			serviceClass
	    		);
		}
	    
		if ( mktSegmentType != null ) {
			requestBody = JsonUtils.setStringField(
						requestBody, 
						"customerDetails.mktSgmtTypeCode", 
						mktSegmentType
					);
		}
	    
	    
	    

	    LoggerUtils.info(
	            "Customer Type Code: " + customerType
	    );

	    LoggerUtils.info(
	            "Customer Sub Type Code: "
	                    + customerSubType
	    );
	    
	    LoggerUtils.info(
	            "Customer Service Class: "
	                    + serviceClass
	    );

	    RequestBuilder.initRequest(
	            ConfigManager.getRequired("crmBaseUrl"),
	            ConfigManager.getRequired(
	                    "createCustomerServiceName"
	            ),
	            ConfigManager.getRequired(
	                    "createCustomerExternalReferenceCode"
	            ),
	            ConfigManager.getRequired(
	                    "createCustomerChannelId"
	            ),
	            ConfigManager.getRequired(
	                    "createCustomerCircleId"
	            )
	    );

	    executeCreateCustomer(requestBody);
	}
}

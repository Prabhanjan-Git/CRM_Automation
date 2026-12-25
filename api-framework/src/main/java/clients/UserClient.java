package clients;

import config.ConfigManager;
import core.RequestBuilder;
import core.ResponseBuilder;
import db.DBManager;
import db.PostPaidCrmDAO;
import io.restassured.response.Response;
import model.UserActivityHistory;
import utils.FileUtils;
import utils.JsonUtils;
import utils.LoggerUtils;
import utils.TestDataFactory;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class UserClient {

	private static final ThreadLocal<Map<String, String>> GENERATED_DATA = ThreadLocal.withInitial(HashMap::new);

	private static final ThreadLocal<String> LAST_REQUEST = new ThreadLocal<>();

	public void createUser(String payloadFile) {

		String requestBody = prepareDynamicPayload(payloadFile);

		RequestBuilder.initRequest();

		executeCreateUser(requestBody);
	}

	public void createUserWithInvalidToken(String payloadFile) {

		String requestBody = prepareDynamicPayload(payloadFile);

		RequestBuilder.initRequest();

		RequestBuilder.replaceHeader("Authorization", "Bearer invalid-token");

		executeCreateUser(requestBody);
	}

	public void createUserWithoutField(String payloadFile, String parentPath, String fieldName) {

		String requestBody = prepareDynamicPayload(payloadFile);

		requestBody = JsonUtils.removeField(requestBody, parentPath, fieldName);

		RequestBuilder.initRequest();

		executeCreateUser(requestBody);
	}

	public void createUserWithFieldValue(String payloadFile, String jsonPath, String value) {

		String requestBody = prepareDynamicPayload(payloadFile);

		requestBody = JsonUtils.setStringField(requestBody, jsonPath, value);

		RequestBuilder.initRequest();

		executeCreateUser(requestBody);
	}

	public void createUserWithOversizedFirstName(String payloadFile) {

		String requestBody = prepareDynamicPayload(payloadFile);

		requestBody = JsonUtils.setStringField(requestBody, "userDetails.firstName",
				TestDataFactory.getOversizedName());

		RequestBuilder.initRequest();

		executeCreateUser(requestBody);
	}

	public void createDuplicateUsername(String payloadFile) {

		/*
		 * Prepare payload only once. Therefore, both requests have exactly the same
		 * username.
		 */
		String requestBody = prepareDynamicPayload(payloadFile);

		RequestBuilder.initRequest();
		executeCreateUser(requestBody);

		Response firstResponse = ResponseBuilder.getResponse();

		if (firstResponse.getStatusCode() < 200 || firstResponse.getStatusCode() >= 300) {

			throw new AssertionError("Duplicate test precondition failed. " + "The first create-user request "
					+ "was not successful.\nResponse:\n" + firstResponse.asPrettyString());
		}

		/*
		 * Initialize again so the duplicate request gets a fresh correlation ID and
		 * external reference ID.
		 */
		RequestBuilder.initRequest();
		executeCreateUser(requestBody);
	}
	
	/*
	 * --------------------------------------------------------------------------
	 * 				Check for user password in db
	 * --------------------------------------------------------------------------
	 */
		public String checkForPasswordInDB() {
			try {
				DBManager.getConnection();
				
				UserActivityHistory activity = PostPaidCrmDAO.getUserActivityHistory();
				String password = activity.getActivity().split("\\|")[1].trim();
				DBManager.closeConnection();
				LoggerUtils.info("USERNAME " + activity.getUsername() + " PASSWORD " + password);
				return password;
				
			} catch (Exception e) {
				LoggerUtils.error(e.getMessage());
				DBManager.closeConnection();
				return "";
			}
		}

	public void createUserWithMalformedJson() {

		String malformedJson = "{" + "\"applicationName\":\"CRM\"," + "\"userDetails\":{"
				+ "\"firstName\":\"Automation\"," + "\"lastName\":\"User\"";

		RequestBuilder.initRequest();

		executeCreateUser(malformedJson);
	}

	public void createUserWithUnsupportedContentType(String payloadFile) {

		String requestBody = prepareDynamicPayload(payloadFile);

		RequestBuilder.initRequest();

//        RequestBuilder.setContentType(
//                "text/plain"
//        );

		executeCreateUser(requestBody);
	}

	private String prepareDynamicPayload(String payloadFile) {

//		String requestBody = FileUtils.readFile("src/main/resources/payloads/" + payloadFile);
		String requestBody =
			    FileUtils.readFile(
			        "payloads/" + payloadFile
			    );

		String firstName = TestDataFactory.getFirstName();

		String lastName = TestDataFactory.getLastName();

		String userName = TestDataFactory.getUsername();

		String email = TestDataFactory.getEmail();

		String phoneNumber = TestDataFactory.getMobileNumber();

		requestBody = requestBody.replace("$FIRST_NAME", firstName);

		requestBody = requestBody.replace("$LAST_NAME", lastName);

		requestBody = requestBody.replace("$USER_NAME", userName);

		requestBody = requestBody.replace("$EMAIL", email);

		requestBody = requestBody.replace("$PHONE_NUMBER", phoneNumber);

		GENERATED_DATA.get().put("firstName", firstName);

		GENERATED_DATA.get().put("lastName", lastName);

		GENERATED_DATA.get().put("userName", userName);

		GENERATED_DATA.get().put("email", email);

		GENERATED_DATA.get().put("phoneNumber", phoneNumber);

		return requestBody;
	}

	private void executeCreateUser(String requestBody) {

		String endpoint = ConfigManager.get("createUserEndpoint");

		if (endpoint == null || endpoint.trim().isEmpty()) {

			endpoint = "/v1/cmn/users/create";
		}

		LAST_REQUEST.set(requestBody);

		LoggerUtils.info("========== CREATE USER REQUEST ==========");

		LoggerUtils.info("Endpoint: " + endpoint);

		LoggerUtils.info("Correlation ID: " + RequestBuilder.getCorrelationId());

		LoggerUtils.info("External Reference ID: " + RequestBuilder.getExternalReferenceId());

		LoggerUtils.info("Request body:\n" + JsonUtils.prettify(requestBody));
//
//		attachToAllure("Create User Request", "application/json", JsonUtils.prettify(requestBody), ".json");
//
//		attachToAllure("Correlation ID", "text/plain", RequestBuilder.getCorrelationId(), ".txt");

		Response response = RequestBuilder.getRequest().body(requestBody).when().post(endpoint).then().extract()
				.response();

		ResponseBuilder.setResponse(response);

		LoggerUtils.info("========== CREATE USER RESPONSE ==========");

		LoggerUtils.info("HTTP status: " + response.getStatusCode());

		LoggerUtils.info("Response time: " + response.getTime() + " ms");

		LoggerUtils.info("Response body:\n" + response.asPrettyString());

//		attachToAllure("Create User Response", "application/json", response.asPrettyString(), ".json");
//
//		attachToAllure("HTTP Status", "text/plain", String.valueOf(response.getStatusCode()), ".txt");
//
//		attachToAllure("Response Time", "text/plain", response.getTime() + " ms", ".txt");
	}

	private void attachToAllure(String name, String contentType, String content, String extension) {

		String safeContent = content == null ? "null" : content;

//		Allure.addAttachment(name, contentType, new ByteArrayInputStream(safeContent.getBytes(StandardCharsets.UTF_8)),
//				extension);
	}
	
	

	public static String getGeneratedValue(String key) {

		return GENERATED_DATA.get().get(key);
	}

	public static String getLastRequest() {
		return LAST_REQUEST.get();
	}

	public static void reset() {
		GENERATED_DATA.remove();
		LAST_REQUEST.remove();
	}
}

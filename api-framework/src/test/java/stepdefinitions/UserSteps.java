package stepdefinitions;

import clients.UserClient;
import core.ResponseBuilder;
import db.DBManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.Assert;

public class UserSteps {

	private static final String RESPONSE_STATUS_PATH = "createUserResponse.responseStatus.status";

	private static final String RESPONSE_ID_PATH = "createUserResponse.responseStatus.responseId";

	private static final String STATUS_DESCRIPTION_PATH = "createUserResponse.responseStatus.statusDesc";

	private static final String USER_ID_PATH = "createUserResponse.userId";

	private static final String USERNAME_PATH = "createUserResponse.userName";

	private final UserClient userClient = new UserClient();

	@When("user creates a user using {string}")
	public void createUser(String payloadFile) {

		userClient.createUser(payloadFile);
	}

	@When("user creates a user using {string} with invalid authorization token")
	public void createUserWithInvalidToken(String payloadFile) {

		userClient.createUserWithInvalidToken(payloadFile);
	}

	@When("user creates a user using {string} without field {string} under {string}")
	public void createUserWithoutField(String payloadFile, String fieldName, String parentPath) {

		userClient.createUserWithoutField(payloadFile, parentPath, fieldName);
	}

	@When("user creates a user using {string} with field {string} value {string}")
	public void createUserWithFieldValue(String payloadFile, String jsonPath, String value) {

		userClient.createUserWithFieldValue(payloadFile, jsonPath, value);
	}

	@When("user creates a user using {string} with oversized first name")
	public void createUserWithOversizedFirstName(String payloadFile) {

		userClient.createUserWithOversizedFirstName(payloadFile);
	}

	@When("user creates two users with the same username using {string}")
	public void createDuplicateUsername(String payloadFile) {

		userClient.createDuplicateUsername(payloadFile);
	}

	@When("user sends a malformed create user request")
	public void createUserWithMalformedJson() {

		userClient.createUserWithMalformedJson();
	}

	@When("user creates a user using {string} with unsupported content type")
	public void createUserWithUnsupportedContentType(String payloadFile) {

		userClient.createUserWithUnsupportedContentType(payloadFile);
	}

	@Then("status code should be {int}")
	public void verifyStatusCode(int expectedStatusCode) {

		Response response = ResponseBuilder.getResponse();

		Assert.assertEquals("Unexpected HTTP status code.\nResponse:\n" + response.asPrettyString(), expectedStatusCode,
				response.getStatusCode());
	}

	@Then("status code should be between {int} and {int}")
	public void verifyStatusCodeRange(int minimumStatus, int maximumStatus) {

		Response response = ResponseBuilder.getResponse();

		int actualStatus = response.getStatusCode();

		Assert.assertTrue(
				"Expected HTTP status between " + minimumStatus + " and " + maximumStatus + ", but received "
						+ actualStatus + ".\nResponse:\n" + response.asPrettyString(),
				actualStatus >= minimumStatus && actualStatus <= maximumStatus);
	}

	@Then("business status should be {string}")
	public void verifyBusinessStatus(String expectedStatus) {

		String actualStatus = ResponseBuilder.getResponse().jsonPath().getString(RESPONSE_STATUS_PATH);

		Assert.assertEquals("Unexpected business status.\nResponse:\n" + ResponseBuilder.getResponse().asPrettyString(),
				expectedStatus, actualStatus);
	}

	@Then("response ID should not be empty")
	public void verifyResponseId() {

		verifyResponseFieldNotEmpty(RESPONSE_ID_PATH);
	}

	@Then("created user ID should not be empty")
	public void verifyCreatedUserId() {

		verifyResponseFieldNotEmpty(USER_ID_PATH);
	}

	@Then("created username should match generated username")
	public void verifyCreatedUsername() {

		String expectedUsername = UserClient.getGeneratedValue("userName");

		String actualUsername = ResponseBuilder.getResponse().jsonPath().getString(USERNAME_PATH);

		Assert.assertNotNull("Generated username is not available", expectedUsername);

		Assert.assertEquals("Response username does not match " + "the generated username", expectedUsername,
				actualUsername);
	}

	@Then("business error description should not be empty")
	public void verifyBusinessErrorDescription() {

		verifyResponseFieldNotEmpty(STATUS_DESCRIPTION_PATH);
	}

	@Then("response time should be less than {long} milliseconds")
	public void verifyResponseTime(long maximumResponseTime) {

		long actualResponseTime = ResponseBuilder.getResponse().getTime();

		Assert.assertTrue("Expected response time below " + maximumResponseTime + " ms, but actual response time was "
				+ actualResponseTime + " ms", actualResponseTime < maximumResponseTime);
	}
	
	
	@Then("Password should be in db")
	public void checkPasswordIsInDB() {
	String password = userClient.checkForPasswordInDB();
	Assert.assertTrue(!password.isEmpty());
	}

	private void verifyResponseFieldNotEmpty(String jsonPath) {

		String actualValue = ResponseBuilder.getResponse().jsonPath().getString(jsonPath);

		Assert.assertNotNull("Response field is null: " + jsonPath + "\nResponse:\n"
				+ ResponseBuilder.getResponse().asPrettyString(), actualValue);

		Assert.assertFalse("Response field is empty: " + jsonPath, actualValue.trim().isEmpty());
	}
	
	
	
}

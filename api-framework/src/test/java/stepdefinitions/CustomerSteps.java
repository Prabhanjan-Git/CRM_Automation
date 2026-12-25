package stepdefinitions;

import clients.CustomerClient;
import core.ResponseBuilder;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import io.restassured.response.Response;
import org.junit.Assert;

public class CustomerSteps {

	private final CustomerClient customerClient = new CustomerClient();

	@When("user creates a customer using {string}")
	public void createCustomer(String payloadFile) {

		Allure.epic("CRM API");
		Allure.feature("Create Customer");

		customerClient.createCustomer(payloadFile);
	}

	@Then("create customer HTTP status should be {int}")
	public void verifyStatusCode(int expectedStatusCode) {

		Response response = ResponseBuilder.getResponse();

		Assert.assertEquals("Unexpected createCustomer HTTP status." + "\nResponse:\n" + response.asPrettyString(),
				expectedStatusCode, response.getStatusCode());
	}

	@Then("create customer response should not be empty")
	public void verifyResponseNotEmpty() {

		String responseBody = ResponseBuilder.getResponse().asString();

		Assert.assertNotNull("createCustomer response is null", responseBody);

		Assert.assertFalse("createCustomer response is empty", responseBody.trim().isEmpty());
	}

	@Then("create customer response field {string} should equal {string}")
	public void verifyResponseField(String jsonPath, String expectedValue) {

		String actualValue = ResponseBuilder.getResponse().jsonPath().getString(jsonPath);

		Assert.assertEquals("Unexpected response value at: " + jsonPath, expectedValue, actualValue);
	}

	@Then("create customer response field {string} should not be empty")
	public void verifyResponseFieldNotEmpty(String jsonPath) {

		String actualValue = ResponseBuilder.getResponse().jsonPath().getString(jsonPath);

		Assert.assertNotNull("Response field is null: " + jsonPath, actualValue);

		Assert.assertFalse("Response field is empty: " + jsonPath, actualValue.trim().isEmpty());
	}

	@Then("create customer response time should be less than {long} milliseconds")
	public void verifyResponseTime(long maximumTime) {

		long actualTime = ResponseBuilder.getResponse().getTime();

		Assert.assertTrue("Expected response below " + maximumTime + " ms, but actual was " + actualTime + " ms",
				actualTime < maximumTime);
	}

	private static final String BUSINESS_STATUS_PATH = "createCustomerResponse.responseStatus.status";

	private static final String BUSINESS_CODE_PATH = "createCustomerResponse.responseStatus.statusCode";

	private static final String DESCRIPTION_PATH = "createCustomerResponse.responseStatus.statusDesc";

	private static final String CUSTOMER_ID_PATH = "createCustomerResponse.customerDetails.custId";

	@When("customer is created using {string} with customer type {string} and subtype {string}")
	public void createCustomerWithSegmentation(String payloadFile, String customerType, String customerSubType) {

		customerClient.createCustomerWithSegmentation(payloadFile, customerType, customerSubType, null, null);
	}
	
	@When("customer is created using {string} with Service Class {string}")
	public void createCustomerWithServiceClass(String payloadFile, String serviceClass) {

		customerClient.createCustomerWithSegmentation(payloadFile, null, null, serviceClass, null);
	}

	@Then("create customer API should be successful")
	public void verifyCreateCustomerSuccess() {

		Response response = ResponseBuilder.getResponse();

		Assert.assertTrue("Expected HTTP success but received " + response.getStatusCode() + "\nResponse:\n"
				+ response.asPrettyString(), response.getStatusCode() >= 200 && response.getStatusCode() < 300);

		String businessStatus = response.jsonPath().getString(BUSINESS_STATUS_PATH);

		Assert.assertEquals("Unexpected business status.\nResponse:\n" + response.asPrettyString(), "SUCCESS",
				businessStatus);
	}

	@Then("created customer ID should be available")
	public void verifyCustomerId() {

		String customerId = ResponseBuilder.getResponse().jsonPath().getString(CUSTOMER_ID_PATH);

		Assert.assertNotNull("custId is null", customerId);

		Assert.assertFalse("custId is empty", customerId.trim().isEmpty());
	}

	@Then("create customer API should reject the request")
	public void verifyRequestRejected() {

		Response response = ResponseBuilder.getResponse();

		Assert.assertTrue("Expected failure HTTP status but received " + response.getStatusCode() + "\nResponse:\n"
				+ response.asPrettyString(), response.getStatusCode() >= 400);

		String businessStatus = response.jsonPath().getString(BUSINESS_STATUS_PATH);

		Assert.assertEquals("Expected business status FAILURE.\nResponse:\n" + response.asPrettyString(), "FAILURE",
				businessStatus);
	}

	@Then("segmentation error description should not be empty")
	public void verifyErrorDescription() {

		Response response = ResponseBuilder.getResponse();

		String description = response.jsonPath().getString(DESCRIPTION_PATH);

		Assert.assertNotNull("Error description is null.\nResponse:\n" + response.asPrettyString(), description);

		Assert.assertFalse("Error description is empty", description.trim().isEmpty());
	}

	@Then("segmentation error should mention invalid input")
	public void verifyInvalidInputError() {

		Response response = ResponseBuilder.getResponse();

		String description = response.jsonPath().getString(DESCRIPTION_PATH);

		Assert.assertNotNull("Error description is null.\nResponse:\n" + response.asPrettyString(), description);

		String normalizedDescription = description.toLowerCase();

		Assert.assertTrue("Expected invalid input error but received: " + description,
				normalizedDescription.contains("invalid") || normalizedDescription.contains("parameter")
						|| normalizedDescription.contains("not valid"));
	}

	@Then("segmentation business error code should not be empty")
	public void verifyBusinessErrorCode() {

		String businessCode = ResponseBuilder.getResponse().jsonPath().getString(BUSINESS_CODE_PATH);

		Assert.assertNotNull("Business error code is null", businessCode);

		Assert.assertFalse("Business error code is empty", businessCode.trim().isEmpty());
	}
	
	
	@When("customer is created using {string} with Marketing Segment Type {string}")
	public void createCustWithMktSegment(String payloadFile, String mktSegmentType) {
		customerClient.createCustomerWithSegmentation(payloadFile, null, null, null, mktSegmentType);
	}

}

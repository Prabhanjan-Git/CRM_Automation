package stepdefinitions;

import clients.BillingAccountClient;
import clients.CustomerClient;
import core.RequestBuilder;
import core.ResponseBuilder;
import core.ScenarioContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import io.restassured.response.Response;
import org.junit.Assert;

public class CustomerBillingSteps {

	private final CustomerClient customerClient = new CustomerClient();

	private final BillingAccountClient billingAccountClient = new BillingAccountClient();

	@When("a customer is created using {string}")
	public void createCustomer(String payloadFile) {

		Allure.epic("CRM API");
		Allure.feature("Customer and Billing Account E2E");
		Allure.story("Create Customer");

		customerClient.createCustomer(payloadFile);
	}

	@Then("the created customer ID should be captured")
	public void verifyCustomerIdCaptured() {

		String customerId = ScenarioContext.getString("custId");

		Assert.assertNotNull("Customer ID was not captured", customerId);

		Assert.assertFalse("Customer ID is empty", customerId.trim().isEmpty());
	}

	@When("a billing account is created for the customer using {string}")
	public void createBillingAccount(String payloadFile) {

		Allure.story("Create Billing Account");

		billingAccountClient.createBillingAccount(payloadFile);
	}

	@Then("the latest API HTTP status should be {int}")
	public void verifyLatestStatus(int expectedStatus) {

		Response response = ResponseBuilder.getResponse();

		Assert.assertEquals("Unexpected HTTP status." + "\nCorrelation ID: " + RequestBuilder.getCorrelationId()
				+ "\nExternal Reference ID: " + RequestBuilder.getExternalReferenceId() + "\nResponse:\n"
				+ response.asPrettyString(), expectedStatus, response.getStatusCode());
	}

	@Then("the latest response field {string} should equal {string}")
	public void verifyResponseField(String jsonPath, String expectedValue) {

		String actualValue = ResponseBuilder.getResponse().jsonPath().getString(jsonPath);

		Assert.assertEquals("Unexpected response value at: " + jsonPath, expectedValue, actualValue);
	}

	@Then("the latest response field {string} should not be empty")
	public void verifyNonEmptyField(String jsonPath) {

		String actualValue = ResponseBuilder.getResponse().jsonPath().getString(jsonPath);

		Assert.assertNotNull("Response field is null: " + jsonPath, actualValue);

		Assert.assertFalse("Response field is empty: " + jsonPath, actualValue.trim().isEmpty());
	}

	@Then("the latest API response time should be below {long} milliseconds")
	public void verifyResponseTime(long maximumTime) {

		long actualTime = ResponseBuilder.getResponse().getTime();

		Assert.assertTrue("Response time was " + actualTime + " ms; expected below " + maximumTime + " ms",
				actualTime < maximumTime);
	}
}

package hooks;

import clients.BillingAccountClient;
import clients.CustomerClient;
import clients.SubscriberClient;
import clients.UserClient;
import core.RequestBuilder;
import core.ResponseBuilder;
import core.ScenarioContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import utils.LoggerUtils;
import utils.TestDataFactory;
import core.GetResourceContext;

public class ApiHooks {

	@Before("@api")
	public void beforeScenario(Scenario scenario) {

		LoggerUtils.info("====================================================================================");

		LoggerUtils.info("Starting scenario: " + scenario.getName());

		Allure.label("testType", "API Automation");

		Allure.label("framework", "Rest Assured and Cucumber");
	}

	@After("@api")
	public void afterScenario(Scenario scenario) {

		LoggerUtils.info("Scenario completed: " + scenario.getName() + " | Status: " + scenario.getStatus());

		attachFailureDetails(scenario);

		RequestBuilder.reset();
		ResponseBuilder.reset();
		UserClient.reset();
		CustomerClient.reset();
		TestDataFactory.reset();
		RequestBuilder.reset();

		ResponseBuilder.reset();

		ScenarioContext.clear();

		CustomerClient.reset();

		BillingAccountClient.reset();
		SubscriberClient.reset();

		ResponseBuilder.reset();
	    GetResourceContext.reset();

		LoggerUtils.info("====================================================================================");
	}

	private void attachFailureDetails(Scenario scenario) {

		if (!scenario.isFailed()) {
			return;
		}

		try {
			String billingRequest = BillingAccountClient.getLastRequest();
			if (billingRequest != null) {
				scenario.attach(billingRequest, "application/json", "Failed Billing Request");
			}
		} catch (Exception exception) {
			LoggerUtils.warn("Unable to attach billing request: " + exception.getMessage());
		}

		try {
			String request = CustomerClient.getLastRequest();

			if (request != null) {
				scenario.attach(request, "application/json", "Failed Customer Request");
			}
		} catch (Exception exception) {

			LoggerUtils.warn("Unable to attach customer request: " + exception.getMessage());
		}

		try {
			scenario.attach(ResponseBuilder.getResponse().asPrettyString(), "application/json", "Failed API Response");
		} catch (Exception exception) {

			LoggerUtils.warn("Unable to attach response: " + exception.getMessage());
		}
	}
}

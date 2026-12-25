package stepdefinitions;

import clients.CreateCustomerOnboardingClient;

import io.cucumber.java.en.When;

public class CustomerOnboardingSteps {

	private final CreateCustomerOnboardingClient onboardingClient = new CreateCustomerOnboardingClient();

	@When("customer onboarding is created using {string}")
	public void createCustomerOnboarding(String payloadFile) {

		onboardingClient.createCustomerOnboarding(payloadFile);
	}
}

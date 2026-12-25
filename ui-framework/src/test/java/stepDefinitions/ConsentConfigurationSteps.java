package stepDefinitions;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;

import core.LoggerUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AdminObject;
import pageObjects.ConsentConfigurationObject;
import utils.Utils;

public class ConsentConfigurationSteps {

	ConsentConfigurationObject page = new ConsentConfigurationObject();
	AdminObject admin = new AdminObject();

	@And("User navigates to Consent Configuration")
	public void navigate_to_consent_configuration() {
		admin.navigateToConsentConfiguration();
	}

	@When("User fills Consent Configuration form")
	public void user_fills_consent_form() {

		page.fillConsentForm();
		LoggerUtils.info("Consent Form filled successfully");
	}

	@Then("is Consent created")
	public void is_consent_created() {
		Assert.assertTrue(Utils.isSuccessMessageDisplayed());
		
	}
	
	@When("User fills Consent Configuration form for REQUEST")
	public void user_fills_REQUEST() {
		
	}

	
}

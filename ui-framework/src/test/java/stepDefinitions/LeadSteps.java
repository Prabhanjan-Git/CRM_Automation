package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AdminObject;
import pageObjects.LeadPage;
import utils.TestDataFactory;

public class LeadSteps {

	LeadPage leadPage = new LeadPage();
	AdminObject adminObject = new AdminObject();

	@When("User fills Create Lead form")
	public void user_fills_create_lead_form() {

		leadPage.fillCreateLeadForm("Delhi", "Gold", "PROD TYPE 1", "LEAD TYPE 1", "SOHO", TestDataFactory.getShortCode());
		
	}
	

@When("User fills personal details")
    public void user_fills_personal_details() {
        leadPage.fillPersonalDetailsForm(
        		TestDataFactory.getFirstName(),
        		"",
        		TestDataFactory.getLastName(),
        		TestDataFactory.getMobileNumber(),
        		TestDataFactory.getMobileNumber(),
        		TestDataFactory.getEmail()
        );
    }

    @When("User fills address details")
    public void user_fills_address_details() {
        leadPage.fillAddressDetails(
                "Magarpatta Pune",
                "MAHARASHTRA",
                "PUNE",
                "123456",
                "India"
        );
    }

    @When("User fills other details")
    public void user_fills_other_details() {
        leadPage.fillOtherDetails("3 pm to 6 pm");
    }

    @When("User submits the create lead form")
    public void user_submits_create_lead_form() {
        leadPage.clickSubmit();
    }

    @Then("Lead creation popup should be displayed")
    public void lead_creation_popup_should_be_displayed() {
        leadPage.verifyLeadCreationSuccess();
    }


	@When("User navigate to Create Lead")
	public void navigate_to_create_lead() {
		adminObject.navigateToCreateLead();
	}
	
	@And("User verify successful lead creation")
	public void user_verify_lead_creation() {
		Assert.assertTrue(leadPage.verifyLeadCreationSuccess());
	}
}

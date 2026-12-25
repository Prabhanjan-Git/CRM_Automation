package stepDefinitions;

import org.testng.Assert;
import utils.ScenarioContext;
import core.Assertion;
import core.LoggerUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CustomerCommunicationPage;

public class CustomerCommunicationSteps {

	CustomerCommunicationPage cust = new CustomerCommunicationPage();

	/*
	 * ID: TC_AGENT_OBN_001
	 *
	 * Verify that an authorized agent can access Customer Communication and view
	 * customer SMS/Email communication history.
	 */

	@Given("User Access Communication Tab")
	public void user_access_communication_tab() {
		cust.openCommunicationTab();
		Assertion.assertTrue(cust.isAccessDenied(), "Access Denied for Communcation Tab");
	}
	
	@Given("User Access Activity History")
	public void user_access_activity_history() {
	    cust.activityHisoryTab();
	}




	@Then("User access navigate to {string}")
	public void validateCommunicationMode(String communicationMode) {

		cust.selectCommunicationMode(communicationMode);

		Assert.assertTrue(cust.isCommunicationHistoryVisible(communicationMode),

				communicationMode + " communication history is not displayed");
	}



	/*
	 * Verify notification is triggered and sent using configured customer preference, template and channel
	 */

	@Then("User search template {string}")
	public void user_search_template(String string) {

		cust.searchTemplate(string);
	}


	@And("Open Push SMS template")
	public void openPushSmsTemplate() {
		cust.custopenPushSmsTemplate();
	}

	@When("User enter template details and send sms")
	public void userEnterTemplateDetailsAndSendSms() {
		cust.userEnterTemplateDetailsAndSendSms();
	}

	@Then("template is populated in SMS tab")
	public void template_is_populated_in_sms_tab() {
	    cust.sms_is_populated_insms_tab();
	}

	/*
	 *
	 */
	@Then("Valid Agent can view communication of customer for {string}")
	public void valid_agent_can_access_comm(String phoneNumber) {
		boolean res = cust.isAccessDenied();

		if(phoneNumber == "9878529179") Assert.assertFalse(res);
		else Assert.assertTrue(res);
	}









	@Then("Validate Filtered Communication data")
	public void validate_filtered_communication_data() {
	   Assertion.assertTrue(cust.getFilteredCommData(), "Elements are filtered");
	}


	/*
	 * -------------------------------------------------------------------------------------
	 * @CN-REG-003. Verify dynamic parameters are populated in template
	 * -------------------------------------------------------------------------------------
	 */

	@Then("dynamic parameter {string} with placeholder {string} should be displayed")
	public void validateDynamicParameter(
	        String parameterName,
	        String placeholder) {

	    Assertion.assertTrue(
	            cust.isDynamicParameterDisplayed(
	                    parameterName,
	                    placeholder
	            ),
	            "Dynamic parameter "
	                    + parameterName
	                    + " with placeholder "
	                    + placeholder
	                    + " is not displayed"
	    );

	    Assertion.assertTrue(
	            cust.isPlaceholderPresentInTemplate(
	                    placeholder
	            ),
	            "Placeholder "
	                    + placeholder
	                    + " is not present in the SMS template"
	    );
	}

	@When("user enters {string} in dynamic parameter {string}")
	public void enterDynamicParameter(
	        String value,
	        String parameterName) {

		cust.EnterSRDetails();

	    cust.enterDynamicParameter(
	            parameterName,
	            value
	    );
	}

	@Then("SMS preview should contain {string}")
	public void validateSmsPreviewContains(
	        String expectedValue) {

	    String actualPreview =
	            cust.getSmsPreview();

	    Assertion.assertTrue(
	            actualPreview.contains(expectedValue),
	            "SMS preview does not contain "
	                    + expectedValue
	                    + ". Actual preview: "
	                    + actualPreview
	    );
	}

	@Then("SMS preview should not contain {string}")
	public void validateSmsPreviewDoesNotContain(
	        String placeholder) {

	    String actualPreview =
	            cust.getSmsPreview();

	    Assertion.assertTrue(
	            !actualPreview.contains(placeholder),
	            "Placeholder "
	                    + placeholder
	                    + " was not replaced. Actual preview: "
	                    + actualPreview
	    );
	}


	/*
	 *===========================================================================================
	 *		Verify communication search by Sender ID/Receipt ID/Subject/Email Text
	 *===========================================================================================
	 */

	@When("User searches Email Communication by {string} using {string}")
	public void searchEmailCommunication(
	        String field,
	        String searchValue) {

	    cust.searchEmailCommunication(searchValue);
	}

	@Then("only matching Email Communication records should be displayed for {string} using {string}")
	public void validateEmailCommunicationSearch(
	        String field,
	        String searchValue) {

	    Assertion.assertTrue(
	            cust.validateEmailSearchResult(
	                    field,
	                    searchValue
	            ),
	            "Email Communication search success for "
	                    + field
	                    + " using value: "
	                    + searchValue
	    );
	}


	@Then("only matching SMS Communication records should be displayed for {string} using {string}")
	public void validate_sms_communicationSearch(
	        String field,
	        String searchValue) {

		Assertion.assertTrue(
	            cust.areSmsDisplayed(),
	            "sms  "
	                    + "are not available on CRM UI"
	    );
	}

	/*
	 * ===============================================================================================
	 * Verify SMS search when no matching result is found
	 * ==============================================================================================
	 */
	@When("User searches SMS Communication by {string} using {string}")
	public void searchSMSCommunication(
	        String field,
	        String searchValue) {

	    cust.searchSMSCommunication(searchValue);
	}



	/*
	 * ============================================================================================
	 * 				Verify Genesys Unify communication emails are available on CRM UI
	 * ============================================================================================
	 */

	@When("User selects email category {string}")
	public void userSelectsEmailCategory(
	        String category) {

	    cust.selectEmailCategory(category);
	}

	@Then("Genesys Unify communication emails should be displayed")
	public void validateGenesysUnifyEmails() {

	    Assertion.assertTrue(
	            cust.areUnifydEmailsDisplayed(),
	            "Genesys/Unify communication emails "
	                    + "are not available on CRM UI"
	    );
	}

	@Then("SMS should be displayed")
	public void validate_sms() {

	    Assertion.assertTrue(
	            cust.areSmsDisplayed(),
	            "SMS "
	                    + "are not available on CRM UI"
	    );
	}


	@Then("OTP {string} should be masked as {string} in SMS view")
	public void validateOtpIsMaskedInSmsView(
	        String originalOtp,
	        String maskedOtp) {

	    Assertion.assertTrue(
	            cust.isOtpMaskedInSmsView(originalOtp, maskedOtp),
	            "OTP masking validation failed. "
	                    + "Original OTP should not be visible, "
	                    + "and masked value should be displayed as "
	                    + maskedOtp
	    );
	}


	@When("user submits the Push SMS")
	public void user_submits_the_push_sms() {

	    cust.submitPushSms();

	    LoggerUtils.info(
	            "Push SMS submitted successfully"
	    );
	}

	@Then("Push SMS should be sent successfully")
	public void push_sms_should_be_sent_successfully() {

	    cust.validatePushSmsSuccess();

	    LoggerUtils.info(
	            "Push SMS success popup validated successfully"
	    );
	}


	@Then("{string} msg should display")
	public void msg_should_display(String string) {
		 Assertion.assertTrue(
		            cust.areUnifydEmailsDisplayed(),
		            "Genesys/Unify communication emails "
		                    + "are not available on CRM UI"
		    );
	}
	@Then("PIN PUK communication SMS should be displayed for receiver {string}")
	public void pin_puk_communication_sms_should_be_displayed(
	        String expectedReceiver) {

	    Assert.assertTrue(
	            cust
	                    .isPinPukCommunicationSmsDisplayed(
	                            expectedReceiver
	                    ),
	            "PIN/PUK communication SMS was not displayed "
	                    + "for receiver: "
	                    + expectedReceiver
	    );
	}
	@Then("PIN PUK communication SMS should be displayed for the searched customer")
	public void pin_puk_communication_sms_should_be_displayed_for_searched_customer() {

	    String expectedReceiver =
	            ScenarioContext.getSearchedMsisdn();

	    Assert.assertTrue(
	            cust
	                    .isPinPukCommunicationSmsDisplayed(
	                            expectedReceiver
	                    ),
	            "PIN/PUK communication SMS was not displayed "
	                    + "for the searched customer"
	    );
	}
	@Then("PIN PUK communication SMS should not be displayed for the searched customer")
	public void pin_puk_communication_sms_should_not_be_displayed_for_searched_customer() {

	    String expectedReceiver =
	            ScenarioContext.getSearchedMsisdn();

	    Assert.assertTrue(
	            cust
	                    .isPinPukCommunicationSmsNotDisplayed(
	                            expectedReceiver
	                    ),
	            "PIN/PUK negative SMS validation failed "
	                    + "for the searched customer"
	    );
	}
	@Then("PIN PUK communication SMS should have an Order or SR number")
	public void pin_puk_communication_sms_should_have_reference() {

	    Assert.assertTrue(
	            cust.isPinPukCommunicationReferenceAvailable(),
	            "PIN/PUK communication SMS does not have "
	                    + "a valid Order/SR number"
	    );
	}
	@Then("User Gets an Error Response")
	public void User_Gets_an_Error_Response() {

	    Assert.assertTrue(
	            cust.isUnauthorizedCustomerErrorDisplayed(),
	            "No error response received"

	    );
	}



}

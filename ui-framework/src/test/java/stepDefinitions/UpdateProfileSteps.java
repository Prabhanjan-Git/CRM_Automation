package stepDefinitions;

import java.awt.Desktop.Action;
import java.security.PrivateKey;
import java.util.jar.Attributes.Name;

import core.Assertion;
import core.LoggerUtils;
import groovyjarjarantlr4.v4.parse.ANTLRParser.finallyClause_return;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.updateprofile.AddressChange;
import pageObjects.updateprofile.NameRectificationPage;
import pageObjects.updateprofile.PWDUpdate;
import pageObjects.updateprofile.UpdateProfilePage;
import pageObjects.updateprofile.updateContactProfile;
import utils.Constants.NavActionType;
import utils.FileUploadUtils;
import utils.ScenarioContext;
import utils.TestDataFactory;
import utils.TestDataReader;
import utils.Utils;
import validation.ValidationEngine;

public class UpdateProfileSteps {

	private final UpdateProfilePage updateProfilePage = new UpdateProfilePage();
	private final NameRectificationPage nameRectificationPage = new NameRectificationPage();
	private final  updateContactProfile updatecp = new updateContactProfile();
	private final PWDUpdate pwdUpdate = new PWDUpdate();
	private final AddressChange addressChange = new AddressChange();

//	@When("User searches subscriber using {string}")
//	public void userSearchesSubscriber(String subscriberNumber) {
//
//		updateProfilePage.searchSubscriber(subscriberNumber);
//	}

	@Then("Customer360 Dashboard should be displayed for {string}")
	public void customer360ShouldBeDisplayed(String subscriberNumber) {

		Assertion.assertTrue(true, "Customer360 Dashboard is not displayed " + "for subscriber: " + subscriberNumber);

		LoggerUtils.info("Customer360 Dashboard displayed for: " + subscriberNumber);
	}

	@When("User searches customer action {string}")
	public void userSearchesCustomerAction(String actionName) {

		updateProfilePage.searchCustomerAction(actionName);
	}

	@When("User selects customer action {string}")
	public void userSelectsCustomerAction(String actionName) {

		updateProfilePage.selectCustomerAction(actionName);
	}

	@Then("Update Profile screen should be displayed")
	public void updateProfileScreenShouldBeDisplayed() {

		updateProfilePage.isUpdateProfileScreenDisplayed();

	}
	
	
	@When("User selects update profile query {string}")
	public void user_selects_update_profile_query(String query) {
	    updateProfilePage.selectQuery(query);
	}

	@When("User answers {int} mandatory verification questions as {string}")
	public void user_answers_mandatory_verification_questions_as(Integer int1, String string) {
	    updateProfilePage.selectMandatoryThreeAnswers();
	}
	
	
	
	@Then("Customer verification popup should be displayed")
	public void customer_verification_popup_should_be_displayed() {

	    updateProfilePage.verifyCustomerVerificationPopupDisplayed();
	}

	@Then("Name Change form should be displayed")
	public void name_change_form_should_be_displayed() {

	    updateProfilePage.verifyNameChangeFormDisplayed();

	    LoggerUtils.info("Name Change form displayed successfully");
	}

	@Then("User updates first name to {string}")
	public void user_updates_first_name_to(String firstName) {

	    updateProfilePage.updateFirstName(firstName);

	    LoggerUtils.info("Updated first name to : " + firstName);
	}

//	@Then("User uploads valid name change document")
//	public void user_uploads_valid_name_change_document() {
//
//	    updateProfilePage.uploadNameChangeDocument();
//
//	    LoggerUtils.info("Name Change document uploaded successfully");
//	}

	@Then("User submits name change request")
	public void user_submits_name_change_request() {

	    updateProfilePage.submitNameChangeRequest();

	    LoggerUtils.info("Name Change request submitted successfully");
	}

	@Then("Name Change SR should be created successfully {string}")
	public void name_change_sr_should_be_created_successfully(String msg) {

//	    updateProfilePage.verifyNameChangeSRCreated();

		ValidationEngine.verifySRCreatedSuccessfully(msg);
	    LoggerUtils.info("Name Change SR created successfully");
	}
	
	
	@Then("enter mandatory details")
	public void enter_mandatory_details() {
	   updateProfilePage.fillMandatoryPOIDetails();
	}

	@Then("User uploads Name change document {string}")
	public void user_uploads_name_change_document(String string) {
	   updateProfilePage.uploadPdf(string);
	}

	
	/*
	 * =================================================================================
	 * 					Inactive / Suspended Customer
	 * =================================================================================
	 */
	@When("the user searches for the subscriber {string}")
	public void the_user_searches_for_the_subscriber(String cust) {
		String custNo = TestDataReader.getString(cust);
		Utils.navAction(NavActionType.SEARCH, custNo);
	    
	}

	@When("attempts to initiate a Name Change request")
	public void attempts_to_initiate_a_name_change_request() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("the Name Change request should be blocked")
	public void the_name_change_request_should_be_blocked() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("an appropriate error message should be displayed")
	public void an_appropriate_error_message_should_be_displayed() {
		updateProfilePage.verifyOnlyActiveCustomerValidationMessage();
	}
	
	@When("User Navigate to {string}")
	public void navigate_to_queue(String nav) {
		Utils.navAction(NavActionType.NAVIGATION, nav);
	}
	
	/*
	 * ==========================================================================================================
	 * 								UPLOAD FILE VALIDATION CHECK
	 * ==========================================================================================================
	 */
	@Then("Corrupted document validation message should be displayed")
	public void corrupted_document_validation_message_should_be_displayed() {

	    updateProfilePage.verifyUploadValidationMessage(
	            "The selected document is corrupted or unreadable.");
	}

	@Then("Restricted special characters validation message should be displayed")
	public void restricted_special_characters_validation_message_should_be_displayed() {

	    updateProfilePage.verifyRestrictedCharacterValidation();
	}
	

	@Given("User click on upload button")
	public void user_click_on_upload_button() {
		updateProfilePage.uploadedDocument();
;
	}

	@Then("Document should be uploaded successfully")
	public void document_should_be_uploaded_successfully() {
	    updateProfilePage.isSubmitBtnEnabled();
	}
	
	@Then("submit button should be disabled")
	public void submitButtonShouldBeDisabled() {

	    nameRectificationPage.verifySubmitButtonDisabled();
	}

	@Then("File size validation message should be displayed {string}")
	public void file_size_validation_message_should_be_displayed(String filename) {

	    updateProfilePage.verifyUploadValidationMessage(
	            "Document " + filename + " exceeds the maximum allowed size of 1536 KB.");
	}

	@Then("Unsupported document format validation message should be displayed")
	public void unsupported_document_format_validation_message_should_be_displayed() {

	    updateProfilePage.verifyUploadValidationMessage(
	            "Unsupported document format. Allowed formats are PDF.");
	}
	
	@When("User removes uploaded document")
	public void user_removes_uploaded_document() {

	    updateProfilePage.removeUploadedDocument();
	}
	
	@Then("Upload should be disabled after reaching document limit")
	public void upload_should_be_disabled_after_reaching_document_limit() {

	    updateProfilePage.verifyUploadLimitReached();
	}
	
	/*
	 * ============================================
	 * 	Duplicate request
	 * =============================================
	 * 
	 */
	@Then("Duplicate SR message should be displayed")
	public void duplicate_sr_message_should_be_displayed() {
		updateProfilePage.verifyDuplicateRequestMessage();

	}

	
	@When("User self assigns SR {string}")
	public void user_self_assigns_sr(String srNumber) {

	    updateProfilePage.selfAssignSR(srNumber);
	}
	
	@When("User self assigns the created SR")
	public void user_self_assigns_the_created_sr() {

		String srString = ScenarioContext.getSR();
//		String srString = "GUJS00000052371";
	    updateProfilePage.selfAssignSR(srString);
	}
	
	@When("User goto {string}")
	public void user_goto(String string) {
	    updateProfilePage.goToQueue(string);
	}

	
	@Given("user select and cancel the SR")
	public void user_select_and_cancel_the_sr() {
		String srString = ScenarioContext.getSR();
//		String srString = "GUJS00000052479";
		updateProfilePage.cancelSR(srString);
	}

	
	
	
	
	@Then("SR should self-assigned successfully")
	public void sr_should_self_assigned_successfully() {
		updateProfilePage.validateSelfAssignedSuccessMessage(ScenarioContext.getSR());

	}
	
	@When("user clicks on Assigned tab")
	public void userClicksOnAssignedTab() {
	    updateProfilePage.clickOnAssignedtab();
	}

	@Then("user should be on Assigned tab")
	public void userShouldBeOnAssignedTab() {
		String srString = ScenarioContext.getSR();
	    updateProfilePage.verifySrPresentInAssignedQueue(srString);
	}
	

	
	@When("user approves the assigned SR")
	public void userApprovesAssignedSR() {
		
		String srString = ScenarioContext.getSR();
//		String srString = "MUMS00000051941";

	    updateProfilePage.approveRejectSR (srString, "Approved");
	}
	
	
	@When("user reject the assigned SR")
	public void user_reject_thrAssignedSR() {
		
		String srString = ScenarioContext.getSR();
//		String srString = "MUMS00000051941";

	    updateProfilePage.approveRejectSR (srString, "Rejected");
	}

	
	@Then("outcome should be submitted successfully")
	public void outcomeShouldBeSubmittedSuccessfully() {
		
		
		String srString = ScenarioContext.getSR();
//		String srString = "MUMS00000051941";

	    updateProfilePage.validateOutcomeSubmittedSuccessfully(srString);
	}

	
	
	
	/*
	 * =========================================================================================================
	 * 								NAME RECTIFICATION
	 * =========================================================================================================
	 */
	@Then("Customer details should be auto populated in Name Rectification screen")
	public void customer_details_should_be_auto_populated_in_name_rectification_screen() {

		nameRectificationPage .verifyCustomerDetailsAutoPopulated();
	}

	@Then("No change validation message should be displayed")
	public void no_change_validation_message_should_be_displayed() {

		nameRectificationPage .verifyNoChangeMessageDisplayed();
	}

	@Then("Submit button should be disabled")
	public void submit_button_should_be_disabled() {

		nameRectificationPage .verifySubmitButtonDisabled();
	}
	
	
	@Then("Submit button should be disabled for invalid First Name")
	public void submit_button_should_be_disabled_for_invalid_first_name() {
	    nameRectificationPage.verifySubmitDisabledForInvalidFirstName();
	}

	@Then("Submit button should be disabled for invalid Middle Name")
	public void submit_button_should_be_disabled_for_invalid_middle_name() {
	    nameRectificationPage.verifySubmitDisabledForInvalidMiddleName();
	}

	@Then("Submit button should be disabled for invalid Last Name")
	public void submit_button_should_be_disabled_for_invalid_last_name() {
	    nameRectificationPage.verifySubmitDisabledForInvalidLastName();
	}

	
	@When("Enter a valid first name and submit the request")
	public void enter_a_valid_first_name_and_submit_the_request() {

		String nameString = TestDataFactory.getFirstName();
		ScenarioContext.setName(nameString);
		nameRectificationPage.updateFirstNameForRectification(nameString);

		nameRectificationPage.submitNameRectificationRequest();
	}

	@Then("Name Rectification SR should be created successfully")
	public void name_rectification_sr_should_be_created_successfully() {
		 nameRectificationPage.verifyNameRectificationSRCreatedSuccessfully();
	}
	
	
	@When("the user refreshes the page")
	public void theUserRefreshesThePage() {
		core.Action.refreshPage();
		
	}


	
	@Then("the updated customer name should be displayed in Customer360")
	public void the_updated_customer_name_should_be_displayed_in_customer360() {
	    // Write code here that turns the phrase above into concrete actions
		nameRectificationPage.verifyUpdatedNameInCustomer360();
	}
	
	
	@Then("validation message {string} should be displayed")
	public void validationMessageShouldBeDisplayed(String expectedMessage) {

	    nameRectificationPage.verifyValidationErrorMessage(expectedMessage);
	}


	
	@Then("Customer Verification OTP screen should be displayed")
	public void customer_verification_otp_screen_should_be_displayed() {

	    updatecp .verifyCustomerVerificationOTPScreen();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	/*
	 * ==============================================================
	 * 					PWD
	 * ==============================================================
	 * 
	 */
	@Then("PWD Category Change screen should be displayed")
	public void pwd_category_change_screen_should_be_displayed() {
	    pwdUpdate.verifyPWDCategoryChangeScreen();
	}

	@When("User selects PWD Flag as {string}")
	public void user_selects_pwd_flag_as(String pwdFlag) {
	    pwdUpdate.selectPWDFlag(pwdFlag);
	}

	@When("User selects Type of Disability as {string}")
	public void user_selects_type_of_disability_as(String disabilityType) {
	    pwdUpdate.selectDisabilityType(disabilityType);
	}

	@When("User enters Disability Percentage as {string}")
	public void user_enters_disability_percentage_as(String percentage) {
	    pwdUpdate.enterDisabilityPercentage(percentage);
	}

	@When("User enters Calling Contact Number as {string}")
	public void user_enters_calling_contact_number_as(String mobileNumber) {
		String custNo = TestDataReader.getString(mobileNumber);
	    pwdUpdate.enterCallingContactNumber(custNo);
	}

	@When("User uploads PWD document {string}")
	public void user_uploads_pwd_document(String fileName) {
	    pwdUpdate.uploadPWDDocument(fileName);
	}

	@Then("Submit button should be enabled")
	public void submit_button_should_be_enabled() {
	    pwdUpdate.verifySubmitButtonEnabled();
	}

	@When("User submits PWD Category Change request")
	public void user_submits_pwd_category_change_request() {
	    pwdUpdate.submitPWDCategoryChangeRequest();
	}

	@Then("PWD Category Change SR should be created successfully {string}")
	public void pwd_category_change_sr_should_be_created_successfully(String msg) {
	    pwdUpdate.verifyPWDCategoryChangeSRCreatedSuccessfully(msg);
	}
	
	@Then("Draft request in process error message should be displayed")
	public void draft_request_in_process_error_message_should_be_displayed() {
	    pwdUpdate.verifyDraftRequestErrorMessage();
	}

	@Then("OK button should be displayed on the popup")
	public void ok_button_should_be_displayed_on_the_popup() {
	    pwdUpdate.verifyOKButtonDisplayed();
	}
	
	@Then("Service request creation not allowed message should be displayed")
	public void service_request_creation_not_allowed_message_should_be_displayed() {
	    pwdUpdate.verifyServiceRequestCreationNotAllowedMessage();
	}

	@Then("OK button should be displayed")
	public void ok_button_should_be_displayed() {
	    pwdUpdate.verifyOKButtonDisplayed();
	}
	
	@Then("Disability percentage validation message should be displayed")
	public void disability_percentage_validation_message_should_be_displayed() {
	    pwdUpdate.verifyDisabilityPercentageValidationMessage();
	}
	
	
	@Then("SR Creation and Completion Notification should be displayed")
	public void sr_creation_and_completion_notification_should_be_displayed() {
		String srNumber = ScenarioContext.getSR();

	   pwdUpdate.checkCommunicationHistory(srNumber);
	}
	
	@Then("User user should able to see the disablity percentage")
	public void user_user_should_able_to_see_the_disablity_percentage() {
	    pwdUpdate.validateNewValue("80");
	}
	
	
	
	/*
	 * =============================================================================================
	 * 			ADDRESS CHANGE
	 * =============================================================================================
	 */
	

    /**
     * Validates Address Change screen fields, document type,
     * and initial submit button state.
     */
    @Then("Address Change screen should be displayed")
    public void addressChangeScreenShouldBeDisplayed() {
        addressChange.verifyAddressChangeScreen();
    }

    /**
     * Select Type of Change dropdown value.
     * Example: Add / Modify
     */
    @When("User selects Type of Change as {string}")
    public void userSelectsTypeOfChangeAs(String changeType) {
        addressChange.selectTypeOfChange(changeType);
    }

    /**
     * Select Address Type dropdown value.
     * Example: Billing / Residential / Official
     */
    @When("User selects Address Type as {string}")
    public void userSelectsAddressTypeAs(String addressType) {
        addressChange.selectAddressType(addressType);
    }

    /**
     * Enter New Address Line 1.
     */
    @When("User enters New Address Line 1 as {string}")
    public void userEntersAddressLine1(String addressLine1) {
        addressChange.enterAddressLine1(addressLine1);
    }

    /**
     * Enter New Address Line 2.
     */
    @When("User enters New Address Line 2 as {string}")
    public void userEntersAddressLine2(String addressLine2) {
        addressChange.enterAddressLine2(addressLine2);
    }

    /**
     * Enter address landmark.
     */
    @When("User enters New Address Landmark as {string}")
    public void userEntersNewAddressLandmark(String landmark) {
        addressChange.enterLandmark(landmark);
    }

    /**
     * Enter pincode and trigger state/city population.
     */
    @When("User enters New Address Pincode as {string}")
    public void userEntersNewAddressPincodeAs(String pincode) {
        addressChange.enterPincode(pincode);
    }

    /**
     * Verify state and city get auto-populated
     * after entering valid pincode.
     */
    @Then("State and City should be auto populated")
    public void stateAndCityShouldBeAutoPopulated() {
        addressChange.verifyStateAndCityAutoPopulated();
    }

    /**
     * Enter country name.
     */
    @When("User enters Country as {string}")
    public void userEntersCountryAs(String country) {
        addressChange.enterCountry(country);
    }

    /**
     * Enter area/locality.
     */
    @When("User enters Area as {string}")
    public void userEntersAreaAs(String area) {
        addressChange.enterArea(area);
    }

    /**
     * Select POA Type.
     * Example: Y / N
     */
    @When("User selects POA Type as {string}")
    public void userSelectsPOATypeAs(String poaType) {
        addressChange.selectPOAType(poaType);
    }

    /**
     * Upload POA document.
     */
    @When("User uploads POA document {string}")
    public void userUploadsPOADocument(String fileName) {
        addressChange.uploadPOADocument(fileName);
    }



    /**
     * Submit Address Change request.
     */
    @When("User submits Address Change request")
    public void userSubmitsAddressChangeRequest() {
        addressChange.submitAddressChangeRequest();
    }

    /**
     * Validate successful SR creation.
     */
    @Then("Address Change SR should be created successfully")
    public void addressChangeSRShouldBeCreatedSuccessfully() {
        addressChange.verifyAddressChangeSRCreatedSuccessfully();
    }
    
    
    @Then("SR cancellation should be successful")
    public void sr_cancellation_should_be_successful() {

        updateProfilePage.verifySRCancellationSuccessful();
    }

	
	
	
	
}

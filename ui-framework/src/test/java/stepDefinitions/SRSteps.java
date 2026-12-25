package stepDefinitions;

import org.testng.Assert;
import core.LoggerUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.SRObject;
import utils.ScenarioContext;
import utils.TestDataReader;

public class SRSteps {

    SRObject sr = new SRObject();


//  ------------------  10. Verify that the user is able to raise a new Service Request   ------------------------------------------------------------

//    @And("User clicks on SR logo")
//    public void user_clicks_SR_Logo() {
//        sr.clickSRLogo();
//    }

    @And("User opens Call Wrap up from Quick Links")
    public void user_opens_call_wrap_up_from_quick_links() {
        sr.openCallWrapUpFromQuickLinks();
    }

    @Then("User Click on Add SR Button")
    public void user_selects_required_fields() {
        sr.clickAddSRButton();
    }

    @When("User Enters SR details")
    public void user_enters_sr_details() {
        sr.userEntersSRDetails();
    }
    @When("User enters SR details with type {string}, sub type {string} and sub sub type {string}")
    public void user_enters_sr_details(
            String type,
            String subType,
            String subSubType) {

        sr.userEntersSRDetails(type, subType, subSubType);
    }

    @And("User Submit Details")
    public void user_submit_details() {
        sr.userSubmitDetails();
    }

    @Then("User Confirms the SR Creation")
    public void user_confirms_the_order() {
        sr.userConfirmSR();
    }

    @Then("SR is Created")
    public void sr_is_created() {

        // Previous code:
        // Assert.assertTrue(sr.isSRCreated());

        Assert.assertTrue(
                sr.isSRCreated(),
                "SR was not created successfully"
        );
    }

    @When("User opens SR History from Quick Links")
    public void user_opens_sr_history_from_quick_links() {
        sr.openSrHistoryFromQuickLinks();
    }

    @Then("Created SR should be displayed in SR History")
    public void created_sr_should_be_displayed_in_sr_history() {
        Assert.assertTrue(
                sr.isCreatedSrDisplayedInHistory(),
                "Created SR is not displayed in SR History"
        );
    }

    @When("User opens created SR details")
    public void user_opens_created_sr_details() {
        sr.openCreatedSrDetails();
    }

    @Then("SR Activity Log should display event details")
    public void sr_activity_log_should_display_event_details() {
        Assert.assertTrue(
                sr.isSrCreateActivityLogDisplayed(),
                "SR CREATE activity log details are not displayed"
        );
    }
    @Then("SR details interaction id should match captured interaction id")
    public void sr_details_interaction_id_should_match_captured_interaction_id() {

        Assert.assertTrue(
                sr.validateSrInteractionIdWithCapturedInteractionId(),
                "SR details Interaction ID does not match the captured Interaction ID"
        );
    }
    @And("User attempts to submit interaction without mandatory tagging")
    public void user_attempts_to_submit_interaction_without_mandatory_tagging() {

        sr.attemptInteractionSubmissionWithoutMandatoryTagging();
    }
    @And("User confirms ending the interaction")
    public void user_confirms_ending_the_interaction() {

        sr.confirmEndingInteraction();
    }
    @Then("Interaction submission should be blocked due to missing mandatory tagging")
    public void interaction_submission_should_be_blocked_due_to_missing_mandatory_tagging() {

        Assert.assertTrue(
                sr.validateMandatoryTaggingErrorAndClosePopup(),
                "Interaction submission was not blocked when mandatory tagging was missing"
        );
    }
    @When("User closes created SR details")
    public void user_closes_created_sr_details() {

        sr.closeCreatedSrDetails();
    }
    @And("User submits the tagged interaction")
    public void user_submits_the_tagged_interaction() {

        sr.submitTaggedInteraction();
    }
    @And("User selects customer mood as {string}")
    public void user_selects_customer_mood_as(String mood) {

        sr.selectCustomerMood(mood);
    }
    @Then("Selected customer mood should be {string}")
    public void selected_customer_mood_should_be(
            String expectedMood) {

        Assert.assertTrue(
                sr.isCustomerMoodSelected(expectedMood),
                "Customer mood was not selected as: " + expectedMood
        );
    }
    @Then("SR details customer mood should match selected customer mood")
    public void sr_details_customer_mood_should_match_selected_customer_mood() {

        Assert.assertTrue(
                sr.validateSrCustomerMoodWithSelectedMood(),
                "SR details Customer Mood does not match selected Customer Mood"
        );
    }
    @Then("SR details customer mood is checked when available")
    public void sr_details_customer_mood_is_checked_when_available() {

        boolean moodMatched =
                sr.checkSrCustomerMoodConditionally();

        if (moodMatched) {
            LoggerUtils.info(
                    "Optional SR Customer Mood validation passed"
            );
        } else {
            LoggerUtils.info(
                    "Optional SR Customer Mood validation did not match. "
                            + "Scenario execution will continue because this "
                            + "validation is currently non-mandatory."
            );
        }
    }
    @When("User enters PIN PUK SR details with enquiry type {string} and calling contact number {string}")
    public void userEntersPinPukSrDetails(
            String enquiryType,
            String callingContactNumber) {

        sr.enterPinPukSrDetails(
                enquiryType,
                callingContactNumber
        );
    }
    @When("User enters PIN PUK SR details with enquiry type {string} and calling contact number from test data {string}")
    public void userEntersPinPukSrDetailsUsingTestData(
            String enquiryType,
            String contactNumberTestDataPath) {

        String callingContactNumber =
                TestDataReader.getString(
                        contactNumberTestDataPath
                );

        LoggerUtils.info(
                "Entering PIN/PUK SR details using configured test data"
                        + " | Enquiry Type: "
                        + enquiryType
                        + " | Calling contact number available: "
                        + !callingContactNumber.isBlank()
        );

        sr.enterPinPukSrDetails(
                enquiryType,
                callingContactNumber
        );
    }
    @When("User opens Service Request tab")
    public void user_opens_service_request_tab() {

        sr.openServiceRequestTab();
    }
    @Then("Created SR should be displayed in Service Request tab")
    public void created_sr_should_be_displayed_in_service_request_tab() {

        Assert.assertTrue(
                sr.isCreatedSrDisplayedInServiceRequestTab(),
                "Created SR is not displayed in Service Request tab"
        );
    }
    @When("User opens created SR details from Service Request tab")
    public void user_opens_created_sr_details_from_service_request_tab() {

        sr.openCreatedSrDetailsFromServiceRequestTab();
    }
    //----------------------Glue Methods of visa extension--------------------------
    @When("User searches for guided journey {string}")
    public void user_searches_for_guided_journey(
            String journeyName) {

        sr.searchForGuidedJourney(journeyName);
    }

    @When("User selects VISA Extension from search suggestions")
    public void user_selects_visa_extension_from_search_suggestions() {

        sr.selectVisaExtensionSearchSuggestion();
    }

    @When("User opens VISA Extension guided journey")
    public void user_opens_visa_extension_guided_journey() {

        sr.openVisaExtensionGuidedJourney();
    }

    @Then("VISA Extension authentication popup should be displayed")
    public void visa_extension_authentication_popup_should_be_displayed() {

        Assert.assertTrue(
                sr.isVisaAuthenticationPopupDisplayed(),
                "VISA Extension authentication popup was not displayed"
        );
    }

    @When("User answers Yes to available VISA Extension authentication questions")
    public void user_answers_yes_to_available_visa_questions() {

        sr.answerVisaAuthenticationQuestions();
    }

    @Then("VISA Extension request form should be displayed")
    public void visa_extension_request_form_should_be_displayed() {

        Assert.assertTrue(
                sr.isVisaExtensionRequestFormDisplayed(),
                "VISA Extension request form was not displayed"
        );
    }

    @When("User selects Expat document type as {string}")
    public void user_selects_expat_document_type(
            String documentType) {

        sr.selectExpatDocumentType(documentType);
    }

    @When("User selects New VISA Type as {string}")
    public void user_selects_new_visa_type(
            String visaType) {

        sr.selectNewVisaType(visaType);
    }

    @When("User selects a New VISA Expiry Date after the Old VISA Expiry Date")
    public void user_selects_new_visa_expiry_date() {

        sr.selectNewVisaExpiryDateAfterOldDate();
    }

    @When("User enters New VISA Number {string}")
    public void user_enters_new_visa_number(
            String visaNumber) {

        sr.enterNewVisaNumber(visaNumber);
    }

    @When("User uploads VISA document {string}")
    public void user_uploads_visa_document(
            String fileName) {

        sr.uploadVisaDocument(fileName);
    }

    @When("User uploads Passport document {string}")
    public void user_uploads_passport_document(
            String fileName) {

        sr.uploadPassportDocument(fileName);
    }

    @Then("VISA Extension Continue button should be enabled")
    public void visa_extension_continue_button_should_be_enabled() {

        Assert.assertTrue(
                sr.isVisaContinueButtonEnabled(),
                "VISA Extension Continue button is disabled"
        );
    }

    @When("User continues the VISA Extension request")
    public void user_continues_visa_extension_request() {

        sr.continueVisaExtensionRequest();
    }

    @Then("VISA Extension confirmation details should be correct")
    public void visa_extension_confirmation_details_should_be_correct() {

        Assert.assertTrue(
                sr.areVisaConfirmationDetailsCorrect(),
                "VISA Extension confirmation details are incorrect"
        );
    }

    @When("User submits the VISA Extension request")
    public void user_submits_visa_extension_request() {

        sr.submitVisaExtensionRequest();
    }

    @Then("VISA Extension SR should be submitted successfully")
    public void visa_extension_sr_should_be_submitted_successfully() {

        Assert.assertTrue(
                sr.isVisaExtensionSrSubmitted(),
                "VISA Extension SR was not submitted successfully"
        );
    }

    @Then("User closes the VISA Extension success popup")
    public void user_closes_visa_extension_success_popup() {

        sr.closeVisaExtensionSuccessPopup();
    }

    @When("User opens Service Request and Orders tab")
    public void user_opens_service_request_and_orders_tab() {

        sr.openServiceRequestAndOrdersTab();
    }

    @Then("Created VISA Extension SR should be displayed")
    public void created_visa_extension_sr_should_be_displayed() {

        Assert.assertTrue(
                sr.isCreatedVisaSrDisplayed(),
                "Created VISA Extension SR was not displayed"
        );
    }

    @When("User opens created VISA Extension SR details")
    public void user_opens_created_visa_extension_sr_details() {

        sr.openCreatedVisaSrDetails();
    }

    @Then("VISA Extension SR details should be correct")
    public void visa_extension_sr_details_should_be_correct() {

        Assert.assertTrue(
                sr.areVisaExtensionSrDetailsCorrect(),
                "VISA Extension SR details are incorrect"
        );
    }
    @When("User enters enquiry SR details without mandatory Sub-Sub-Type")
    public void user_enters_enquiry_sr_details_without_mandatory_sub_sub_type() {

        sr.enterEnquirySrWithoutMandatorySubSubType();
    }
    @When("User attempts to submit SR with missing mandatory details")
    public void user_attempts_to_submit_sr_with_missing_mandatory_details() {

        sr.attemptSrSubmissionWithMissingMandatoryDetails();
    }
    @Then("SR submission should be blocked")
    public void sr_submission_should_be_blocked() {

        Assert.assertTrue(
                sr.isSrSubmissionBlocked(),
                "SR submission was not blocked despite missing mandatory details"
        );
    }
    @Then("mandatory Sub-Sub-Type validation should be displayed")
    public void mandatory_sub_sub_type_validation_should_be_displayed() {

        Assert.assertTrue(
                sr.isSubSubTypeMandatoryValidationDisplayed(),
                "Mandatory Sub-Sub-Type validation was not displayed"
        );
    }
    @Then("Add SR modal should remain open")
    public void add_sr_modal_should_remain_open() {

        Assert.assertTrue(
                sr.isAddSrModalStillOpen(),
                "Add SR modal was closed after mandatory validation failure"
        );
    }
    @Then("SR details should display type {string}, sub type {string} and sub sub type {string}")
    public void sr_details_should_display_classification(
            String expectedType,
            String expectedSubType,
            String expectedSubSubType) {

        Assert.assertTrue(
                sr.validateSrClassification(
                        expectedType,
                        expectedSubType,
                        expectedSubSubType
                ),
                "SR Type, Sub-Type, or Sub-SubType "
                        + "does not match the created SR"
        );
    }
    @Then("SR status should be {string}")
    public void sr_status_should_be(
            String expectedStatus) {

        Assert.assertTrue(
                sr.validateSrStatus(
                        expectedStatus
                ),
                "SR status does not match: "
                        + expectedStatus
        );
    }
    @Then("SR source should be {string}")
    public void sr_source_should_be(
            String expectedSource) {

        Assert.assertTrue(
                sr.validateSrSource(
                        expectedSource
                ),
                "SR source does not match: "
                        + expectedSource
        );
    }
    @Then("SR manual indicator should be displayed")
    public void sr_manual_indicator_should_be_displayed() {

        Assert.assertTrue(
                sr.isSrManualIndicatorDisplayed(),
                "SR manual indicator is missing or invalid"
        );
    }
    @Then("Created SR closure type should be {string}")
    public void created_sr_closure_type_should_be(
            String expectedClosureType) {

        Assert.assertTrue(
                sr.validateCreatedSrClosureType(
                        expectedClosureType
                ),
                "Created SR Closure Type does not match: "
                        + expectedClosureType
        );
    }
    @Then("SMS notification audit should be created for the searched customer")
    public void sms_notification_audit_should_be_created_for_the_searched_customer() {

        String expectedMsisdn =
                ScenarioContext.getSearchedMsisdn();

        /*
         * Call the same page/helper method used by the existing
         * parameterized notification step.
         */
        sr.waitForEnquirySmsNotification(
                        expectedMsisdn
                );
    }
    @Then("SMS notification content should contain the created SR number")
    public void sms_notification_content_should_contain_created_sr_number() {

        Assert.assertTrue(
                sr.doesSmsNotificationContainCreatedSrNumber(),
                "SMS notification content does not contain "
                        + "the created SR number"
        );
    }
    @Then("SMS notification outcome should match the SIT expectation")
    public void sms_notification_outcome_should_match_sit_expectation() {

        Assert.assertTrue(
                sr.doesSmsNotificationMatchSitOutcome(),
                "SMS notification outcome does not match "
                        + "the expected SIT blocked-delivery result"
        );
    }
    //------------------------------------AutoSR----------------------
    @When("User clicks Create Enquiry SR from SIM Details")
    public void user_clicks_create_enquiry_sr_from_sim_details() {

        sr.openPinPukEnquirySrForm();
    }
    @Then("PIN PUK Enquiry SR form should display type {string}, sub type {string} and sub sub type {string}")
    public void pin_puk_enquiry_sr_form_should_display_classification(
            String expectedType,
            String expectedSubType,
            String expectedSubSubType) {

        Assert.assertTrue(
                sr.validatePinPukEnquiryClassification(
                        expectedType,
                        expectedSubType,
                        expectedSubSubType
                ),
                "PIN/PUK Enquiry SR classification "
                        + "is incorrect"
        );
    }
    @When("User selects PIN PUK enquiry type as {string}")
    public void user_selects_pin_puk_enquiry_type(
            String enquiryType) {

        sr.selectPinPukEnquiryType(
                enquiryType
        );
    }
    @When("User enters PIN PUK calling contact number {string}")
    public void user_enters_pin_puk_calling_contact_number(
            String contactNumber) {

        sr.enterPinPukCallingContactNumber(
                contactNumber
        );
    }
    @Then("PIN PUK Enquiry Submit button should be enabled")
    public void pin_puk_enquiry_submit_button_should_be_enabled() {

        Assert.assertTrue(
                sr.isPinPukEnquirySubmitEnabled(),
                "PIN/PUK Enquiry Submit button "
                        + "did not become enabled"
        );
    }
    @When("User submits the PIN PUK Enquiry SR")
    public void user_submits_the_pin_puk_enquiry_sr() {

        sr.submitPinPukEnquirySr();
    }
    @Then("PIN PUK Enquiry SR should be submitted successfully")
    public void pin_puk_enquiry_sr_should_be_submitted_successfully() {

        Assert.assertTrue(
                sr.isPinPukEnquirySrSubmitted(),
                "PIN/PUK Enquiry SR was not "
                        + "submitted successfully"
        );
    }
    @Then("User closes PIN PUK Enquiry SR success popup")
    public void user_closes_pin_puk_enquiry_sr_success_popup() {

        sr.closePinPukEnquirySuccessPopup();
    }
    @When("User enters PIN PUK calling contact number from test data {string}")
    public void user_enters_pin_puk_calling_contact_number_from_test_data(
            String testDataPath) {

        String contactNumber =
                TestDataReader.getString(
                        testDataPath
                );

        sr.enterPinPukCallingContactNumber(
                contactNumber
        );
    }
    @When("User enters PIN PUK SR details with enquiry type {string} and searched customer as calling contact number")
    public void userEntersPinPukSrDetailsUsingSearchedCustomer(
            String enquiryType) {

        String callingContactNumber =
                ScenarioContext.getSearchedMsisdn();

        sr.enterPinPukSrDetails(
                enquiryType,
                callingContactNumber
        );
    }

}

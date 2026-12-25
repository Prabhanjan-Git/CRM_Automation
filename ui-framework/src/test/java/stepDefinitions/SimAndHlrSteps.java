package stepDefinitions;

import org.testng.Assert;
import core.ImsNetworkStubContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.SimAndHlrPage;
import pageObjects.CustomerCommunicationPage;
import java.util.Map;
import helper.ImsFetchMock;
import helper.ImsBrowserApiMock;
import utils.ScenarioContext;

public class SimAndHlrSteps {
    private final SimAndHlrPage simAndHlrPage =
            new SimAndHlrPage();
    private final CustomerCommunicationPage customerCommunicationPage =
            new CustomerCommunicationPage();

    @When("User opens SIM and HLR tab")
    public void user_opens_sim_and_hlr_tab() {

        simAndHlrPage.openSimAndHlrTab();
    }

    @When("User opens SIM Details")
    public void user_opens_sim_details() {
        simAndHlrPage.openSimDetails();
    }

    @Then("PUK1 View option should be displayed")
    public void puk1_view_option_should_be_displayed() {
        Assert.assertTrue(
                simAndHlrPage.isPuk1ViewOptionDisplayed(),
                "PUK1 View option is not displayed"
        );
    }

    @When("User selects View for PUK1")
    public void user_selects_view_for_puk1() {
        simAndHlrPage.openPuk1Authentication();
    }

    @When("User answers Yes to all SIM authentication questions")
    public void user_answers_yes_to_all_sim_authentication_questions() {
        simAndHlrPage.answerYesToAllAuthenticationQuestions();
    }

    @Then("PUK1 number should be displayed")
    public void puk1_number_should_be_displayed() {
        Assert.assertTrue(
                simAndHlrPage.isPuk1NumberDisplayed(),
                "A numeric PUK1 value was not displayed after successful authentication"
        );
    }
    @Then("all PIN and PUK numbers should be displayed")
    public void all_pin_and_puk_numbers_should_be_displayed() {
        Assert.assertTrue(
                simAndHlrPage.areAllPinPukNumbersDisplayed(),
                "One or more PIN/PUK numeric values were not displayed"
        );
    }
    @When("User opens HLR tab")
    public void user_opens_hlr_tab() {
        simAndHlrPage.openHlrTab();
    }
    @Then("IR Purge button should be visible and enabled")
    public void ir_purge_button_should_be_visible_and_enabled() {
        Assert.assertTrue(
                simAndHlrPage.isIrPurgeButtonVisibleAndEnabled(),
                "IR Purge button is not visible or enabled"
        );
    }
    @When("User selects IR Purge")
    public void user_selects_ir_purge() {
        simAndHlrPage.selectIrPurge();
    }
    @When("User submits the IR Purge order")
    public void user_submits_the_ir_purge_order() {
        simAndHlrPage.submitIrPurgeOrder();
    }
    @Then("IR Purge order success message should be displayed")
    public void ir_purge_order_success_message_should_be_displayed() {
        Assert.assertTrue(
                simAndHlrPage.isIrPurgeSuccessMessageDisplayed(),
                "IR Purge success message was not displayed"
        );
    }
    @Then("User closes the IR Purge confirmation popup")
    public void user_closes_the_ir_purge_confirmation_popup() {
        simAndHlrPage.closeIrPurgeConfirmationPopup();
    }

    //-------------------------glue methods for authentication failure-------------------------
    @When("User answers No to available SIM authentication questions")
    public void user_answers_no_to_available_sim_authentication_questions() {
        simAndHlrPage
                .answerNoToAvailableAuthenticationQuestions();
    }
    @Then("SIM authentication failure message should be displayed")
    public void sim_authentication_failure_message_should_be_displayed() {
        Assert.assertTrue(
                simAndHlrPage
                        .isSimAuthenticationFailureDisplayed(),
                "SIM authentication failure message was not displayed"
        );
    }
    @When("User closes SIM authentication failure popup")
    public void user_closes_sim_authentication_failure_popup() {
        simAndHlrPage
                .closeSimAuthenticationFailurePopup();
    }

    @When("User records PIN PUK communication validation start time")
    public void user_records_pin_puk_communication_validation_start_time() {
        customerCommunicationPage
                .recordPinPukNegativeFlowStartTime();
    }
    @Then("PIN PUK communication SMS should not be displayed for receiver {string}")
    public void pin_puk_communication_sms_should_not_be_displayed(
            String expectedReceiver) {
        Assert.assertTrue(
                customerCommunicationPage
                        .isPinPukCommunicationSmsNotDisplayed(
                                expectedReceiver
                        ),
                "PIN/PUK negative SMS validation failed "
                        + "for receiver: "
                        + expectedReceiver
        );
    }
    @Then("PIN and PUK values should not be displayed")
    public void pin_and_puk_values_should_not_be_displayed() {
        Assert.assertTrue(
                simAndHlrPage.arePinAndPukValuesNotDisplayed(),
                "One or more numeric PIN/PUK values were "
                        + "displayed after failed authentication"
        );
    }
    @When("User starts monitoring IMS details network calls")
    public void user_starts_monitoring_ims_details_network_calls() {
        simAndHlrPage.startImsNetworkMonitoring();
    }
    @Then("IMS details API should be invoked for MSISDN {string}")
    public void ims_details_api_should_be_invoked_for_msisdn(
            String expectedMsisdn) {
        Assert.assertTrue(
                simAndHlrPage
                        .validateImsDetailsApiInvocation(
                                expectedMsisdn
                        ),
                "IMS fetchImsDetails API was not invoked "
                        + "with the expected request data"
        );
    }
    @Then("IMS details API should be invoked for the searched customer")
    public void ims_details_api_should_be_invoked_for_searched_customer() {

        String expectedMsisdn =
                ScenarioContext.getSearchedMsisdn();

        Assert.assertTrue(
                simAndHlrPage
                        .validateImsDetailsApiInvocation(
                                expectedMsisdn
                        ),
                "IMS details API was not invoked "
                        + "for the searched customer"
        );
    }
    @Then("IMS details API response should contain PIN and PUK information")
    public void ims_details_api_response_should_contain_pin_and_puk_information() {
        Assert.assertTrue(
                simAndHlrPage
                        .validateImsDetailsPinPukResponse(),
                "IMS fetchImsDetails response did not contain "
                        + "valid PIN/PUK information"
        );
    }
    @When("User configures IMS details API to return invalid-detail response")
    public void user_configures_ims_details_api_to_return_invalid_detail_response() {
        simAndHlrPage
                .configureImsInvalidDetailsResponse();
    }
    @Then("IMS details API request should be invoked for MSISDN {string}")
    public void ims_details_api_request_should_be_invoked(
            String expectedMsisdn) {
        Assert.assertTrue(
                simAndHlrPage
                        .validateMockedImsDetailsRequest(
                                expectedMsisdn
                        ),
                "IMS fetchImsDetails request was not invoked "
                        + "with the expected resource information"
        );
    }
    @Then("IMS details API request should be invoked for the searched customer")
    public void ims_details_api_request_should_be_invoked_for_searched_customer() {

        String expectedMsisdn =
                ScenarioContext.getSearchedMsisdn();

        Assert.assertTrue(
                simAndHlrPage
                        .validateMockedImsDetailsRequest(
                                expectedMsisdn
                        ),
                "IMS fetchImsDetails request was not invoked "
                        + "for the searched customer"
        );
    }
    @Then("IMS details API should return HTTP status 404")
    public void ims_details_api_should_return_http_status_404() {
        Assert.assertTrue(
                simAndHlrPage
                        .isMockedImsDetails404Received(),
                "IMS fetchImsDetails mocked HTTP 404 "
                        + "response was not received"
        );
    }
    @Then("IMS invalid-detail response should be captured")
    public void ims_invalid_detail_response_should_be_captured() {
        Map<String, Object> evidence =
                ImsFetchMock.getEvidence();

        Assert.assertTrue(
                Boolean.TRUE.equals(
                        evidence.get("intercepted")
                ),
                "IMS invalid-detail request was not intercepted"
        );

        Assert.assertEquals(
                String.valueOf(
                        evidence.get("responseStatus")
                ),
                "404",
                "IMS invalid-detail status was not captured"
        );
    }
    @Then("IMS invalid-detail error should be displayed")
    public void ims_invalid_detail_error_should_be_displayed() {
        Assert.assertTrue(
                simAndHlrPage
                        .isImsInvalidDetailErrorDisplayed(),
                "CRM did not display the expected "
                        + "IMS invalid-detail error"
        );
    }
    @When("User answers Yes to SIM authentication questions for IMS failure validation")
    public void user_answers_yes_for_ims_failure_validation() {
        simAndHlrPage
                .answerYesToAuthenticationQuestionsForImsFailure();
    }

    @When("User closes IMS invalid-detail error popup")
    public void user_closes_ims_invalid_detail_error_popup() {
        simAndHlrPage
                .closeImsInvalidDetailsErrorPopup();
    }
    @Then("IMS details API should not be invoked")
    public void ims_details_api_should_not_be_invoked() {

        Assert.assertTrue(
                simAndHlrPage
                        .isImsDetailsApiNotInvoked(),
                "IMS fetchImsDetails API was unexpectedly "
                        + "invoked after customer authentication failed"
        );
    }
    @When("User answers Yes to SIM authentication questions for blocked PIN PUK validation")
    public void user_answers_yes_for_blocked_pin_puk_validation() {

        simAndHlrPage
                .answerYesToAuthenticationQuestionsForBlockedPinPuk();
    }
    @Then("PIN PUK should be blocked due to an open Handset or SIM Lost order")
    public void pin_puk_should_be_blocked_for_handset_or_sim_lost_order() {

        Assert.assertTrue(
                simAndHlrPage
                        .isPinPukBlockedForHandsetSimLostOrder(),
                "PIN/PUK blocking message was not displayed "
                        + "for the open Handset/SIM Lost order"
        );
    }
    @Then("User closes Handset or SIM Lost PIN PUK error popup")
    public void user_closes_handset_or_sim_lost_pin_puk_error_popup() {

        simAndHlrPage
                .closeHandsetSimLostPinPukErrorPopup();
    }
    @When("User configures IMS details API to return internal server error")
    public void user_configures_ims_details_api_to_return_internal_server_error() {

        simAndHlrPage
                .configureImsInternalServerErrorResponse();
    }
    @Then("IMS server-error request should be invoked for the searched customer")
    public void ims_server_error_request_should_be_invoked_for_searched_customer() {

        String expectedMsisdn =
                ScenarioContext.getSearchedMsisdn();

        Assert.assertTrue(
                simAndHlrPage
                        .validateMockedIms500Request(
                                expectedMsisdn
                        ),
                "Mocked IMS fetchImsDetails HTTP 500 "
                        + "request was not captured "
                        + "with the expected customer data"
        );
    }
    @Then("IMS details API should return HTTP status 500")
    public void ims_details_api_should_return_http_status_500() {

        Assert.assertTrue(
                simAndHlrPage
                        .isMockedImsDetails500Received(),
                "IMS fetchImsDetails mocked HTTP 500 "
                        + "response was not received"
        );
    }
    @Then("IMS server-error response should be captured")
    public void ims_server_error_response_should_be_captured() {

        Assert.assertTrue(
                simAndHlrPage
                        .validateIms500ErrorResponse(),
                "IMS mocked HTTP 500 response "
                        + "was not captured correctly"
        );
    }
    @Then("IMS server-error message should be displayed")
    public void ims_server_error_message_should_be_displayed() {

        Assert.assertTrue(
                simAndHlrPage
                        .isImsServerErrorMessageDisplayed(),
                "CRM did not display the expected "
                        + "IMS HTTP 500 error message"
        );
    }
    @Then("User closes IMS server-error popup")
    public void user_closes_ims_server_error_popup() {

        simAndHlrPage
                .closeImsServerErrorPopup();
    }
    @Then("IR Purge Order ID should be captured")
    public void ir_purge_order_id_should_be_captured() {

        Assert.assertTrue(
                simAndHlrPage.captureIrPurgeOrderId(),
                "Generated IR Purge Order ID "
                        + "was not captured from the success popup"
        );
    }

}

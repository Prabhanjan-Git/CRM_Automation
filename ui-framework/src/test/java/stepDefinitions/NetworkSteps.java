package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.NetworkPage;
import core.LoggerUtils;

public class NetworkSteps {

    private final NetworkPage networkPage =
            new NetworkPage();

    @When("User searches for Network guided journey using {string}")
    public void user_searches_for_network_guided_journey_using(
            String searchText) {

        networkPage.searchForNetworkJourney(
                searchText
        );
    }

    @When("User selects Voice from guided journey search suggestions")
    public void user_selects_voice_from_guided_journey_search_suggestions() {

        networkPage.selectVoiceSearchSuggestion();
    }

    @Then("Network journey should be displayed in guided journey options")
    public void network_journey_should_be_displayed_in_guided_journey_options() {

        Assert.assertTrue(
                networkPage
                        .isNetworkJourneyDisplayed(),
                "Network journey was not displayed "
                        + "in the guided journey options"
        );
    }

    @When("User opens Network guided journey")
    public void user_opens_network_guided_journey() {

        networkPage.openNetworkGuidedJourney();
    }

    @Then("HLR Status should be displayed in Network pre-checks")
    public void hlr_status_should_be_displayed_in_network_pre_checks() {

        Assert.assertTrue(
                networkPage
                        .isHlrStatusDisplayed(),
                "HLR Status was not displayed "
                        + "in Network pre-checks"
        );
    }

    @Then("{string} should display a {string} indicator")
    public void network_field_should_display_expected_indicator(
            String fieldName,
            String expectedColour) {

        Assert.assertTrue(
                networkPage.validateNetworkIndicator(
                        fieldName,
                        expectedColour
                ),
                fieldName
                        + " did not display the expected "
                        + expectedColour
                        + " indicator"
        );
    }

    @When("User continues from Network pre-checks")
    public void user_continues_from_network_pre_checks() {

        networkPage
                .continueFromNetworkPreChecks();
    }

    @Then("Network Complaint form should be displayed")
    public void network_complaint_form_should_be_displayed() {

        Assert.assertTrue(
                networkPage
                        .isNetworkComplaintFormDisplayed(),
                "Network Complaint form was not displayed "
                        + "with the expected classification"
        );
    }

    @When("User enters Network Symbol as {string}")
    public void user_enters_network_symbol_as(
            String networkSymbol) {

        networkPage.enterNetworkSymbol(
                networkSymbol
        );
    }
    @When("User submits Network Complaint")
    public void user_submits_network_complaint() {

        networkPage
                .submitNetworkComplaint();
    }
    @Then("Network Complaint should be submitted successfully")
    public void network_complaint_should_be_submitted_successfully() {

        Assert.assertTrue(
                networkPage
                        .isNetworkComplaintSubmittedSuccessfully(),
                "Network Complaint was not submitted successfully"
        );
    }
    @Then("Network Complaint SR number should be captured")
    public void network_complaint_sr_number_should_be_captured() {

        Assert.assertTrue(
                networkPage
                        .captureNetworkComplaintSrNumber(),
                "Network Complaint SR number "
                        + "was not captured"
        );
    }
    @Then("User closes Network Complaint success popup")
    public void user_closes_network_complaint_success_popup() {

        networkPage
                .closeNetworkComplaintSuccessPopup();
    }
    @Then("User returns from Guided Journey using Home")
    public void user_returns_from_guided_journey_using_home() {

        networkPage
                .returnFromGuidedJourneyUsingHome();
    }
    @When("User opens SR History for Network Complaint validation")
    public void user_opens_sr_history_for_network_complaint_validation() {

        networkPage
                .openSrHistoryForNetworkValidation();
    }
    @Then("Both created Network Complaint SRs should be displayed in SR History")
    public void both_created_network_complaint_srs_should_be_displayed_in_sr_history() {

        Assert.assertTrue(
                networkPage
                        .areBothNetworkComplaintSrsDisplayed(),
                "Both created Network Complaint SRs "
                        + "were not displayed in SR History"
        );
    }
    @Then("Network Validation section should be displayed")
    public void network_validation_section_should_be_displayed() {

        Assert.assertTrue(
                networkPage
                        .isNetworkValidationSectionDisplayed(),
                "Network Validation section was not displayed"
        );
    }
    @Then("{string} should be displayed in Network pre-checks")
    public void field_should_be_displayed_in_network_pre_checks(
            String fieldName) {

        Assert.assertTrue(
                networkPage
                        .isNetworkPreCheckFieldDisplayed(
                                fieldName
                        ),
                fieldName
                        + " was not displayed "
                        + "in Network pre-checks"
        );
    }
    @Then("Latest created Network SR should be displayed in SR History")
    public void latest_created_network_sr_should_be_displayed_in_sr_history() {

        Assert.assertTrue(
                networkPage
                        .isLatestNetworkSrDisplayedInHistory(),
                "Latest created Network SR "
                        + "was not displayed in SR History"
        );
    }
    @When("User opens latest created Network SR details")
    public void user_opens_latest_created_network_sr_details() {

        networkPage
                .openLatestNetworkSrDetails();
    }
    @Then("Created Network SR category should be {string}")
    public void created_network_sr_category_should_be(
            String expectedCategory) {

        Assert.assertTrue(
                networkPage
                        .isCreatedNetworkSrCategory(
                                expectedCategory
                        ),
                "Created Network SR category "
                        + "did not match "
                        + expectedCategory
        );
    }


    @Then("Created Network SR should display category {string}, type {string}, sub type {string} and sub sub type {string}")
    public void created_network_sr_should_display_details(
            String category,
            String type,
            String subType,
            String subSubType) {

        Assert.assertTrue(
                networkPage.validateNetworkSrDetails(
                        category,
                        type,
                        subType,
                        subSubType
                ),
                "Created Network SR classification "
                        + "did not match expected values"
                        + " | Expected category: "
                        + category
                        + " | Expected type: "
                        + type
                        + " | Expected sub-type: "
                        + subType
                        + " | Expected sub-sub-type: "
                        + subSubType
        );
    }

    @Then("Data Quota and PayG Status section should be displayed")
    public void data_quota_and_payg_status_section_should_be_displayed() {

        Assert.assertTrue(
                networkPage
                        .isNetworkSectionDisplayed(
                                "Data Quota & PayG Status"
                        ),
                "Data Quota & PayG Status section "
                        + "was not displayed"
        );
    }
    @Then("{string} indicator state should be logged")
    public void indicator_state_should_be_logged(
            String fieldName) {

        networkPage.logNetworkIndicatorState(
                "Data Quota & PayG Status",
                fieldName
        );
    }
    @Then("Network Enquiry form should be displayed")
    public void network_enquiry_form_should_be_displayed() {

        Assert.assertTrue(
                networkPage
                        .isNetworkEnquiryFormDisplayed(),
                "Network Enquiry form was not displayed"
        );
    }
    @When("User submits Network Enquiry")
    public void user_submits_network_enquiry() {

        networkPage.submitNetworkEnquiry();
    }
    @Then("Network Enquiry should be submitted successfully")
    public void network_enquiry_should_be_submitted_successfully() {

        Assert.assertTrue(
                networkPage
                        .isNetworkSrSubmittedSuccessfully(),
                "Network Enquiry was not submitted successfully"
        );
    }
    @Then("Network SR number should be captured")
    public void network_sr_number_should_be_captured() {

        Assert.assertTrue(
                networkPage
                        .captureNetworkSrNumber(),
                "Network SR number was not captured"
        );
    }
    @Then("User closes Network SR success popup")
    public void user_closes_network_sr_success_popup() {

        networkPage.closeNetworkSrSuccessPopup();
    }
    @When("User opens SR History for Network validation")
    public void user_opens_sr_history_for_network_validation() {

        networkPage
                .openSrHistoryForNetworkValidation();
    }

}

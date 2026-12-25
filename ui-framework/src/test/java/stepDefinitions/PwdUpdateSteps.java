package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.PwdUpdatePage;

public class PwdUpdateSteps {

    private final PwdUpdatePage pwdUpdatePage =
            new PwdUpdatePage();

    @When("User searches for Update Profile guided journey using {string}")
    public void user_searches_for_update_profile_guided_journey(
            String searchText) {

        pwdUpdatePage
                .searchForUpdateProfileJourney(
                        searchText
                );
    }

    @When("User selects Update Profile from search suggestions")
    public void user_selects_update_profile_from_search_suggestions() {

        pwdUpdatePage
                .selectUpdateProfileSuggestion();
    }

    @Then("Update Profile guided journey options should be displayed")
    public void update_profile_guided_journey_options_should_be_displayed() {

        Assert.assertTrue(
                pwdUpdatePage
                        .areUpdateProfileJourneyOptionsDisplayed(),
                "Update Profile guided journey options "
                        + "were not displayed"
        );
    }

    @When("User opens PWD Update guided journey")
    public void user_opens_pwd_update_guided_journey() {

        pwdUpdatePage
                .openPwdUpdateJourney();
    }

    @When("User answers Yes to all PWD Update security questions")
    public void user_answers_yes_to_all_pwd_update_security_questions() {

        pwdUpdatePage
                .answerYesToAllPwdSecurityQuestions();
    }

    @Then("PWD Category Change request form should be displayed")
    public void pwd_category_change_request_form_should_be_displayed() {

        Assert.assertTrue(
                pwdUpdatePage
                        .isPwdCategoryChangeFormDisplayed(),
                "PWD Category Change request form "
                        + "was not displayed"
        );
    }

    @When("User selects PwD Flag as {string}")
    public void user_selects_pwd_flag_as(
            String value) {

        pwdUpdatePage.selectPwdDropdownValue(
                "PwD Flag",
                value
        );
    }

    @When("User enters Percentage of Disability as {string}")
    public void user_enters_percentage_of_disability_as(
            String value) {

        pwdUpdatePage.enterPwdInput(
                "Percentage of Disability",
                value
        );
    }

    @When("User enters the searched customer number as Calling Contact number")
    public void user_enters_searched_customer_as_calling_contact_number() {

        pwdUpdatePage
                .enterSearchedCustomerAsCallingContact();
    }

    @Then("PWD document upload section should be displayed")
    public void pwd_document_upload_section_should_be_displayed() {

        Assert.assertTrue(
                pwdUpdatePage
                        .isPwdUploadSectionDisplayed(),
                "PWD document upload section "
                        + "was not displayed"
        );
    }

    @Then("PWD document upload configuration should be logged")
    public void pwd_document_upload_configuration_should_be_logged() {

        pwdUpdatePage
                .logPwdUploadConfiguration();
    }

    @When("User chooses document {string} for PWD upload")
    public void user_chooses_document_for_pwd_upload(
            String fileName) {

        pwdUpdatePage.choosePwdDocument(
                fileName
        );
    }

    @When("User uploads the selected PWD document")
    public void user_uploads_the_selected_pwd_document() {

        pwdUpdatePage
                .uploadSelectedPwdDocument();
    }

    @Then("Uploaded PWD document {string} should be displayed")
    public void uploaded_pwd_document_should_be_displayed(
            String fileName) {

        Assert.assertTrue(
                pwdUpdatePage
                        .isUploadedPwdDocumentDisplayed(
                                fileName
                        ),
                "Uploaded PWD document was not displayed"
                        + " | File: "
                        + fileName
        );
    }

    @Then("PWD Update Submit button should be enabled")
    public void pwd_update_submit_button_should_be_enabled() {

        Assert.assertTrue(
                pwdUpdatePage
                        .isPwdUpdateSubmitButtonEnabled(),
                "PWD Update Submit button was not enabled"
        );
    }

    @When("User submits the PWD Update request")
    public void user_submits_the_pwd_update_request() {

        pwdUpdatePage
                .submitPwdUpdateRequest();
    }
}

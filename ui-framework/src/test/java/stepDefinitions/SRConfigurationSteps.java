package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.SRConfigurationPage;
import core.LoggerUtils;
import utils.Utils;

public class SRConfigurationSteps {

    private SRConfigurationPage srConfigPage = new SRConfigurationPage();

    @When("User opens SR Configuration from Admin module")
    public void user_opens_sr_configuration_from_admin_module() {
        srConfigPage.openSrConfigurationFromAdminModule();
    }

    @When("User opens SR Configuration setup page")
    public void user_opens_sr_configuration_setup_page() {
        srConfigPage.openSrConfigurationSetupPage();
    }

    @When("User selects SR Category as {string}")
    public void user_selects_sr_category_as(String category) {
        srConfigPage.selectSrCategory(category);
    }

    @When("User selects SR Type as {string}")
    public void user_selects_sr_type_as(String type) {
        srConfigPage.selectSrType(type);
    }

    @When("User selects SR Sub Type as {string}")
    public void user_selects_sr_sub_type_as(String subType) {
        srConfigPage.selectSrSubType(subType);
    }

    @When("User selects SR Sub Sub Type as {string}")
    public void user_selects_sr_sub_sub_type_as(String subSubType) {
        srConfigPage.selectSrSubSubType(subSubType);
    }

    @When("User selects FLC type as {string}")
    public void user_selects_flc_type_as(String flcType) {
        srConfigPage.selectFlcType(flcType);
    }

    @When("User selects Is FLC Applicable as {string}")
    public void user_selects_is_flc_applicable_as(String value) {
        srConfigPage.selectIsFlcApplicable(value);
    }

    @When("User adds NFLC details with state {string}, primary queue {string}, TAT {string}, applicable value {string}, outcome {string}, allowed SLA extra hours {string} and maximum extension count {string}")
    public void user_adds_nflc_details(
            String state,
            String primaryQueue,
            String tat,
            String applicableValue,
            String outcome,
            String allowedSlaExtraHours,
            String maximumExtensionCount) {

        srConfigPage.addNflcDetails(
                state,
                primaryQueue,
                tat,
                applicableValue,
                outcome,
                allowedSlaExtraHours,
                maximumExtensionCount
        );
    }

    @When("User submits SR Configuration")
    public void user_submits_sr_configuration() {
        srConfigPage.submitSrConfiguration();
    }

    @Then("SR Configuration should be sent for approval successfully")
    public void sr_configuration_should_be_sent_for_approval_successfully() {
        Assert.assertTrue(
                srConfigPage.isSrConfigurationSentForApproval(),
                "SR Configuration success message was not displayed"
        );

        srConfigPage.closeSuccessPopup();
    }

    @When("User opens SR Configuration Checker View")
    public void user_opens_sr_configuration_checker_view() {
        srConfigPage.openSrConfigurationBreadcrumb();
        srConfigPage.openSrConfigurationCheckerView();
    }

    @When("User approves the recently created SR Configuration for category {string}, type {string}, sub type {string} and sub sub type {string}")
    public void user_approves_recently_created_sr_configuration(
            String category,
            String type,
            String subType,
            String subSubType) {

        srConfigPage.approveLatestMatchingSRConfiguration(
                category,
                type,
                subType,
                subSubType
        );
    }

    @Then("SR Configuration approval should be saved successfully")
    public void sr_configuration_approval_should_be_saved_successfully() {
        Assert.assertTrue(
                srConfigPage.isApprovalSavedSuccessfully(),
                "SR Configuration approval was not saved successfully"
        );
        Utils.clickOkIfDisplayed();
    }
    @When("User enters Duplicate Check DFF Number as {string}")
    public void user_enters_duplicate_check_dff_number_as(
            String value) {

        srConfigPage.enterDuplicateCheckDffNumber(value);
    }
    
}

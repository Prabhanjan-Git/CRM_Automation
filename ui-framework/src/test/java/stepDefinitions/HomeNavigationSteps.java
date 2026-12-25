package stepDefinitions;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import base.DriverFactory;
import core.Action;
import core.Assertion;
import core.LoggerUtils;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AdminObject;
import pageObjects.Customer360Page;
import pageObjects.agentonboarding.HomePage;
import pageObjects.agentonboarding.ProfilePage;
import utils.ConfigReader;
import utils.Constants;
import utils.Constants.NavActionType;
import utils.FileUploadUtils;
import utils.ProfileMenuUtils;
import utils.ScenarioContext;
import utils.TestDataReader;
import utils.Utils;
import validation.OrderViewValidator;
import validation.SrDetailsValidator;
import validation.ValidationEngine;

public class HomeNavigationSteps {

    HomePage homePage = new HomePage();
    ProfilePage profilePage = new ProfilePage();
    Customer360Page customer360Page = new Customer360Page();
    AdminObject admin = new AdminObject();

    @When("User searches customer using {string}")
    public void user_searches_customer_using(String string) {

        Utils.navAction(NavActionType.SEARCH, string);
    }



    @When("User searches fields {string}")
    public void user_searches_fields(String input) {
        String msisdn = TestDataReader.getString(input);
        Utils.navAction(NavActionType.SEARCH, msisdn);

    }

    @Then("Different Circle popup should be displayed and user clicks OK")
    public void different_circle_popup_should_be_displayed_and_user_clicks_ok() {

        homePage .validateDifferentCirclePopupAndClickOk();
    }



    @Given("User is on Customer360 Dashboard")
    public void user_is_on_customer360_dashboard() {
        Utils.navAction(NavActionType.SEARCH, "9878998345");
    }

    @Then("User is on Customer360 Dashboard by search")
    public void user_is_on_customer360_dashboard_by_search() {

    }


    @Then("User is on {string} page")
    public void userIsOnPage(String page) {

        switch (page.toUpperCase()) {

            case "CUSTOMER360":
//                customer360Page.validateCustomer360Page();
                break;

            case "SR":
                SrDetailsValidator.validateSrScreen();
                break;

            case "ORDER":
                OrderViewValidator.validateOrderScreen();
                break;

            default:
                throw new IllegalArgumentException(
                        "Unsupported page: " + page);
        }
    }


    @Then("User is on SR Page")
    public void user_is_on_sr_page() {
       SrDetailsValidator.validateSrScreen();
    }


    @Then("User is on Order Page")
    public void user_is_on_order_page() {
        OrderViewValidator.validateOrderScreen();
    }


    @When("User searches customer using number {string}")
    public void user_searches_customer_using_number(String msisdn) {

        homePage.enterCustomerNumber(msisdn);
    }

    //--------------------adding a new step for JSON keys:---------------------------
    @When("User searches customer using test data {string}")
    public void user_searches_customer_using_test_data(
            String testDataPath) {

        String msisdn =
                TestDataReader.getString(
                        testDataPath
                );

        ScenarioContext.setSearchedMsisdn(
                msisdn
        );

        LoggerUtils.info(
                "Searching customer using test data"
                        + " | Test data key: "
                        + testDataPath
                        + " | MSISDN available: true"
        );

        homePage.enterCustomerNumber(
                msisdn
        );
    }

    /*
     * =============================================================================
     * ================================== Scenario: (4) Verify that the user is able
     * to search a invalid customer number
     * =============================================================================
     * ==================================
     */
    @And("User enters a  invalid number and search it")
    public void user_enters_invalid_number() {

        homePage.enterCustomerNumber(Constants.INVALID_PHONE_NUMBER);

    }

    @Then("popup with correct error message will appear")
    public void display_validation_message() {
        boolean result = homePage.validateMsg(Constants.INVALID_PHONE_NUMBER);
        Assertion.assertTrue(result, "correct validation msg is shown to user");
    }

    /*
     * =============================================================================
     * ================================== Scenario: (5)Verify that the Customer 360
     * view is displayed properly
     * =============================================================================
     * ==================================
     */
    @And("User enters a number and search it")
    public void user_enters_a_number() {

        homePage.enterCustomerNumber(Constants.userNumber);

    }

    @Then("User clicks on search button")
    public void user_clicks_search_button() {
        homePage.clickSearchButton();
    }

    @And("User is on customer 360 view")
    public void user_is_on_customer360() {
//        customer360Page.isCustomer360Displayed();
        // placeholder
    }

    /*
     * =============================================================================
     * ================================== Scenario: (6)User is Navigating to Queue
     * module
     * =============================================================================
     * ==================================
     */

    @Given("User clicks on queue module")
    public void user_clicks_on_queue_module() {
        homePage.clickQueue();
    }

    /*
     * =============================================================================
     * ================================== Scenario: (6)User is Navigating to Admin
     * module
     * =============================================================================
     * ==================================
     */

    @Given("User clicks on admin module")
    public void user_clicks_on_admin_module() {
        homePage.clickAdmin();
    }

    @Then("User navigates to admin module")
    public void user_navigates_to_admin_module() {
        Assert.assertTrue(admin.areAllMenuItemsVisible());
    }

    @Given("User is loggined as Store Agent")
    public void user_login_as_store_agent() {
        homePage.clickMyProfile();
        homePage.switchRoleToStoreAgent();

        Assert.assertTrue(homePage.isRoleChanged());
    }

    @And("User navigate to Bulk Lead Generation")
    public void user_navigate_to_bulk_lead_generation() {
//        Utils.selectMenuSubmenu(admin.bulkCategory, admin.bulkLeadGeneration);
    }

    @And("User is on upload file page")
    public void user_is_on_upload_file_page() {
        Assert.assertTrue(admin.isUploadFileMenuVisible());
    }

    @When("User Upload file")
    public void user_upload_file() {
        FileUploadUtils.uploadXlsxWithTimestamp(admin.fileUploadInput, Constants.BULK_LEAD_FILE);

    }

    @And("File is ready to submit")
    public void file_ready_to_submit() {
        Assert.assertTrue(admin.isFileReadyToSubmit());
    }

//    ================================================================================================================
//                                    Scenario: User Click on profile button
//    ================================================================================================================

    @When("User Click on profile button")
    public void click_on_profile() {
        homePage.clickMyProfile();
    }

    @And("User Click on Update KBA")
    public void click_on_update_kba() {
        homePage.updateKBA();
    }

    @And("Update KBA pop-up displayed")
    public void validate_dynamic_kba_screen() {
        Assert.assertTrue(homePage.validateDynamicKbaScreen());
    }

    @And("User close KBA popup")
    public void close_kba_modal() {
        homePage.closeKBAModal();
    }

    @And("User clicks on Change Password")
    public void click_on_change_password() {
        homePage.changePassword();
    }

    @Then("Change password popup should display")
    public void is_popup_displayed() {
        Assert.assertTrue(homePage.isModalDisplayed());
    }

    @And("Close the change password modal")
    public void close_modal() {
        homePage.closeModal();
    }

    @And("User click on Switch Group")
    public void click_on_switch_group() {
        homePage.switchGroup();
    }

    @And("User Select group to switch")
    public void user_select_group_to_switch() {
        homePage.switchGroupOptions();
    }

    @Then("User Postion is changed")
    public void is_user_position_changed() {
        Assert.assertTrue(homePage.isPositionChanged());
        if (homePage.isPositionChanged())
            LoggerUtils.info("Switch group changed ");
        else
            LoggerUtils.info("Failed to change group");
    }

    @And("User click on Switch Role and select the desired role")
    public void switch_role() {
        homePage.clickMyProfile();
        homePage.switchRoleToStoreAgent();
    }

    @Then("User Role is changed")
    public void is_user_role_changed() {
        Assert.assertTrue(homePage.isRoleChanged());
        if (homePage.isPositionChanged())
            LoggerUtils.info("role changed ");
        else
            LoggerUtils.info("Failed to change role");

    }

    @And("User click on logout")
    public void logout() {
        homePage.logout();
    }

    @Then("User should Logout")
    public void is_user_logout() {
//        homePage.isLogout;
    }

    @Given("User is navigated to customer360")
    public void user_is_navigated_to_customer360() {
        homePage.enterCustomerNumber(Constants.userNumber);
        homePage.clickSearchButton();
        customer360Page.isCustomer360Displayed();
    }

    @Then("User should be redirected to home page")
    public void user_should_be_redirected_to_home_page() {

        Assert.assertTrue(customer360Page.isHomePageDisplayed(),
                "User was not redirected to Home page after ending interaction");
    }

    /*
     * ==================================================================== Agent
     * Authentication
     * =====================================================================
     */

    @Given("User is logged into CRM application")
    public void user_is_logged_into_crm_application() {

    }



    @When("User selects {string}")
    public void user_selects(String option) {

        ProfileMenuUtils.selectOption(option);
    }

    @Then("User should be redirected to Login page")
    public void user_should_be_redirected_to_login_page() {

        homePage.verifyLoginPageDisplayed();
    }

    @When("User presses browser back button")
    public void user_presses_browser_back_button() {

        DriverFactory.getDriver().navigate().back();
    }

    @Then("User should not be able to access previously visited pages")
    public void user_should_not_be_able_to_access_previously_visited_pages() {

        homePage.verifySessionTerminated();
    }

    @Then("User should remain on Login page")
    public void user_should_remain_on_login_page() {

        homePage.verifyLoginPageDisplayed();
    }


    /*
     * ==================================================================================================
     *                                     Profile
     * =================================================================================================
     */
    @Then("User name should match logged in user")
    public void user_name_should_match_logged_in_user() {

        profilePage.verifyUserNameDisplayed();
    }

    @Then("Circle information should be displayed correctly")
    public void circle_information_should_be_displayed_correctly() {

        profilePage.verifyCircleDisplayed();
    }

    @Then("Assigned roles should be displayed correctly")
    public void assigned_roles_should_be_displayed_correctly() {

        profilePage.verifyAssignedRolesDisplayed();
    }

    @Then("Last login details should be displayed")
    public void last_login_details_should_be_displayed() {

        profilePage.verifySessionSinceDisplayed();
    }

    @When("User refreshes browser")
    public void user_refreshes_browser() {

        Action.refreshPage();
    }

    @Then("Profile page should load successfully")
    public void profile_page_should_load_successfully() {

        profilePage.verifyProfileLoaded();
    }

    @When("User stores profile details")
    public void user_stores_profile_details() {

        profilePage.storeProfileDetails();
    }

    @Then("Profile information should remain unchanged")
    public void profile_information_should_remain_unchanged() {

        profilePage.verifyProfileDetailsPersisted();
    }

    @When("User tries to access another user's profile URL")
    public void user_tries_to_access_another_users_profile_url() {

        profilePage.accessAnotherUserProfile();
    }

    @Then("Unauthorized access message should be displayed")
    public void unauthorized_access_message_should_be_displayed() {

        profilePage.verifyUnauthorizedAccess();
    }



    @Given("User is logged into CRM")
    public void user_is_logged_into_crm() {

    }

    @When("User opens profile Menu")
    public void user_opens_profile_menu() {
        ProfileMenuUtils.openProfileMenu();
    }


    @Then("Employee ID should be read only")
    public void employee_id_should_be_read_only() {

    }

    @When("User switches position to {string}")
    public void user_switches_position_to(String position) {

        LoggerUtils.info(
                "Switching user position to : " + position);

        ProfileMenuUtils.selectSubOption(
                "Switch Position",
                position);

        LoggerUtils.info(
                "Position switched successfully : " + position);
    }

    @Then("Profile menu should remain accessible")
    public void profile_menu_should_remain_accessible() {

        profilePage.verifyProfileMenuAccessible();
    }

    @When("User logs out")
    public void user_logs_out() {

        LoggerUtils.info("Logging out user");

        ProfileMenuUtils.selectOption("Log Out");

        LoggerUtils.info("Logout completed");
    }

    @When("User logs in again")
    public void user_logs_in_again() {

        LoggerUtils.info("Logging in again");

        String username =
                ConfigReader.get("username");

        String password =
                ConfigReader.get("password");

        String answer =
                ConfigReader.get("securityAnswer");


        Utils.loginToCRMPortalWithCredentials(username, password, answer);

        LoggerUtils.info(
                "User logged in successfully");
    }

    @When("User tries to access an invalid profile URL")
    public void user_tries_to_access_an_invalid_profile_url() {

        profilePage.accessInvalidProfileUrl();
    }

    @Then("Error page should be displayed")
    public void error_page_should_be_displayed() {

        profilePage.verify404ErrorDisplayed();
    }


    /*
     * ===================================================================================================
     *                 KPI
     * ==================================================================================================
     */
    @Given("User is on Dashboard")
    public void user_is_on_dashboard() {

    }

    @Given("User navigates to {string} tab")
    public void user_navigates_to_tab(String string) {
        homePage.    openTransactionTab();
    }

    @When("User searches SR grid using {string}")
    public void user_searches_sr_grid_using(String value) {
        homePage.searchRecord(value);
    }

    @Then("Matching records should be displayed")
    public void matching_records_should_be_displayed() {
        homePage.validateSearchResults(
                "9878529179");
    }

    private String sortedColumn;

    @When("User sorts grid by {string}")
    public void user_sorts_grid_by(String column) {

        sortedColumn = column;

        homePage.sortColumn(column);
    }


    @Then("Records should be sorted in ascending order")
    public void records_should_be_sorted_in_ascending_order() {

        homePage.verifyAscendingSorting(
                sortedColumn);
    }
    @Then("Records should be sorted in descending order")
    public void records_should_be_sorted_in_descending_order() {

        homePage.verifyDescendingSorting(
                sortedColumn);
    }

    @Then("Default rows per page should be {string}")
    public void default_rows_per_page_should_be(String string) {
        // Write code here that turns the phrase above into concrete actions
//        throw new io.cucumber.java.PendingException();
    }

    @When("User selects rows per page as {string}")
    public void user_selects_rows_per_page_as(String value) {
        homePage.selectRowsPerPage(value);
    }

    @Then("Maximum {int} records should be displayed")
    public void maximum_records_should_be_displayed(Integer expectedRows) {

        homePage.verifyMaximumRecordsDisplayed(
                expectedRows);
    }

    @When("User clicks Next Page")
    public void user_clicks_next_page() {
        homePage.clickNextPage();
    }

    @Then("Next page records should be displayed")
    public void next_page_records_should_be_displayed() {

        homePage.verifyNextPageDisplayed();
    }

    @When("User clicks Previous Page")
    public void user_clicks_previous_page() {
        homePage.clickPreviousPage();
    }

    @Then("Previous page records should be displayed")
    public void previous_page_records_should_be_displayed() {

        homePage.verifyPreviousPageDisplayed();
    }


    @When("User applies status filter {string}")
    public void user_applies_status_filter(String string) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @Then("Only Open SR records should be displayed")
    public void only_open_sr_records_should_be_displayed() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @When("User opens column preferences")
    public void user_opens_column_preferences() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @When("User hides column {string}")
    public void user_hides_column(String string) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @When("User saves preferences")
    public void user_saves_preferences() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @Then("Column {string} should not be displayed")
    public void column_should_not_be_displayed(String string) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @When("User refreshes page")
    public void user_refreshes_page() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @Then("Column {string} should remain hidden")
    public void column_should_remain_hidden(String string) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @When("User clicks View Detail")
    public void user_clicks_view_detail() {
        homePage.clickViewDetail();
    }

    @Then("User should navigate to SR Detail Listing page")
    public void user_should_navigate_to_sr_detail_listing_page() {
        homePage.verifySRDetailsPage();
    }

    @Then("check audit log in db")
    public void check_audit_log_in_db() {
       homePage.checkAuditLogInDB();
    }

    @When("Error Msg should display {string}")
    public void error_msg_should_display(String error) {
        Assertion.assertTrue(
                    ValidationEngine.validatePopupMessage(error),
                    "invalid error msg" + error
                );

    }
    @When("User searches the previously searched customer again")
    public void user_searches_the_previously_searched_customer_again() {

        String msisdn =
                ScenarioContext.getSearchedMsisdn();

        homePage.enterCustomerNumber(
                msisdn
        );

        LoggerUtils.info(
                "Previously searched customer searched again"
                        + " | MSISDN available: true"
        );
    }
    @When("User searches the following customers and logs profile details")
    public void user_searches_customers_and_logs_profile_details(
            DataTable dataTable) {

        List<Map<String, String>> customerRows =
                dataTable.asMaps(
                        String.class,
                        String.class
                );

        LoggerUtils.info(
                "Starting customer profile data discovery"
                        + " | Customer count: "
                        + customerRows.size()
        );

        for (int index = 0;
                index < customerRows.size();
                index++) {

            String msisdn =
                    customerRows.get(index)
                            .get("MSISDN");

            if (msisdn == null
                    || msisdn.isBlank()) {

                throw new IllegalArgumentException(
                        "MSISDN is blank"
                                + " | Row number: "
                                + (index + 1)
                );
            }

            String normalizedMsisdn =
                    msisdn.trim();

            LoggerUtils.info(
                    "Starting customer profile lookup"
                            + " | Customer number: "
                            + (index + 1)
                            + " of "
                            + customerRows.size()
                            + " | MSISDN: "
                            + normalizedMsisdn
            );

            homePage.searchCustomerAndLogProfileDetails(
                    normalizedMsisdn
            );
        }

        LoggerUtils.info(
                "Customer profile data discovery completed"
                        + " | Customers processed: "
                        + customerRows.size()
        );
    }



    /*
     * ==============================================================================
     *                     ADV SEARCH
     * ==============================================================================
     */
    @Given("User click on Advance Search")
    public void user_click_on_advance_search() {

        homePage.clickAdvanceSearch();
    }

    @When("User searches advance field {string} with value {string}")
    public void user_searches_advance_field_with_value(
            String fieldType,
            String value) {

        String custNo = TestDataReader.getString(value);


        homePage.searchByAdvanceField(
                fieldType,
                custNo);
    }

    @When("User opens Desired Page for {string}")
    public void user_opens_desired_page_for(String value) {
        String custNo = TestDataReader.getString(value);
         homePage.validateSearchResultsPage(custNo);
    }


    @Then("Respective error message should be displayed {string}")
    public void respective_error_message_should_be_displayed(String value) {

        String custNo = TestDataReader.getString(value);
        ValidationEngine.validateCustomerNotFoundPopup(custNo);

    }



    @Then("User redirect to cust Page {string}")
    public void user_redirect_to_cust_page(String value) {
        String custNo = TestDataReader.getString(value);

    }



    @Then("Result not found message should be displayed for {string}")
    public void result_not_found_message_should_be_displayed_for(String field) {
        String expectedMessage;

        switch (field.toUpperCase()) {

        case "REG_EMAIL":
            expectedMessage =
                    "No details found for email invalid@test.com";
            break;

        case "ENTERPRISE_CODE":
            expectedMessage =
                    "Unable to fetch customer details";
            break;

        case "BAN":
            expectedMessage =
                    "Numeric only";
            break;

        case "SIM":
            expectedMessage =
                    "SIM is not mapped to any MSISDN";
            break;

        case "SR_ORDER":
            expectedMessage =
                    "Customer not found for SR999999999 !";
            break;

        case "INVOICE":
            expectedMessage =
                    "Customer not found for INV999999999 !";
            break;

        case "LEAD_ID":
            expectedMessage =
                    "Customer not found for LEAD999999 !";
            break;

        case "ALT_MOBILE":
        case "MSISDN":
            expectedMessage =
                    "Customer Not found for 9999999999";
            break;

        default:
            throw new IllegalArgumentException(
                    "Unsupported field : " + field);
        }

        ValidationEngine .validateErrorPopup(expectedMessage);
    }





}

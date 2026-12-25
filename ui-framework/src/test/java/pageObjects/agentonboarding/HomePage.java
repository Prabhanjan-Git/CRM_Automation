package pageObjects.agentonboarding;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.BasePage;
import base.DriverFactory;
import core.Action;
import core.Assertion;
import core.LoggerUtils;
import core.Wait;
import db.PostPaidCrmDAO;
import model.UserAuditLog;
import utils.Constants.NavActionType;
import utils.ScenarioContext;
import utils.Utils;
import validation.ValidationEngine;
import validationMsg.SearchMsg;

public class HomePage extends BasePage {

//===============================================================================================
//                                    Variables
//===============================================================================================
    private String storedPositionDetails;

//===============================================================================================
//                                Locators
//===============================================================================================
//    private By searchInput = By
//            .xpath("//div[@class='mx-2 top-nav-bar-search-mobile d-lg-none']//input[@id='searchNumber']");
    By searchInput = By.cssSelector("input.crm-search-input#searchNumber");

    private By searchButton = By
            .xpath("//div[contains(@class,'top-nav-bar-search-wrap')]//span[contains(@class, 'searchIcon')]");
    private By QueueClick = By.id("mblty-top-nav-bar-tab-Queue");
    private By AdminClick = By.id("mblty-top-nav-bar-tab-Admin");
    private By myProfile = By.xpath("//button[contains(@class,'nav-agent-name-menu')]");

    private final By modal = By.cssSelector("div.modal.show[role='dialog']");
//    private final By closeBtn = By.xpath("//button[@class='modalCloseBtn kbaModalCloseBtn']");
    private final By closeBtn = By.xpath("//button[text()='Cancel']");

    private By postionDetails = By.xpath("//div[text()='Position']/following-sibling::div");
    private By roleDetails = By.xpath("//div[text()='Role']/following-sibling::div");

    /*
     * -----------------------------------------------------------------------------
     * ----------------------------------------Update
     * KBA-------------------------------------------------------------
     */
    private By closeKBABtn = By.xpath("//button[@class='modalCloseBtn kbaModalCloseBtn']");
    private By questionBlocks = By.xpath("//div[contains(@class,'question') or contains(@class,'row')]");
    private By header = By.xpath("//span[normalize-space()='Update KBA Questions']");

//    -----------------------------------My Profile--------------------------------------------------------

//    ++++++++++++++++++++++++++++Menus++++++++++++++++++++++++++++++++++++++++++++++++
    private By updateKBA = By.xpath("//button[text()=' Update KBA']");
    private By switchRole = By.xpath("//span[text()='Switch Role']");
    private By changePassword = By.xpath("//button[text()=' Change Password']");
    private By switchGroup = By.xpath("//span[text()='Switch Group']");
    private By logout = By.xpath("//button[text()=' Logout']");

//    +++++++++++++++++++++++++++++++++Group----------------------------------------------------

    private By switchSubGroupBy = By.xpath("//span[text()='Switch Sub-Group']");
    private By unselectedRole = By.xpath("//button[@class='menu-sub-item active']");

//    +++++++++++++++++++++++++++++++Sub menu++++++++++++++++++++++++++++++++++++++++++++++++++++++
    private By storeAgent = By.xpath("//button[text()='Store Agent']");
    private By storeManager = By.xpath("//button[text()='Store Manager']");

//    --------------------------------------------Queue-------------------------------------------------------------
    private By queueTable = By.xpath("//div[@id='QUEUE_LANDING_ASSIGNED-_r_c_']//table");

    private final By customerSearchInput = By
            .xpath("//div[contains(@class,'topbar-search')]//input[@id='searchNumber']");

    private By ADVANCE_SEARCHBy = By.xpath("//button[contains(normalize-space(),'Advance search')]");
    private By aDVANCE_SEARCH_INPUTBy = By.xpath("//input[@placeholder='Search...']");
    private By SMT_BTN = By.xpath("//button[contains(normalize-space(),'Submit')]");

    private By loginPageTitle = By.xpath("//h4[contains(text(),'Welcome to')]");

    /*
     * =============================================================================
     * ==== KPI
     * =============================================================================
     * =====
     */

    private By transactionTab = By.xpath("//button[contains(text(),'Transactions raised by Agent')]");

    private By searchBox = By.cssSelector(".searchBox");

    private By tableRows = By.cssSelector("table tbody tr");

    private By transactionRaisedByAgentRows = By.xpath("//h6[contains(text(),'Transactions raised by Agent')]"
            + "/ancestor::div[contains(@class,'recent-sr-table-container')]" + "//tbody/tr");

    private By nextPage = By.xpath("//a[@aria-label='Next']");

    private By previousPage = By.xpath("//a[@aria-label='Previous']");

    private By rowsPerPage = By.cssSelector("select.form-select-sm");

    private By settingsIcon = By.xpath("(//button[contains(@class,'btn-outline-secondary')])[2]");

    private By viewDetail = By.xpath("//*[contains(text(),'View Detail')]");

    private By activePage = By.cssSelector(".page-item.active");

    private By statusColumn = By.xpath("//table/tbody/tr/td[8]");

    private By msisdnColumn = By.xpath("//table/tbody/tr/td[3]");

    /*
     * =============================================================================
     * ============= Different Circle
     * =============================================================================
     * =============
     */
    private By differentCirclePopup = By.xpath("//div[contains(@class,'modal-content')]//*[text()='Different Circle']");

    private By differentCircleMessage = By.xpath(
            "//div[contains(@class,'modal-body') and contains(text(),'This customer belongs to a different Circle/Zone')]");

    private By differentCircleOkButton = By
            .xpath("//div[contains(@class,'modal-footer')]//button[normalize-space()='OK']");


    private By advSearchPopup = By.xpath("//div[@class='advance-search-grid']");

    private By advanceSubmitBtn =
            By.xpath("//button[contains(@class,'advance-search-submit-btn')]");

    private By advanceCancelBtn =
            By.xpath("//button[contains(@class,'advance-search-cancel-btn')]");


    private By searchResultTitle =
            By.cssSelector(".csr-title");

    private By resultCount =
            By.cssSelector(".csr-count");

    private By resultRows =
            By.xpath("//table[contains(@class,'csr-table')]//tbody/tr");

    private By alternateNumberColumn =
            By.xpath("//table[contains(@class,'csr-table')]//tbody/tr/td[6]");

    private By msisdnLinks =
            By.xpath("//button[contains(@class,'csr-link')]");

    private By pagination =
            By.cssSelector(".csr-pagination");

// ===============================================================================================
//                                    Actions
//===============================================================================================

    public void enterCustomerNumber(String number) {
        Utils.navAction(NavActionType.SEARCH, number);
    }

    public boolean validateMsg(String msisdn) {

        String msg = String.format(SearchMsg.CUSTOMER_NOT_FOUND, msisdn);
        return ValidationEngine.validatePopupMessage(msg);
    }

    public void clickSearchButton() {
        Action.click(searchButton, "search button");
    }

    public boolean isHomePageDisplayed() {
        return DriverFactory.getDriver().getTitle().contains("Home");
    }

    public void clickQueue() {
        Utils.navAction(NavActionType.NAVIGATION, "Queue");
    }

    public void clickAdmin() {
        Utils.navAction(NavActionType.NAVIGATION, "Admin");
    }

//    ==============================================Profle Actions==============================================
    public void clickMyProfile() {
        LoggerUtils.info("User click on Profile btn");
        Wait.waitForClickability(myProfile).click();
    }

    public void switchRoleToStoreAgent() {
        Utils.selectFromMyProfile(switchRole, storeAgent);
    }

    public void changePassword() {
        Action.click(changePassword, "Change Password");
    }

    public void updateKBA() {
        Action.click(updateKBA, "Update KBA");
    }

    public boolean validateDynamicKbaScreen() {

        try {
            LoggerUtils.info("Validating Dynamic KBA Screen");

            Wait.waitForVisibility(header);

            // ✅ Submit button
            By submitBtn = By.xpath("//button[contains(text(),'Submit')]");
            Wait.waitForVisibility(submitBtn);

            LoggerUtils.info("Dynamic KBA Screen validated successfully ✅");
            return true;

        } catch (Exception e) {
            LoggerUtils.error("Dynamic KBA validation failed: " + e.getMessage());
            return false;
        }

    }

    public boolean isModalDisplayed() {
        return Utils.isModalDisplayed(modal);
    }

    public void closeModal() {
        Utils.closeModal(closeBtn);
    }

    public void closeKBAModal() {
        Utils.closeModal(closeKBABtn);
    }

    public void switchGroup() {
        Action.click(switchGroup, "Switch Group");
    }

    public void switchGroupOptions() {
        storedPositionDetails = Wait.waitForVisibility(unselectedRole).getText();
        LoggerUtils.info("Click on " + storedPositionDetails);
        Wait.waitForClickability(unselectedRole).click();
    }

    public boolean isPositionChanged() {
        String currentPosition = Wait.waitForVisibility(postionDetails).getText();
        LoggerUtils.info("current position " + currentPosition + " previous postion " + storedPositionDetails);
        return currentPosition.equals(storedPositionDetails);
    }

    public boolean isRoleChanged() {
        String currentRole = Wait.waitForVisibility(roleDetails).getText();
        return currentRole.equals("Store Agent");
    }

    public void logout() {
        Action.click(logout, "Logout");
    }

    public void isLogout() {

    }

    public void verifyLoginPageDisplayed() {

        Assertion.assertTrue(Wait.waitForVisibility(loginPageTitle).isDisplayed(),
                "User is not redirected to Login page");
    }

    public void verifySessionTerminated() {

        String currentUrl = DriverFactory.getDriver().getCurrentUrl();

        Assertion.assertFalse(currentUrl.contains("dashboard"), "User still has access to application");

        Assertion.assertTrue(Wait.waitForVisibility(loginPageTitle).isDisplayed(), "User should remain on Login page");
    }


    public void clickOnSubmitBtn() {
        click(SMT_BTN, "Submit Button");
    }

    public void navigateBack() {

        DriverFactory.getDriver().navigate().back();
    }

    /*
     * =============================================================================
     * ====================== KPI
     * =============================================================================
     * ======================
     */

    public void openTransactionTab() {

        LoggerUtils.info("Opening Transactions Raised By Agent Tab");

        Action.moveToElement(Wait.waitForPresence(transactionTab));
        click(transactionTab, "Transactions Raised By Agent");
    }

    public void searchRecord(

            String searchText) {

        Action.moveToElement(Wait.waitForPresence(searchBox));

        LoggerUtils.info("Searching : " + searchText);

        enterText(searchBox, searchText, "Search");

        Wait.hardWait(2000);
        Action.scrollByPixels(0, 500);

    }

    public void validateSearchResults(String expected) {

        Action.scrollByPixels(0, 500);

        List<WebElement> rows = DriverFactory.getDriver().findElements(transactionRaisedByAgentRows);

        Assertion.assertTrue(rows.size() > 0, "No records returned");

        LoggerUtils.info("No of Records fetched is " + rows.size());

        for (WebElement row : rows) {

            Assertion.assertTrue(row.getText().contains(expected), "Search result mismatch");
        }
    }

    public void sortColumn(String columnName) {

        By locator = By.xpath("//th[contains(.,'" + columnName + "')]");

        LoggerUtils.info("Sorting : " + columnName);

        click(locator, columnName);
    }

    public void clickNextPage() {

        LoggerUtils.info("Navigating to next page");

        click(nextPage, "Next Page");
    }

    public void clickPreviousPage() {

        currentPageNumber = Integer
                .parseInt(Wait.waitForVisibility(By.cssSelector(".page-item.active .page-link")).getText().trim());

        LoggerUtils.info("Current Page Before Click : " + currentPageNumber);

        click(By.xpath("//a[@aria-label='Previous']"), "Previous Page");
    }

    public void selectRowsPerPage(String value) {

        Select select = new Select(Wait.waitForVisibility(rowsPerPage));

        select.selectByVisibleText(value);

        LoggerUtils.info("Rows Per Page : " + value);
    }

    public void clickViewDetail() {

        LoggerUtils.info("Opening View Detail");

        click(viewDetail, "View Detail");
    }

    public void verifySRDetailsPage() {

        Assert.assertTrue(DriverFactory.getDriver().getCurrentUrl().contains("sr"));

        LoggerUtils.info("SR Detail Page Opened");
    }

    private int getColumnIndex(String columnName) {

        switch (columnName) {

        case "Queue Name":
            return 1;

        case "SR / Order ID":
            return 2;

        case "MSISDN":
            return 3;

        case "SR/Order Category":
            return 4;

        case "SR/Order Type":
            return 5;

        case "SR/Order Sub Type":
            return 6;

        case "Sub Sub Type":
            return 7;

        case "Status":
            return 8;

        case "Created Date & Time":
            return 9;

        case "Closed Date & Time":
            return 10;

        case "Agent Name":
            return 13;

        case "Ageing in Days":
            return 16;

        default:
            throw new IllegalArgumentException("Unsupported column : " + columnName);
        }
    }

    private List<String> getColumnValues(String columnName) {

        int columnIndex = getColumnIndex(columnName);

        By columnLocator = By
                .xpath("//div[contains(@class,'recent-sr-table-container')]" + "//tbody/tr/td[" + columnIndex + "]");

        List<String> values = DriverFactory.getDriver().findElements(columnLocator).stream()
                .map(element -> element.getText().trim()).collect(Collectors.toList());

        LoggerUtils.info(columnName + " Values : " + values);

        return values;
    }

    public void verifyAscendingSorting(String columnName) {

        LoggerUtils.info("Validating ascending sorting for : " + columnName);

        List<String> actualValues = getColumnValues(columnName);

        List<String> expectedValues = new ArrayList<String>(actualValues);

        Collections.sort(expectedValues);

        LoggerUtils.info("Actual Values   : " + actualValues);

        LoggerUtils.info("Expected Values : " + expectedValues);

        Assert.assertEquals(actualValues, expectedValues, columnName + " column is not sorted in ascending order");

        LoggerUtils.info("Ascending sorting validation completed successfully");
    }

    public void verifyDescendingSorting(String columnName) {

        LoggerUtils.info("Validating descending sorting for : " + columnName);

        List<String> actualValues = getColumnValues(columnName);

        List<String> expectedValues = new ArrayList<String>(actualValues);

        Collections.sort(expectedValues, Collections.reverseOrder());

        LoggerUtils.info("Actual Values   : " + actualValues);

        LoggerUtils.info("Expected Values : " + expectedValues);

        Assert.assertEquals(actualValues, expectedValues, columnName + " column is not sorted in descending order");

        LoggerUtils.info("Descending sorting validation completed successfully");
    }

    int currentPageNumber;

    public void verifyNextPageDisplayed() {

        int newPageNumber = Integer
                .parseInt(Wait.waitForVisibility(By.cssSelector(".page-item.active .page-link")).getText().trim());

        LoggerUtils.info("Previous Page : " + currentPageNumber);

        LoggerUtils.info("Current Page : " + newPageNumber);

        Assertion.assertTrue(newPageNumber > currentPageNumber, "Next page was not loaded");
    }

    public void verifyMaximumRecordsDisplayed(int expectedRows) {

        Action.scrollByPixels(0, 500);

        By rowsLocator = By.xpath("//div[contains(@class,'recent-sr-table-container')]//tbody/tr");

        List<WebElement> rows = DriverFactory.getDriver().findElements(rowsLocator);

        LoggerUtils.info("Expected Rows : " + expectedRows);

        LoggerUtils.info("Actual Rows : " + rows.size());

        Assertion.assertTrue(rows.size() <= expectedRows, "More than " + expectedRows + " records are displayed");
    }

    public void verifyPreviousPageDisplayed() {

        int currentPage = Integer
                .parseInt(Wait.waitForVisibility(By.cssSelector(".page-item.active .page-link")).getText().trim());

        LoggerUtils.info("Expected Previous Page Number : " + (currentPageNumber - 1));

        LoggerUtils.info("Current Page Number : " + currentPage);

        Assertion.assertTrue(currentPage < currentPageNumber, "Previous page was not loaded");

        LoggerUtils.info("Previous page validation completed successfully");
    }

    public void checkAuditLogInDB() {

        String username = ScenarioContext.getUsername();
        LoggerUtils.info("Check audit for " + username);
        UserAuditLog auditLog = PostPaidCrmDAO.getLatestAuditLogForUser(username);

        if (auditLog != null) {
            System.out.println("UI Control : " + auditLog.getUiControl());
            System.out.println("Session ID : " + auditLog.getSessionId());
            System.out.println("Pod IP     : " + auditLog.getPodIp());
            System.out.println("Node IP    : " + auditLog.getNodeIp());

        }

        Assertion.assertTrue(auditLog != null, "no auidt logs are available for user" + username);

    }


    /*
     * ===========================================================================
     *                 ADV SEARCH
     * ===========================================================================
     */


    public void searchByAdvanceField(String fieldType, String value) {

        String fieldName = "";

        switch (fieldType.toUpperCase()) {

        case "MSISDN":
            fieldName = "msisdn";
            break;

        case "REG_EMAIL":
            fieldName = "regEmail";
            break;

        case "ALT_MOBILE":
            fieldName = "alternateMobile";
            break;

        case "BAN":
            fieldName = "billingAccountNumber";
            break;

        case "CUSTOMER_ID":
            fieldName = "customerId";
            break;

        case "SIM":
            fieldName = "simNumber";
            break;

        case "ENTERPRISE_CODE":
            fieldName = "enterpriseCode";
            break;

        case "SR_ORDER":
            fieldName = "srOrderNumber";
            break;

        case "INVOICE":
            fieldName = "invoiceNumber";
            break;

        case "LEAD_ID":
            fieldName = "leadId";
            break;

        case "INTERACTION_ID":
            fieldName = "interactionId";
            break;

        default:
            throw new RuntimeException(
                    "Unsupported Advance Search Type : "
                            + fieldType);
        }

        By inputField =
                By.xpath("//input[@name='" + fieldName + "']");

        WebElement field =
                Wait.waitForVisibility(inputField);

        field.clear();
        field.sendKeys(value);

        click(advanceSubmitBtn, "Advance Search Submit");
    }


    /*
     * ===============================================================================================
     *                     Different circle popup
     * =============================================================================================
     */
    public void validateDifferentCirclePopupAndClickOk() {

        try {

            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(3));

            String actualMessage =
                    wait.until(
                            ExpectedConditions.visibilityOfElementLocated(differentCircleMessage))
                        .getText()
                        .trim();

            String expectedMessage =
                    "This customer belongs to a different Circle/Zone. Do you want to continue?";

            Assertion.assertEquals(
                    actualMessage,
                    expectedMessage,
                    "Different Circle popup message validated");

            LoggerUtils.info(
                    "Different Circle popup displayed with message: "
                            + actualMessage);

            click(
                    differentCircleOkButton,
                    "Different Circle OK Button");

            LoggerUtils.info(
                    "Clicked OK on Different Circle popup");

        } catch (Exception e) {

            LoggerUtils.info(
                    "Different Circle popup not displayed. Continuing with Customer360 navigation.");

        }
    }
    private By customerCardValue(
            String fieldLabel) {

        return By.xpath(
                "//div[contains(@class,'card')]"
                        + "[.//div[contains(@class,'label')"
                        + " and normalize-space()='"
                        + fieldLabel
                        + "']]"
                        + "//div[contains(@class,'value')][1]"
        );
    }
    private final By customerStatus =
            customerCardValue("Status");
    private String getCustomerCardValue(
            String fieldLabel) {

        By valueLocator =
                customerCardValue(
                        fieldLabel
                );

        List<WebElement> values =
                DriverFactory.getDriver()
                        .findElements(
                                valueLocator
                        );

        for (WebElement valueElement : values) {
            try {
                if (!valueElement.isDisplayed()) {
                    continue;
                }

                String value =
                        valueElement.getText()
                                .trim()
                                .replaceAll("\\s+", " ");

                if (!value.isBlank()) {
                    return value;
                }

            } catch (StaleElementReferenceException exception) {
                // Ignore replaced UI element.
            }
        }

        return "Not Available";
    }
    private String normalizeCustomerStatus(
            String rawStatus) {

        if (rawStatus == null
                || rawStatus.isBlank()
                || "Not Available".equalsIgnoreCase(
                        rawStatus
                )) {

            return "Not Available";
        }

        switch (rawStatus.trim()
                .toUpperCase()) {

            case "A":
            case "ACTIVE":
                return "Active";

            case "I":
            case "INACTIVE":
                return "Inactive";

            case "S":
            case "SUSPENDED":
                return "Suspended";

            case "B":
            case "BARRED":
                return "Barred";

            default:
                return rawStatus.trim();
        }
    }
    public void searchCustomerAndLogProfileDetails(
            String msisdn) {

        if (msisdn == null
                || msisdn.isBlank()) {

            throw new IllegalArgumentException(
                    "Customer MSISDN cannot be blank"
            );
        }

        String normalizedMsisdn =
                msisdn.trim();

        LoggerUtils.info(
                "Searching customer for profile discovery"
                        + " | MSISDN: "
                        + normalizedMsisdn
        );

        /*
         * Reuse the existing customer-search implementation.
         */
        enterCustomerNumber(
                normalizedMsisdn
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        /*
         * Wait until the Status card is available.
         */
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        customerCardValue(
                                "Status"
                        )
                )
        );

        String rawStatus =
                getCustomerCardValue(
                        "Status"
                );

        String normalizedStatus =
                normalizeCustomerStatus(
                        rawStatus
                );

        String customerType =
                getCustomerCardValue(
                        "Customer Type"
                );

        String customerSubType =
                getCustomerCardValue(
                        "Customer Sub Type"
                );

        String segment =
                getCustomerCardValue(
                        "Segment"
                );

        String circle =
                getCustomerCardValue(
                        "Circle"
                );

        LoggerUtils.info(
                "Customer profile details"
                        + " | MSISDN: "
                        + normalizedMsisdn
                        + " | Raw Status: "
                        + rawStatus
                        + " | Status: "
                        + normalizedStatus
                        + " | Customer Type: "
                        + customerType
                        + " | Customer Sub Type: "
                        + customerSubType
                        + " | Segment: "
                        + segment
                        + " | Circle: "
                        + circle
        );
    }




    public void clickAdvanceSearch() {
        click(ADVANCE_SEARCHBy, "Advance Search");

    }


    public void validateSearchResultsPage(String searchValue) {

        String title =
                Wait.waitForVisibility(searchResultTitle)
                        .getText();

        Assertion.assertTrue(
                title.contains(searchValue),
                "Search value not present in result header");

        List<WebElement> rows =
                DriverFactory.getDriver()
                        .findElements(resultRows);

        Assertion.assertTrue(
                rows.size() > 0,
                "No search results returned");

        Assertion.assertTrue(
                Wait.waitForVisibility(pagination)
                        .isDisplayed(),
                "Pagination section not displayed");

        LoggerUtils.info(
                "Search result page displayed successfully");
    }
}

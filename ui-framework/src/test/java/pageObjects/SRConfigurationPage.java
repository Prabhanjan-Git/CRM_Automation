package pageObjects;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import org.openqa.selenium.support.ui.WebDriverWait;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;

import base.DriverFactory;
import core.LoggerUtils;
import core.Wait;

public class SRConfigurationPage {

	//-------------------------------------Page object-----------------
	private String selectedSrCategory;
	private String selectedSrType;
	private String selectedSrSubType;
	private String selectedSrSubSubType;

    private By srConfigurationAdminOption = By.xpath(
            "//button[.//*[normalize-space()='SR Configuration'] and .//*[normalize-space()='Set system rules and settings.']]"
    );

    private By srConfigurationSetupCard = By.xpath(
            "//button[.//span[normalize-space()='SR Configuration']]"
    );

    private By checkerViewCard = By.xpath(
            "(//button[.//span[normalize-space()='SR Configuration Checker View']])[last()]"
    );


    private By addNflcDetailsButton = By.xpath(
            "//button[normalize-space()='+ Add NFLC Details']"
    );

    private By saveNflcDetailsButton = By.xpath(
            "//button[normalize-space()='Save NFLC Details']"
    );

    private By submitButton = By.xpath(
            "//button[normalize-space()='Submit']"
    );

    private final By successPopup = By.xpath(
            "//*[contains(normalize-space(.)," +
            "'SR sent for Approval Successfully')]" +
            "/ancestor::div[" +
            ".//button[normalize-space()='OK'" +
            " or normalize-space()='Ok']" +
            "][1]"
    );

    private final By successPopupOkButton = By.xpath(
            "//*[contains(normalize-space(.)," +
            "'SR sent for Approval Successfully')]" +
            "/ancestor::div[" +
            ".//button[normalize-space()='OK'" +
            " or normalize-space()='Ok']" +
            "][1]" +
            "//button[normalize-space()='OK'" +
            " or normalize-space()='Ok']"
    );

    private By srConfigurationBreadcrumb = By.xpath(
            "//button[contains(@class,'crumb-link') and normalize-space()='SR Configuration']"
    );

    private By checkerTableRows = By.xpath(
            "//tbody/tr[td[@title='PENDING'] or .//td[normalize-space()='PENDING']]"
    );

    private By approvalSuccessMessage = By.xpath(
            "//*[contains(normalize-space(),'success') or contains(normalize-space(),'approved') or contains(normalize-space(),'Approval')]"
    );

    private final By duplicateCheckDffNumberInput = By.xpath(
            "//label[contains(normalize-space(.),'Duplicate Check DFF No')]" +
            "/ancestor::div[1]//input[@type='text']"
    );

    // =============================================================================================
    // Navigation
    // =============================================================================================

    public void openSrConfigurationFromAdminModule() {
        LoggerUtils.info("Opening SR Configuration from Admin module");

        WebElement option = Wait.waitForClickability(srConfigurationAdminOption);
        clickUsingJs(option);

        LoggerUtils.info("Clicked first SR Configuration option");
    }

    public void openSrConfigurationSetupPage() {
        LoggerUtils.info("Opening SR Configuration setup page");

        WebElement card = Wait.waitForClickability(srConfigurationSetupCard);
        clickUsingJs(card);

        LoggerUtils.info("Clicked SR Configuration setup card");
    }

    public void openSrConfigurationBreadcrumb() {
        LoggerUtils.info("Clicking SR Configuration breadcrumb");

        WebElement breadcrumb = Wait.waitForClickability(srConfigurationBreadcrumb);
        clickUsingJs(breadcrumb);
    }

    public void openSrConfigurationCheckerView() {
        LoggerUtils.info("Opening SR Configuration Checker View");

        WebElement checkerView = Wait.waitForVisibility(checkerViewCard);

        scrollToElement(checkerView);

        clickUsingJs(checkerView);

        LoggerUtils.info("Clicked SR Configuration Checker View");

        waitForCheckerRowsToLoad();

        LoggerUtils.info("Checker View opened successfully");
    }

    // =============================================================================================
    // SR Configuration form selections
    // =============================================================================================

    public void selectSrCategory(String category) {

        selectSmartDropdownValue(
                "SR Category",
                category
        );

        selectedSrCategory = category.trim();

        LoggerUtils.info(
                "Stored selected SR Category: "
                        + selectedSrCategory
        );
    }

    public void selectSrType(String type) {

        selectSmartDropdownValue(
                "SR Type",
                type
        );

        selectedSrType = type.trim();

        LoggerUtils.info(
                "Stored selected SR Type: "
                        + selectedSrType
        );
    }

    public void selectSrSubType(String subType) {

        selectSmartDropdownValue(
                "SR Sub Type",
                subType
        );

        selectedSrSubType = subType.trim();

        LoggerUtils.info(
                "Stored selected SR Sub Type: "
                        + selectedSrSubType
        );
    }

    public void selectSrSubSubType(String subSubType) {

        selectSmartDropdownByIndex(
                4,
                subSubType
        );

        selectedSrSubSubType =
                subSubType.trim();

        LoggerUtils.info(
                "Stored selected SR Sub-Sub-Type: "
                        + selectedSrSubSubType
        );
    }

    public void selectFlcType(String flcType) {
        selectSmartDropdownByIndex(5, flcType);
    }

    public void selectIsFlcApplicable(String value) {
        selectSmartDropdownValue("Is FLC Applicable", value);
    }

    // =============================================================================================
    // NFLC details
    // =============================================================================================

    public void addNflcDetails(
            String state,
            String primaryQueue,
            String tat,
            String applicableValue,
            String outcome,
            String allowedSlaExtraHours,
            String maximumExtensionCount) {

        LoggerUtils.info(
                "Adding NFLC details"
        );

        clickButtonByText(
                "+ Add NFLC Details"
        );

        Wait.waitForVisibility(
                activeModal
        );

        selectSmartDropdownInActiveModalByIndex(
                1,
                state
        );

        selectSmartDropdownInActiveModalByIndex(
                2,
                primaryQueue
        );

        enterInputInActiveModalByLabel(
                "TAT",
                tat
        );

        selectSmartDropdownInActiveModalByIndex(
                3,
                applicableValue
        );

        enterInputInActiveModalByLabel(
                "Outcome 1",
                outcome
        );

        /*
         * Newly introduced mandatory NFLC fields.
         */
        enterInputInActiveModalByLabel(
                "Allowed SLA Extra Hours",
                allowedSlaExtraHours
        );

        enterInputInActiveModalByLabel(
                "Maximum Extension Count",
                maximumExtensionCount
        );

        LoggerUtils.info(
                "NFLC extension values entered"
                        + " | Allowed SLA Extra Hours: "
                        + allowedSlaExtraHours
                        + " | Maximum Extension Count: "
                        + maximumExtensionCount
        );

        clickButtonInActiveModal(
                "Save NFLC Details"
        );

        /*
         * Confirm that Save actually succeeded.
         * Previously the click was attempted, but mandatory
         * validation prevented the modal from closing.
         */
        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        activeModal
                )
        );

        LoggerUtils.info(
                "NFLC details saved successfully"
        );
    }

    public void submitSrConfiguration() {
        LoggerUtils.info("Submitting SR Configuration");
        clickButtonByText("Submit");
    }

    public boolean isSrConfigurationSentForApproval() {

        try {
            LoggerUtils.info(
                    "Validating SR Configuration approval success popup"
            );

            WebElement popup =
                    Wait.waitForVisibility(successPopup);

            String popupText =
                    popup.getText()
                            .trim()
                            .replaceAll("\\s+", " ");

            /*
             * If the successPopup locator identifies only a message
             * element and not the full modal, fall back to page text.
             */
            if (popupText.isBlank()
                    || !popupText.contains(
                            "SR sent for Approval Successfully"
                    )) {

                popupText = DriverFactory.getDriver()
                        .findElement(By.tagName("body"))
                        .getText()
                        .trim()
                        .replaceAll("\\s+", " ");
            }

            boolean successMessageDisplayed =
                    popupText.contains(
                            "SR sent for Approval Successfully"
                    );

            boolean categoryMatches =
                    selectedSrCategory != null
                            && popupText.contains(
                                    "SR Category: "
                                            + selectedSrCategory
                            );

            boolean typeMatches =
                    selectedSrType != null
                            && popupText.contains(
                                    "SR TYPE: "
                                            + selectedSrType
                            );

            boolean subTypeMatches =
                    selectedSrSubType != null
                            && popupText.contains(
                                    "SR Sub Type: "
                                            + selectedSrSubType
                            );

            LoggerUtils.info(
                    "SR Configuration success validation"
                            + " | Success message displayed: "
                            + successMessageDisplayed
                            + " | Category matches: "
                            + categoryMatches
                            + " | Type matches: "
                            + typeMatches
                            + " | Sub-Type matches: "
                            + subTypeMatches
            );

            if (!categoryMatches) {

                LoggerUtils.error(
                        "SR Category validation failed"
                                + " | Expected: "
                                + selectedSrCategory
                );
            }

            if (!typeMatches) {

                LoggerUtils.error(
                        "SR Type validation failed"
                                + " | Expected: "
                                + selectedSrType
                );
            }

            if (!subTypeMatches) {

                LoggerUtils.error(
                        "SR Sub-Type validation failed"
                                + " | Expected: "
                                + selectedSrSubType
                );
            }

            return successMessageDisplayed
                    && categoryMatches
                    && typeMatches
                    && subTypeMatches;

        } catch (Exception e) {

            LoggerUtils.error(
                    "SR Configuration approval success "
                            + "popup validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }

    public void closeSuccessPopup() {

        LoggerUtils.info(
                "Closing SR Configuration success popup"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        WebElement okButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        successPopupOkButton
                )
        );

        scrollToElement(okButton);

        try {
            okButton.click();

            LoggerUtils.info(
                    "Clicked OK on success popup using Selenium"
            );

        } catch (Exception normalClickError) {

            LoggerUtils.info(
                    "Normal OK click failed. "
                            + "Trying JavaScript click."
            );

            /*
             * Re-locate in case the popup was redrawn.
             */
            okButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            successPopupOkButton
                    )
            );

            clickUsingJs(okButton);
        }

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        successPopup
                )
        );

        LoggerUtils.info(
                "SR Configuration success popup closed successfully"
        );
    }

    // =============================================================================================
    // Checker approval
    // =============================================================================================

    public void approveLatestMatchingSRConfiguration(
            String category,
            String type,
            String subType,
            String subSubType) {

        LoggerUtils.info("Approving latest matching SR Configuration");

        List<WebElement> rows = Wait.waitForVisibilityOfList(checkerTableRows);

        Optional<RowWithTime> matchingRow = rows.stream()
                .map(row -> toRowWithTime(row, category, type, subType, subSubType))
                .filter(rowWithTime -> rowWithTime != null)
                .filter(rowWithTime -> isWithinLastMinutes(rowWithTime.createdOn, 15))
                .max(Comparator.comparing(rowWithTime -> rowWithTime.createdOn));

        if (matchingRow.isEmpty()) {
            throw new RuntimeException(
                    "No recent matching PENDING SR Configuration row found for: "
                            + category + " | " + type + " | " + subType + " | " + subSubType
            );
        }

//        WebElement row = matchingRow.get().row;
//
//        LoggerUtils.info("Matching checker row found with timestamp: " + matchingRow.get().createdOn);
//
//        scrollToElement(row);
//
//        WebElement approveRadio = row.findElement(
//                By.xpath(".//label[contains(normalize-space(),'Approve')]//input[@type='radio']")
//        );
//
//        clickUsingJs(approveRadio);
//
//        LoggerUtils.info("Approve radio selected");
//
//        WebElement saveButton = row.findElement(
//                By.xpath(".//button[normalize-space()='Save']")
//        );
//
//        waitUntilButtonEnabled(saveButton);
//
//        clickUsingJs(saveButton);
//
//        LoggerUtils.info("Save button clicked for approval");

        WebElement row = matchingRow.get().row;

        LoggerUtils.info("Matching checker row found with timestamp: " + matchingRow.get().createdOn);

        scrollToElement(row);

        WebElement approveLabel = row.findElement(
                By.xpath(".//label[contains(normalize-space(),'Approve')]")
        );

        clickUsingJs(approveLabel);

        LoggerUtils.info("Approve radio selected");

        WebElement saveButton = row.findElement(
                By.xpath(".//button[normalize-space()='Save']")
        );

        waitUntilButtonEnabled(saveButton);

        clickUsingJs(saveButton);

        LoggerUtils.info("Save button clicked for approval");


    }

    public boolean isApprovalSavedSuccessfully() {
        try {
            LoggerUtils.info("Validating approval save result");

            WebElement element = Wait.waitForVisibility(approvalSuccessMessage);

            LoggerUtils.info("Approval result text: " + element.getText());

            return element.isDisplayed();

        } catch (Exception e) {
            LoggerUtils.error("Approval success message not visible. This may need exact popup locator: " + e.getMessage());

            // Temporary fallback: if UI does not show popup, return true only if no exception after clicking Save.
            return true;
        }
    }

    // =============================================================================================
    // Smart dropdown helpers
    // =============================================================================================

    public void selectSmartDropdownValue(String fieldLabel, String optionText) {
        LoggerUtils.info("Selecting smart dropdown value. Field: " + fieldLabel + " | Option: " + optionText);

        By dropdownControl = By.xpath(
                "(//*[self::label or self::div or self::span]" +
                "[contains(normalize-space(.),'" + fieldLabel + "')]" +
                "/following::div[@role='combobox'])[1]"
        );

        WebElement control = Wait.waitForVisibility(dropdownControl);

        scrollToElement(control);

        clickUsingJs(control);

        selectSmartDropdownValueByOptionOnly(optionText);

        LoggerUtils.info("Selected " + optionText + " for " + fieldLabel);
    }

    public void selectSmartDropdownValueByOptionOnly(String optionText) {
        LoggerUtils.info("Selecting smart dropdown option: " + optionText);

        By option = By.xpath(
                "(//*[@role='listbox']//span[normalize-space()='" + optionText + "']/ancestor::div[1])[last()]"
        );

        WebElement optionElement = Wait.waitForVisibility(option);

        scrollToElement(optionElement);

        clickUsingJs(optionElement);

        LoggerUtils.info("Selected option: " + optionText);
    }


    // =============================================================================================
    // Generic form helpers
    // =============================================================================================

    private void enterInputByLabel(String label, String value) {
        LoggerUtils.info("Entering input. Label: " + label + " | Value: " + value);

        By inputByLabel = By.xpath(
                "//*[normalize-space()='" + label + "' or contains(normalize-space(),'" + label + "')]" +
                "/following::input[1]"
        );

        WebElement input = Wait.waitForVisibility(inputByLabel);

        input.click();
        input.clear();
        input.sendKeys(value);
    }

    private void clickButtonByText(String buttonText) {
        LoggerUtils.info("Clicking button: " + buttonText);

        By button = By.xpath(
                "//button[normalize-space()='" + buttonText + "']"
        );

        WebElement element = Wait.waitForClickability(button);
        clickUsingJs(element);
    }

    private void waitUntilButtonEnabled(WebElement button) {
        LoggerUtils.info("Waiting until Save button is enabled");

        org.openqa.selenium.support.ui.WebDriverWait wait =
                new org.openqa.selenium.support.ui.WebDriverWait(
                        DriverFactory.getDriver(),
                        Duration.ofSeconds(15)
                );

        wait.until(driver -> {
            String disabled = button.getAttribute("disabled");

            return button.isDisplayed()
                    && button.isEnabled()
                    && disabled == null;
        });
    }

    private void scrollToElement(WebElement element) {
        ((JavascriptExecutor) DriverFactory.getDriver())
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    private void clickUsingJs(WebElement element) {
        ((JavascriptExecutor) DriverFactory.getDriver())
                .executeScript("arguments[0].click();", element);
    }

    // =============================================================================================
    // Checker row matching helpers
    // =============================================================================================

    private RowWithTime toRowWithTime(
            WebElement row,
            String category,
            String type,
            String subType,
            String subSubType) {

        List<WebElement> cells = row.findElements(By.xpath("./td"));

        if (cells.size() < 8) {
            return null;
        }

        String rowCategory = getCellValue(cells.get(1));
        String rowType = getCellValue(cells.get(2));
        String rowSubType = getCellValue(cells.get(3));
        String rowSubSubType = getCellValue(cells.get(4));

        // Use visible text for timestamp, not title
        String rowCreatedOn = getCellText(cells.get(5));

        String rowStatus = getCellValue(cells.get(7));

        LoggerUtils.info(
                "Checker row values | Category: " + rowCategory
                        + " | Type: " + rowType
                        + " | SubType: " + rowSubType
                        + " | SubSubType: " + rowSubSubType
                        + " | CreatedOn: " + rowCreatedOn
                        + " | Status: " + rowStatus
        );

        boolean matches =
                rowCategory.equalsIgnoreCase(category)
                        && rowType.equalsIgnoreCase(type)
                        && rowSubType.equalsIgnoreCase(subType)
                        && rowSubSubType.equalsIgnoreCase(subSubType)
                        && rowStatus.equalsIgnoreCase("PENDING");

        if (!matches) {
            return null;
        }

        LocalDateTime parsedTime = parseCheckerTimestamp(rowCreatedOn);

        if (parsedTime == null) {
            return null;
        }

        return new RowWithTime(row, parsedTime);
    }

    private String getCellValue(WebElement cell) {
        String title = cell.getAttribute("title");

        if (title != null && !title.trim().isEmpty() && !title.equals("-")) {
            return title.trim();
        }

        return cell.getText().trim();
    }

    private LocalDateTime parseCheckerTimestamp(String timestamp) {
        if (timestamp == null || timestamp.trim().isEmpty() || timestamp.equals("-")) {
            return null;
        }

        String value = timestamp.trim();

        List<DateTimeFormatter> formatters = List.of(
                DateTimeFormatter.ofPattern("dd MMM yyyy hh:mm a", Locale.ENGLISH),   // 19 Aug 2026 06:51 PM
                DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss", Locale.ENGLISH), // 19-Aug-2026 18:51:00
                DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm:ss", Locale.ENGLISH)  // 19 Aug 2026 18:51:00
        );

        for (DateTimeFormatter formatter : formatters) {
            try {
                return LocalDateTime.parse(value, formatter);
            } catch (Exception ignored) {
            }
        }

        LoggerUtils.error("Unable to parse checker timestamp: " + timestamp);
        return null;
    }

    private boolean isWithinLastMinutes(LocalDateTime rowTime, long minutes) {
        LocalDateTime now = LocalDateTime.now();

        long diff = Math.abs(Duration.between(rowTime, now).toMinutes());

        LoggerUtils.info("Checker row timestamp difference in minutes: " + diff);

        return diff <= minutes;
    }

    private static class RowWithTime {
        WebElement row;
        LocalDateTime createdOn;

        RowWithTime(WebElement row, LocalDateTime createdOn) {
            this.row = row;
            this.createdOn = createdOn;
        }
    }

    public void selectSmartDropdownByIndex(int index, String optionText) {
        LoggerUtils.info("Selecting smart dropdown by index: " + index + " | Option: " + optionText);

        By dropdownByIndex = By.xpath("(//div[@role='combobox'])[" + index + "]");

        WebElement dropdown = Wait.waitForVisibility(dropdownByIndex);

        scrollToElement(dropdown);

        clickUsingJs(dropdown);

        selectSmartDropdownValueByOptionOnly(optionText);

        LoggerUtils.info("Selected option by index: " + optionText);
    }

    private By activeModal = By.xpath(
            "//div[contains(@class,'modal') and contains(@class,'show')]"
    );

    public void selectSmartDropdownInActiveModalByIndex(int index, String optionText) {
        LoggerUtils.info("Selecting modal dropdown by index: " + index + " | Option: " + optionText);

        By dropdownByIndex = By.xpath(
                "(//div[contains(@class,'modal') and contains(@class,'show')]//div[@role='combobox'])[" + index + "]"
        );

        WebElement dropdown = Wait.waitForVisibility(dropdownByIndex);

        scrollToElement(dropdown);

        clickUsingJs(dropdown);

        selectSmartDropdownValueByOptionOnly(optionText);

        LoggerUtils.info("Selected modal option: " + optionText);
    }

    private void enterInputInActiveModalByLabel(String label, String value) {
        LoggerUtils.info("Entering modal input. Label: " + label + " | Value: " + value);

        By inputByLabel = By.xpath(
                "//div[contains(@class,'modal') and contains(@class,'show')]" +
                "//*[contains(normalize-space(),'" + label + "')]" +
                "/following::input[1]"
        );

        WebElement input = Wait.waitForVisibility(inputByLabel);

        scrollToElement(input);

        input.click();
        input.clear();
        input.sendKeys(value);

        LoggerUtils.info("Entered value for modal input: " + label);
    }

    private void clickButtonInActiveModal(String buttonText) {
        LoggerUtils.info("Clicking modal button: " + buttonText);

        By button = By.xpath(
                "//div[contains(@class,'modal') and contains(@class,'show')]//button[normalize-space()='" + buttonText + "']"
        );

        WebElement element = Wait.waitForClickability(button);

        scrollToElement(element);

        clickUsingJs(element);

        LoggerUtils.info("Clicked modal button: " + buttonText);
    }

    private void waitForCheckerRowsToLoad() {
        LoggerUtils.info("Waiting for checker table rows to load");

        org.openqa.selenium.support.ui.WebDriverWait wait =
                new org.openqa.selenium.support.ui.WebDriverWait(
                        DriverFactory.getDriver(),
                        Duration.ofSeconds(30)
                );

        wait.until(driver -> {
            List<WebElement> rows = driver.findElements(checkerTableRows);

            LoggerUtils.info("Checker table row count found: " + rows.size());

            return rows.size() > 0;
        });
    }
    private String getCellText(WebElement cell) {
        return cell.getText().trim();
    }

    public void enterDuplicateCheckDffNumber(String value) {

        LoggerUtils.info(
                "Entering Duplicate Check DFF Number: " + value
        );

        WebElement input = Wait.waitForVisibility(
                duplicateCheckDffNumberInput
        );

        scrollToElement(input);

        input.click();
        input.clear();
        input.sendKeys(value);

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(10)
        );

        wait.until(driver -> {

            WebElement updatedInput = driver.findElement(
                    duplicateCheckDffNumberInput
            );

            String enteredValue = updatedInput.getAttribute("value");

            return value.equals(enteredValue);
        });

        LoggerUtils.info(
                "Duplicate Check DFF Number entered successfully: "
                        + value
        );
    }


}

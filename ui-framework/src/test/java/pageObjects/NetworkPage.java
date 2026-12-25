package pageObjects;

import java.time.Duration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import base.DriverFactory;
import base.NetworkComplaintContext;
import core.LoggerUtils;
import core.Wait;

public class NetworkPage extends BasePage {

    /*
     * CRM top search field used for customer search
     * and guided journey search.
     */
    private final By customerSearchInputs = By.xpath(
            "//input[@id='searchNumber'"
                    + " and contains(@class,'crm-search-input')"
                    + " and not(@disabled)]"
    );

    private final By customerSearchClearButton = By.xpath(
            "//div[contains(@class,'crm-search-control')]"
                    + "//span[@role='button'"
                    + " and @aria-label='Clear search'"
                    + " and contains(@class,'crm-search-clear-icon')]"
    );

    /*
     * Generic search suggestion for Voice.
     *
     * Matching is case-insensitive because the UI may
     * display Voice while the test enters voice.
     */
    private final By voiceSearchSuggestion = By.xpath(
            "//div[contains(@class,'crm-search-suggestions')]"
                    + "//button[@type='button'"
                    + " and contains(@class,"
                    + "'crm-search-suggestion-item')]"
                    + "[translate(normalize-space(.),"
                    + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ',"
                    + "'abcdefghijklmnopqrstuvwxyz')='voice']"
    );

    /*
     * Guided journey popup displayed after selecting
     * the Voice search suggestion.
     */
    private final By guidedQueryPopover = By.xpath(
            "//div[contains(@class,'guided-popover')]"
                    + "[.//div[contains("
                    + "@class,'guided-popover-header')"
                    + " and normalize-space()="
                    + "'What is your Query?']]"
    );

    /*
     * Network journey card inside the guided popover.
     */
    private final By networkJourneyCard = By.xpath(
            "//div[contains(@class,'guided-popover')]"
                    + "[.//div[contains("
                    + "@class,'guided-popover-header')"
                    + " and normalize-space()="
                    + "'What is your Query?']]"
                    + "//button[@type='button'"
                    + " and contains(@class,"
                    + "'guided-journey-card')]"
                    + "[.//div[contains(@class,'journey-title')"
                    + " and normalize-space()='Network']]"
                    + "[.//div[contains(@class,'journey-desc')"
                    + " and normalize-space()="
                    + "'Network Complaint Journey']]"
    );

    /*
     * HLR Status item displayed in the Network
     * technical pre-checks.
     */
    private final By hlrStatusItem =
            networkStatusItem("HLR Status");

    private WebElement findVisibleEnabledElement(
            By locator) {

        return DriverFactory.getDriver()
                .findElements(locator)
                .stream()
                .filter(element -> {
                    try {
                        return element.isDisplayed()
                                && element.isEnabled();

                    } catch (
                            StaleElementReferenceException exception) {

                        return false;

                    } catch (Exception exception) {

                        return false;
                    }
                })
                .findFirst()
                .orElse(null);
    }

    private boolean hasText(
            String value) {

        return value != null
                && !value.isBlank();
    }

    private void scrollToElement(
            WebElement element) {

        ((JavascriptExecutor)
                DriverFactory.getDriver())
                .executeScript(
                        "arguments[0].scrollIntoView("
                                + "{block:'center',"
                                + "inline:'nearest'}"
                                + ");",
                        element
                );
    }

    private void safeClick(
            WebElement element) {

        try {
            element.click();

        } catch (
                StaleElementReferenceException exception) {

            throw exception;

        } catch (Exception exception) {

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            element
                    );
        }
    }

    /*
     * Generic locator for Network status/pre-check items.
     */
    private By networkStatusItem(
            String fieldName) {

        return By.xpath(
                "//div[contains(@class,'na-card-container')]"
                        + "[.//span[contains(@class,'na-heading')"
                        + " and normalize-space()='Network Validation']]"
                        + "//div[contains(@class,'na-status-item')]"
                        + "[.//div[contains(@class,'na-field-wrapper')]"
                        + "/span[normalize-space()='"
                        + fieldName
                        + "']]"
        );
    }

    /*
     * Green/success icon associated with a particular
     * Network pre-check field.
     */
    private By greenIndicatorFor(
            String fieldName) {

        return By.xpath(
                "//div[contains(@class,'na-card-container')]"
                        + "[.//span[contains(@class,'na-heading')"
                        + " and normalize-space()='Network Validation']]"
                        + "//div[contains(@class,'na-status-item')]"
                        + "[.//span[normalize-space()='"
                        + fieldName
                        + "']]"
                        + "//*[local-name()='svg'"
                        + " and @data-icon='circle-check'"
                        + " and contains(@class,'success-icon')"
                        + " and not(contains(@class,'error-color'))]"
        );
    }

    /*
     * Red/failure icon associated with a particular
     * Network pre-check field.
     *
     * Add the exact red-icon class once its DOM
     * is available.
     */
    private By redIndicatorFor(
            String fieldName) {

        return By.xpath(
                "//div[contains(@class,'na-card-container')]"
                        + "[.//span[contains(@class,'na-heading')"
                        + " and normalize-space()='Network Validation']]"
                        + "//div[contains(@class,'na-status-item')]"
                        + "[.//span[normalize-space()='"
                        + fieldName
                        + "']]"
                        + "//*[local-name()='svg'"
                        + " and ("
                        + "@data-icon='circle-xmark'"
                        + " or contains(@class,'error-color')"
                        + " or contains(@class,'error-icon')"
                        + " or contains(@class,'danger-icon')"
                        + " or contains(@class,'failure-icon')"
                        + ")]"
        );
    }

    public void searchForNetworkJourney(
            String searchText) {

        LoggerUtils.info(
                "Searching for Network guided journey"
                        + " | Search text: "
                        + searchText
        );

        if (searchText == null
                || searchText.isBlank()) {

            throw new IllegalArgumentException(
                    "Network journey search text "
                            + "cannot be blank"
            );
        }

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement searchInput =
                wait.until(driver ->
                        findVisibleEnabledElement(
                                customerSearchInputs
                        )
                );

        LoggerUtils.info(
                "CRM search input located"
                        + " | Current value available: "
                        + hasText(
                                searchInput.getAttribute(
                                        "value"
                                )
                        )
        );

        scrollToElement(searchInput);

        /*
         * Clear the searched customer MSISDN.
         */
        WebElement clearButton =
                DriverFactory.getDriver()
                        .findElements(
                                customerSearchClearButton
                        )
                        .stream()
                        .filter(element -> {
                            try {
                                return element.isDisplayed()
                                        && element.isEnabled();

                            } catch (Exception exception) {
                                return false;
                            }
                        })
                        .findFirst()
                        .orElse(null);

        if (clearButton != null) {

            LoggerUtils.info(
                    "Clearing CRM search using Clear button"
            );

            safeClick(clearButton);

        } else {

            LoggerUtils.info(
                    "CRM Clear button was unavailable. "
                            + "Using keyboard clear."
            );

            searchInput.click();

            searchInput.sendKeys(
                    Keys.chord(
                            Keys.CONTROL,
                            "a"
                    )
            );

            searchInput.sendKeys(
                    Keys.BACK_SPACE
            );
        }

        /*
         * Wait until React clears the value.
         */
        wait.until(driver -> {

            WebElement currentInput =
                    findVisibleEnabledElement(
                            customerSearchInputs
                    );

            if (currentInput == null) {
                return null;
            }

            String currentValue =
                    currentInput.getAttribute(
                            "value"
                    );

            return currentValue == null
                    || currentValue.isBlank()
                    ? true
                    : null;
        });

        /*
         * The application may re-render the input
         * after it is cleared.
         */
        searchInput =
                wait.until(driver ->
                        findVisibleEnabledElement(
                                customerSearchInputs
                        )
                );

        searchInput.click();

        searchInput.sendKeys(
                searchText
        );

        /*
         * Confirm that React accepted the value.
         */
        wait.until(driver -> {

            WebElement currentInput =
                    findVisibleEnabledElement(
                            customerSearchInputs
                    );

            if (currentInput == null) {
                return null;
            }

            String currentValue =
                    currentInput.getAttribute(
                            "value"
                    );

            return currentValue != null
                    && currentValue.trim()
                            .equalsIgnoreCase(
                                    searchText.trim()
                            )
                    ? true
                    : null;
        });

        LoggerUtils.info(
                "Network guided journey search text "
                        + "entered successfully"
                        + " | Search text: "
                        + searchText
        );

        /*
         * Wait specifically for the Voice suggestion.
         */
        try {
            wait.until(driver -> {

                List<WebElement> suggestions =
                        driver.findElements(
                                voiceSearchSuggestion
                        );

                long visibleCount =
                        suggestions.stream()
                                .filter(element -> {
                                    try {
                                        return element.isDisplayed()
                                                && element.isEnabled();

                                    } catch (Exception exception) {
                                        return false;
                                    }
                                })
                                .count();

                LoggerUtils.info(
                        "Voice search suggestion state"
                                + " | Total matches: "
                                + suggestions.size()
                                + " | Visible matches: "
                                + visibleCount
                );

                return visibleCount > 0
                        ? true
                        : null;
            });

        } catch (TimeoutException exception) {

            throw new TimeoutException(
                    "Voice search suggestion was not displayed"
                            + " after entering: "
                            + searchText,
                    exception
            );
        }

        LoggerUtils.info(
                "Visible Voice guided journey "
                        + "search suggestion displayed"
        );
    }

    public void selectVoiceSearchSuggestion() {

        LoggerUtils.info(
                "Selecting Voice search suggestion"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement suggestion = wait
                .ignoring(
                        StaleElementReferenceException.class
                )
                .until(driver ->
                        findVisibleEnabledElement(
                                voiceSearchSuggestion
                        )
                );

        scrollToElement(suggestion);

        try {
            suggestion.click();

            LoggerUtils.info(
                    "Voice search suggestion clicked "
                            + "using Selenium"
            );

        } catch (
                StaleElementReferenceException exception) {

            LoggerUtils.info(
                    "Voice suggestion was refreshed. "
                            + "Re-locating and retrying."
            );

            suggestion = wait.until(driver ->
                    findVisibleEnabledElement(
                            voiceSearchSuggestion
                    )
            );

            safeClick(suggestion);

        } catch (Exception exception) {

            LoggerUtils.info(
                    "Normal Voice suggestion click failed. "
                            + "Trying JavaScript click."
            );

            suggestion = wait.until(driver ->
                    findVisibleEnabledElement(
                            voiceSearchSuggestion
                    )
            );

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            suggestion
                    );
        }

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                guidedQueryPopover
                        )
        );

        LoggerUtils.info(
                "Guided journey query popover displayed"
        );
    }

    public boolean isNetworkJourneyDisplayed() {

        try {
            LoggerUtils.info(
                    "Validating Network journey card"
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(20)
            );

            WebElement journeyCard = wait.until(
                    ExpectedConditions
                            .visibilityOfElementLocated(
                                    networkJourneyCard
                            )
            );

            boolean displayed =
                    journeyCard.isDisplayed();

            LoggerUtils.info(
                    "Network journey card state"
                            + " | Displayed: "
                            + displayed
            );

            return displayed;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Network journey card was not displayed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public void openNetworkGuidedJourney() {

        LoggerUtils.info(
                "Opening Network guided journey"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(30)
        );

        WebElement journeyCard = wait
                .ignoring(
                        StaleElementReferenceException.class
                )
                .until(driver ->
                        findVisibleEnabledElement(
                                networkJourneyCard
                        )
                );

        scrollToElement(journeyCard);
        safeClick(journeyCard);

        /*
         * The Network journey can take time while
         * CRM/EAI/HLR pre-check calls are completed.
         */
        WebElement hlrStatus = wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                hlrStatusItem
                        )
        );

        scrollToElement(hlrStatus);

        LoggerUtils.info(
                "Network guided journey opened"
                        + " | HLR Status displayed: "
                        + hlrStatus.isDisplayed()
        );
    }

    public boolean isHlrStatusDisplayed() {

        try {
            LoggerUtils.info(
                    "Validating HLR Status in "
                            + "Network pre-checks"
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(30)
            );

            WebElement hlrStatus = wait.until(
                    ExpectedConditions
                            .visibilityOfElementLocated(
                                    hlrStatusItem
                            )
            );

            scrollToElement(hlrStatus);

            boolean displayed =
                    hlrStatus.isDisplayed();

            LoggerUtils.info(
                    "HLR Status display validation"
                            + " | Displayed: "
                            + displayed
            );

            return displayed;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "HLR Status was not displayed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public boolean validateNetworkIndicator(
            String fieldName,
            String expectedColour) {

        if (fieldName == null
                || fieldName.isBlank()) {

            throw new IllegalArgumentException(
                    "Network field name cannot be blank"
            );
        }

        if (expectedColour == null
                || expectedColour.isBlank()) {

            throw new IllegalArgumentException(
                    "Expected indicator colour cannot be blank"
            );
        }

        LoggerUtils.info(
                "Validating Network pre-check indicator"
                        + " | Field: "
                        + fieldName
                        + " | Expected colour: "
                        + expectedColour
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(30)
        );

        try {
            WebElement statusItem = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            networkStatusItem(
                                    fieldName
                            )
                    )
            );

            scrollToElement(
                    statusItem
            );

            boolean greenDisplayed =
                    DriverFactory.getDriver()
                            .findElements(
                                    greenIndicatorFor(
                                            fieldName
                                    )
                            )
                            .stream()
                            .anyMatch(element -> {
                                try {
                                    return element.isDisplayed();

                                } catch (
                                        StaleElementReferenceException exception) {

                                    return false;

                                } catch (Exception exception) {

                                    return false;
                                }
                            });

            boolean redDisplayed =
                    DriverFactory.getDriver()
                            .findElements(
                                    redIndicatorFor(
                                            fieldName
                                    )
                            )
                            .stream()
                            .anyMatch(element -> {
                                try {
                                    return element.isDisplayed();

                                } catch (
                                        StaleElementReferenceException exception) {

                                    return false;

                                } catch (Exception exception) {

                                    return false;
                                }
                            });

            boolean matches;

            if ("GREEN".equalsIgnoreCase(
                    expectedColour)) {

                matches =
                        greenDisplayed
                                && !redDisplayed;

            } else if ("RED".equalsIgnoreCase(
                    expectedColour)) {

                matches =
                        redDisplayed
                                && !greenDisplayed;

            } else {

                throw new IllegalArgumentException(
                        "Unsupported Network indicator colour: "
                                + expectedColour
                                + ". Supported values are GREEN and RED."
                );
            }

            LoggerUtils.info(
                    "Network pre-check indicator result"
                            + " | Field: "
                            + fieldName
                            + " | Expected colour: "
                            + expectedColour
                            + " | Green displayed: "
                            + greenDisplayed
                            + " | Red displayed: "
                            + redDisplayed
                            + " | Expected matched: "
                            + matches
            );

            return matches;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Network pre-check indicator validation failed"
                            + " | Field: "
                            + fieldName
                            + " | Expected colour: "
                            + expectedColour
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    //---------------------------------------------Duplicate SR Automation----------------------

    //-------------------------Network pre-check OK button----------------------------
    private final By networkPreCheckOkButton = By.xpath(
            "//div[contains(@class,'na-btn-wrapper')]"
                    + "//button[@type='button'"
                    + " and contains(@class,'na-submitBtn')"
                    + " and normalize-space()='OK']"
    );

    //---------------------------Network Complaint modal--------------------
    private final By networkComplaintModal = By.xpath(
            "//div[contains(@class,'guided-network-modal')]"
                    + "[.//span[contains(@class,'page-title')"
                    + " and normalize-space()='COMPLAINT (Network)']]"
    );
    //--------------------------------Network classification value helper-----------------------
    private By networkComplaintClassificationValue(
            String label) {

        return By.xpath(
                "//div[contains(@class,'guided-network-modal')]"
                        + "//div[contains(@class,'info-grid')]"
                        + "/div[.//div[contains(@class,'label')"
                        + " and normalize-space()='"
                        + label
                        + "']]"
                        + "//div[contains(@class,'value')][1]"
        );
    }

    //--------------------------Network Symbol input-------------------------------
    private final By networkSymbolInput = By.xpath(
            "//div[contains(@class,'guided-network-modal')]"
                    + "//div[contains(@class,'form-field')]"
                    + "[.//label[contains("
                    + "normalize-space(.),'Network Symbol')]]"
                    + "//input[@type='text']"
    );
    //--------------------------------Network Complaint Submit button----------------------
    private final By networkComplaintSubmitButton = By.xpath(
            "//div[contains(@class,'guided-network-modal')]"
                    + "//div[contains(@class,'form-footer')]"
                    + "//button[contains(@class,'gj-submit-btn')"
                    + " and normalize-space()='Submit']"
    );
    //----------------------------------Success popup-------------------------
    private final By networkComplaintSuccessPopup = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]"
                    + "[.//p[contains(@class,'bodyMsgText')"
                    + " and normalize-space()='SR Submitted Successfully']]"
    );
    //---------------------------------Success message---------------------------------
    private final By networkComplaintSuccessMessage = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]"
                    + "//p[contains(@class,'bodyMsgText')"
                    + " and normalize-space()='SR Submitted Successfully']"
    );
    //--------------------------------------SR number---------------------------
    private final By networkComplaintSrNumber = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]"
                    + "[.//p[normalize-space()='SR Submitted Successfully']]"
                    + "//*[contains(@class,'infoLine')"
                    + " and contains(normalize-space(.),'SR #')]"
    );
    //------------------------------------Success popup OK button-------------------------
    private final By networkComplaintSuccessOkButton = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]"
                    + "[.//p[normalize-space()='SR Submitted Successfully']]"
                    + "//div[contains(@class,'buttonWrapper')]"
                    + "//button[@type='button'"
                    + " and normalize-space()='OK']"
    );
    //---------------------------------Guided Journey breadcrumb Home button-------------------
    private final By guidedJourneyHomeButton = By.xpath(
            "//nav[contains(@class,'breadcrumb')]"
                    + "[.//*[contains(@class,'active')"
                    + " and normalize-space()='Guided Journey']]"
                    + "//button[@type='button'][1]"
    );
    //---------------------------------Customer 360 ready indicator------------------------
    private final By customerSearchInput = By.xpath(
            "//div[contains(@class,'topbar-search')]"
                    + "//input[@id='searchNumber']"
    );

    //-----------------------Continue from Network pre-checks---------------------
    public void continueFromNetworkPreChecks() {

        LoggerUtils.info(
                "Continuing from Network pre-checks"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(30)
        );

        WebElement okButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        networkPreCheckOkButton
                )
        );

        scrollToElement(
                okButton
        );

        safeClick(
                okButton
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        networkComplaintModal
                )
        );

        LoggerUtils.info(
                "Network Complaint form displayed "
                        + "after pre-check confirmation"
        );
    }

    //---------------------------Validate the complaint form and classification----------------
    public boolean isNetworkComplaintFormDisplayed() {

        try {
            LoggerUtils.info(
                    "Validating Network Complaint form"
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(20)
            );

            WebElement modal = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            networkComplaintModal
                    )
            );

            String type =
                    wait.until(
                            ExpectedConditions
                                    .visibilityOfElementLocated(
                                            networkComplaintClassificationValue(
                                                    "Type"
                                            )
                                    )
                    )
                    .getText()
                    .trim();

            String subType =
                    wait.until(
                            ExpectedConditions
                                    .visibilityOfElementLocated(
                                            networkComplaintClassificationValue(
                                                    "Sub Type"
                                            )
                                    )
                    )
                    .getText()
                    .trim();

            String subSubType =
                    wait.until(
                            ExpectedConditions
                                    .visibilityOfElementLocated(
                                            networkComplaintClassificationValue(
                                                    "Sub Sub Type"
                                            )
                                    )
                    )
                    .getText()
                    .trim();

            boolean typeMatches =
                    "Network".equalsIgnoreCase(
                            type
                    );

            boolean subTypeMatches =
                    "Data".equalsIgnoreCase(
                            subType
                    );

            boolean subSubTypeMatches =
                    "Accessibility".equalsIgnoreCase(
                            subSubType
                    );

            LoggerUtils.info(
                    "Network Complaint classification"
                            + " | Modal displayed: "
                            + modal.isDisplayed()
                            + " | Type: "
                            + type
                            + " | Sub Type: "
                            + subType
                            + " | Sub Sub Type: "
                            + subSubType
                            + " | Classification matched: "
                            + (typeMatches
                            && subTypeMatches
                            && subSubTypeMatches)
            );

            return modal.isDisplayed()
                    && typeMatches
                    && subTypeMatches
                    && subSubTypeMatches;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Network Complaint form validation failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    //-----------------------------Enter the mandatory Network Symbol----------------------
    public void enterNetworkSymbol(
            String networkSymbol) {

        if (networkSymbol == null
                || networkSymbol.isBlank()) {

            throw new IllegalArgumentException(
                    "Network Symbol cannot be blank"
            );
        }

        LoggerUtils.info(
                "Entering Network Symbol"
                        + " | Value: "
                        + networkSymbol
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(
                        networkSymbolInput
                )
        );

        scrollToElement(input);

        input.click();

        input.sendKeys(
                Keys.chord(
                        Keys.CONTROL,
                        "a"
                )
        );

        input.sendKeys(
                Keys.BACK_SPACE
        );

        input.sendKeys(
                networkSymbol
        );

        wait.until(driver -> {

            WebElement currentInput =
                    driver.findElement(
                            networkSymbolInput
                    );

            String currentValue =
                    currentInput.getAttribute(
                            "value"
                    );

            return networkSymbol.equals(
                    currentValue
            )
                    ? true
                    : null;
        });

        LoggerUtils.info(
                "Network Symbol entered and verified"
        );
    }
    //-------------------------------Submit the Network Complaint------------------------------
    public void submitNetworkComplaint() {

        LoggerUtils.info(
                "Submitting Network Complaint"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement submitButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        networkComplaintSubmitButton
                )
        );

        String disabled =
                submitButton.getAttribute(
                        "disabled"
                );

        String ariaDisabled =
                submitButton.getAttribute(
                        "aria-disabled"
                );

        if (disabled != null
                || "true".equalsIgnoreCase(
                        ariaDisabled
                )
                || !submitButton.isEnabled()) {

            throw new IllegalStateException(
                    "Network Complaint Submit button "
                            + "is disabled"
            );
        }

        scrollToElement(
                submitButton
        );

        safeClick(
                submitButton
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        networkComplaintSuccessPopup
                )
        );

        LoggerUtils.info(
                "Network Complaint submitted"
                        + " | Success popup displayed: true"
        );
    }
    //-----------------------------------Validate success--------------------------------
    public boolean isNetworkComplaintSubmittedSuccessfully() {

        try {
            WebElement successMessage =
                    Wait.waitForVisibility(
                            networkComplaintSuccessMessage
                    );

            String actualMessage =
                    successMessage.getText()
                            .trim()
                            .replaceAll("\\s+", " ");

            boolean displayed =
                    successMessage.isDisplayed();

            boolean matches =
                    "SR Submitted Successfully"
                            .equalsIgnoreCase(
                                    actualMessage
                            );

            LoggerUtils.info(
                    "Network Complaint submission validation"
                            + " | Popup displayed: "
                            + displayed
                            + " | Message matched: "
                            + matches
            );

            return displayed
                    && matches;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Network Complaint success validation failed"
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    //-------------------------------------Capture each SR number-------------------------------
    public boolean captureNetworkComplaintSrNumber() {

        try {
            LoggerUtils.info(
                    "Capturing Network Complaint SR number"
            );

            String srText =
                    Wait.waitForVisibility(
                            networkComplaintSrNumber
                    )
                    .getText()
                    .trim()
                    .replaceAll("\\s+", " ");

            Pattern srPattern = Pattern.compile(
                    "\\b[A-Z]{3}-?S\\d+\\b",
                    Pattern.CASE_INSENSITIVE
            );

            Matcher matcher =
                    srPattern.matcher(
                            srText
                    );

            if (!matcher.find()) {

                LoggerUtils.error(
                        "Network Complaint SR number "
                                + "was not found in success popup"
                                + " | Popup text: "
                                + srText
                );

                return false;
            }

            String srNumber =
                    matcher.group()
                            .trim()
                            .toUpperCase();

            NetworkComplaintContext.addSrNumber(
                    srNumber
            );

            LoggerUtils.info(
                    "Network Complaint SR number captured"
                            + " | SR number: "
                            + srNumber
                            + " | Captured count: "
                            + NetworkComplaintContext
                                    .getSrCount()
            );

            return true;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Network Complaint SR capture failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    //--------------------------------Close the success popup--------------------------------
    public void closeNetworkComplaintSuccessPopup() {

        LoggerUtils.info(
                "Closing Network Complaint success popup"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        WebElement okButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        networkComplaintSuccessOkButton
                )
        );

        safeClick(
                okButton
        );

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        networkComplaintSuccessPopup
                )
        );

        LoggerUtils.info(
                "Network Complaint success popup closed"
        );
    }

    //--------------------------------Return using the breadcrumb Home button-------------------------
    public void returnFromGuidedJourneyUsingHome() {

        LoggerUtils.info(
                "Returning from Guided Journey using Home"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement homeButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        guidedJourneyHomeButton
                )
        );

        scrollToElement(
                homeButton
        );

        safeClick(
                homeButton
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        customerSearchInput
                )
        );

        LoggerUtils.info(
                "Returned from Guided Journey successfully"
        );
    }

    //--------------------------------------Add SR History locators to NetworkPage.java---------------------
    private final By quickLinksDropdown =
            By.id("quickLinksSelect");

    private final By srHistoryCard = By.xpath(
            "//div[contains(@id,'SR_HISTORY')]"
    );

    private final By srHistorySearchBox = By.xpath(
            "//div[contains(@id,'SR_HISTORY')]"
                    + "//input[@placeholder='Search...']"
    );
    //----------------Dynamic SR cell:-------------
    private By srHistoryNumberCell(
            String srNumber) {

        return By.xpath(
                "//div[contains(@id,'SR_HISTORY')]"
                        + "//td[contains(@class,'clickable-cell')"
                        + " and (@title='"
                        + srNumber
                        + "'"
                        + " or normalize-space()='"
                        + srNumber
                        + "')]"
        );
    }
    //------------------------Open SR History--------------------
    public void openSrHistoryForNetworkValidation() {

        LoggerUtils.info(
                "Opening SR History for "
                        + "Network Complaint validation"
        );

        WebElement dropdown =
                Wait.waitForVisibility(
                        quickLinksDropdown
                );

        Select select =
                new Select(dropdown);

        select.selectByVisibleText(
                "SR History"
        );

        Wait.waitForVisibility(
                srHistoryCard
        );

        LoggerUtils.info(
                "SR History opened successfully"
        );
    }
    //------------------------Validate that both SRs exist----------------------
    public boolean areBothNetworkComplaintSrsDisplayed() {

        List<String> srNumbers =
                NetworkComplaintContext
                        .getSrNumbers();

        LoggerUtils.info(
                "Validating Network Complaint SRs "
                        + "in SR History"
                        + " | Captured SR count: "
                        + srNumbers.size()
        );

        if (srNumbers.size() != 2) {

            LoggerUtils.error(
                    "Expected exactly two Network Complaint SRs"
                            + " | Actual count: "
                            + srNumbers.size()
            );

            return false;
        }

        Wait.waitForVisibility(
                srHistoryCard
        );

        boolean allDisplayed = true;

        for (String srNumber : srNumbers) {

            boolean displayed =
                    isNetworkSrDisplayedInHistory(
                            srNumber
                    );

            LoggerUtils.info(
                    "Network Complaint SR History validation"
                            + " | SR number: "
                            + srNumber
                            + " | Displayed: "
                            + displayed
            );

            if (!displayed) {
                allDisplayed = false;
            }
        }

        LoggerUtils.info(
                "Both Network Complaint SRs validation"
                        + " | Result: "
                        + allDisplayed
        );

        return allDisplayed;
    }
    //------------------Helper:----------------
    private boolean isNetworkSrDisplayedInHistory(
            String srNumber) {

        try {
            List<WebElement> visibleCells =
                    DriverFactory.getDriver()
                            .findElements(
                                    srHistoryNumberCell(
                                            srNumber
                                    )
                            );

            boolean directlyVisible =
                    visibleCells.stream()
                            .anyMatch(element -> {
                                try {
                                    return element.isDisplayed();

                                } catch (Exception exception) {
                                    return false;
                                }
                            });

            if (directlyVisible) {
                return true;
            }

            LoggerUtils.info(
                    "SR was not directly visible. "
                            + "Searching SR History"
                            + " | SR number: "
                            + srNumber
            );

            WebElement searchBox =
                    Wait.waitForVisibility(
                            srHistorySearchBox
                    );

            searchBox.click();

            searchBox.sendKeys(
                    Keys.chord(
                            Keys.CONTROL,
                            "a"
                    )
            );

            searchBox.sendKeys(
                    Keys.BACK_SPACE
            );

            searchBox.sendKeys(
                    srNumber
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(15)
            );

            WebElement matchingCell = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            srHistoryNumberCell(
                                    srNumber
                            )
                    )
            );

            boolean displayed =
                    matchingCell.isDisplayed();

            /*
             * Clear the filter before checking the next SR.
             */
            searchBox = Wait.waitForVisibility(
                    srHistorySearchBox
            );

            searchBox.click();

            searchBox.sendKeys(
                    Keys.chord(
                            Keys.CONTROL,
                            "a"
                    )
            );

            searchBox.sendKeys(
                    Keys.BACK_SPACE
            );

            return displayed;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Network Complaint SR was not found "
                            + "in SR History"
                            + " | SR number: "
                            + srNumber
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    //-------------------------Add the Network Validation section locator----------------------
    private final By networkValidationSection = By.xpath(
            "//div[contains(@class,'na-card-container')]"
                    + "[.//span[contains(@class,'na-heading')"
                    + " and normalize-space()='Network Validation']]"
    );
    //-------------------------------Validate the Network Validation section--------------------
    public boolean isNetworkValidationSectionDisplayed() {

        try {
            LoggerUtils.info(
                    "Validating Network Validation section"
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(30)
            );

            WebElement section = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            networkValidationSection
                    )
            );

            scrollToElement(
                    section
            );

            boolean displayed =
                    section.isDisplayed();

            LoggerUtils.info(
                    "Network Validation section state"
                            + " | Displayed: "
                            + displayed
            );

            return displayed;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Network Validation section was not displayed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    //------------------------------Add a generic field-display method--------------------------
    public boolean isNetworkPreCheckFieldDisplayed(
            String fieldName) {

        if (fieldName == null
                || fieldName.isBlank()) {

            throw new IllegalArgumentException(
                    "Network pre-check field name cannot be blank"
            );
        }

        try {
            LoggerUtils.info(
                    "Validating Network pre-check field"
                            + " | Field: "
                            + fieldName
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(30)
            );

            WebElement field = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            networkStatusItem(
                                    fieldName
                            )
                    )
            );

            scrollToElement(
                    field
            );

            boolean displayed =
                    field.isDisplayed();

            LoggerUtils.info(
                    "Network pre-check field state"
                            + " | Field: "
                            + fieldName
                            + " | Displayed: "
                            + displayed
            );

            return displayed;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Network pre-check field was not displayed"
                            + " | Field: "
                            + fieldName
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    //-----------------------------generic SR Details locator---------------------------
    private final By srViewModal =
            By.id("srViewModal");

    private final By srViewSrNumber = By.xpath(
            "//div[@id='srViewModal']"
                    + "//span[contains(@class,'srv5-main-srno')]"
    );
    //--------------------------------Add a generic field-value locator:-----------------
    private By srDetailValue(
            String fieldLabel) {

        return By.xpath(
                "//div[@id='srViewModal']"
                        + "//div[contains(@class,'srv5-field')]"
                        + "[.//div[contains(@class,'srv5-field-label')"
                        + " and normalize-space()='"
                        + fieldLabel
                        + "']]"
                        + "//div[contains(@class,'srv5-field-value')][1]"
        );
    }
    //------------------Validate the latest SR in history----------------------
    public boolean isLatestNetworkSrDisplayedInHistory() {

        try {
            String latestSrNumber =
                    NetworkComplaintContext
                            .getLatestSrNumber();

            LoggerUtils.info(
                    "Validating latest Network SR "
                            + "in SR History"
                            + " | SR number: "
                            + latestSrNumber
            );

            Wait.waitForVisibility(
                    srHistoryCard
            );

            List<WebElement> matchingCells =
                    DriverFactory.getDriver()
                            .findElements(
                                    srHistoryNumberCell(
                                            latestSrNumber
                                    )
                            );

            boolean directlyVisible =
                    matchingCells.stream()
                            .anyMatch(element -> {
                                try {
                                    return element.isDisplayed();

                                } catch (
                                        StaleElementReferenceException exception) {

                                    return false;

                                } catch (Exception exception) {

                                    return false;
                                }
                            });

            if (directlyVisible) {

                LoggerUtils.info(
                        "Latest Network SR is directly visible "
                                + "in SR History"
                );

                return true;
            }

            LoggerUtils.info(
                    "Latest Network SR is not directly visible. "
                            + "Searching in SR History."
            );

            WebElement searchBox =
                    Wait.waitForVisibility(
                            srHistorySearchBox
                    );

            searchBox.click();

            searchBox.sendKeys(
                    Keys.chord(
                            Keys.CONTROL,
                            "a"
                    )
            );

            searchBox.sendKeys(
                    Keys.BACK_SPACE
            );

            searchBox.sendKeys(
                    latestSrNumber
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(15)
            );

            WebElement matchingCell =
                    wait.until(
                            ExpectedConditions
                                    .visibilityOfElementLocated(
                                            srHistoryNumberCell(
                                                    latestSrNumber
                                            )
                                    )
                    );

            boolean displayed =
                    matchingCell.isDisplayed();

            LoggerUtils.info(
                    "Latest Network SR search result"
                            + " | SR number: "
                            + latestSrNumber
                            + " | Displayed: "
                            + displayed
            );

            return displayed;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Latest Network SR was not found "
                            + "in SR History"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    //---------------------------Open the latest Network SR details-------------------------
    public void openLatestNetworkSrDetails() {

        String latestSrNumber =
                NetworkComplaintContext
                        .getLatestSrNumber();

        LoggerUtils.info(
                "Opening latest Network SR details"
                        + " | SR number: "
                        + latestSrNumber
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement srCell = wait.until(
                ExpectedConditions.elementToBeClickable(
                        srHistoryNumberCell(
                                latestSrNumber
                        )
                )
        );

        scrollToElement(
                srCell
        );

        safeClick(
                srCell
        );

        WebElement modal = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        srViewModal
                )
        );

        String displayedSrNumber =
                wait.until(
                        ExpectedConditions
                                .visibilityOfElementLocated(
                                        srViewSrNumber
                                )
                )
                .getText()
                .trim()
                .replaceAll("\\s+", " ");

        boolean correctSrOpened =
                displayedSrNumber.contains(
                        latestSrNumber
                );

        LoggerUtils.info(
                "Network SR details opened"
                        + " | Modal displayed: "
                        + modal.isDisplayed()
                        + " | Expected SR opened: "
                        + correctSrOpened
        );

        if (!correctSrOpened) {

            throw new IllegalStateException(
                    "Incorrect Network SR details were opened"
                            + " | Expected: "
                            + latestSrNumber
                            + " | Actual displayed value: "
                            + displayedSrNumber
            );
        }
    }

    //-------------------------------Validate Request or Complaint category-----------------------
    public boolean isCreatedNetworkSrCategory(
            String expectedCategory) {

        if (expectedCategory == null
                || expectedCategory.isBlank()) {

            throw new IllegalArgumentException(
                    "Expected SR category cannot be blank"
            );
        }

        String normalizedExpectedCategory =
                expectedCategory.trim()
                        .toUpperCase();

        if (!"REQUEST".equals(
                normalizedExpectedCategory)
                && !"COMPLAINT".equals(
                        normalizedExpectedCategory)) {

            throw new IllegalArgumentException(
                    "Unsupported Network SR category: "
                            + expectedCategory
                            + ". Supported categories are "
                            + "REQUEST and COMPLAINT."
            );
        }

        try {
            LoggerUtils.info(
                    "Validating created Network SR category"
                            + " | Expected category: "
                            + normalizedExpectedCategory
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(20)
            );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            srViewModal
                    )
            );

            WebElement categoryElement =
                    wait.until(
                            ExpectedConditions
                                    .visibilityOfElementLocated(
                                            srDetailValue(
                                                    "Category"
                                            )
                                    )
                    );

            scrollToElement(
                    categoryElement
            );

            String actualCategory =
                    categoryElement.getText()
                            .trim()
                            .replaceAll("\\s+", " ")
                            .toUpperCase();

            boolean matches =
                    normalizedExpectedCategory.equals(
                            actualCategory
                    );

            LoggerUtils.info(
                    "Network SR category validation"
                            + " | Expected: "
                            + normalizedExpectedCategory
                            + " | Actual: "
                            + actualCategory
                            + " | Matched: "
                            + matches
            );

            return matches;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Network SR category validation failed"
                            + " | Expected category: "
                            + normalizedExpectedCategory
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    //----------------------//------------validate Category, Type, Sub-Type, and Sub-SubType together------------
    public boolean validateNetworkSrDetails(
            String expectedCategory,
            String expectedType,
            String expectedSubType,
            String expectedSubSubType) {

        try {
            LoggerUtils.info(
                    "Validating Network SR classification details"
            );

            String actualCategory =
                    Wait.waitForVisibility(
                            srDetailValue(
                                    "Category"
                            )
                    )
                    .getText()
                    .trim()
                    .replaceAll("\\s+", " ");

            String actualType =
                    Wait.waitForVisibility(
                            srDetailValue(
                                    "Type"
                            )
                    )
                    .getText()
                    .trim()
                    .replaceAll("\\s+", " ");

            String actualSubType =
                    Wait.waitForVisibility(
                            srDetailValue(
                                    "Sub-Type"
                            )
                    )
                    .getText()
                    .trim()
                    .replaceAll("\\s+", " ");

            String actualSubSubType =
                    Wait.waitForVisibility(
                            srDetailValue(
                                    "Sub-SubType"
                            )
                    )
                    .getText()
                    .trim()
                    .replaceAll("\\s+", " ");

            boolean categoryMatches =
                    expectedCategory.equalsIgnoreCase(
                            actualCategory
                    );

            boolean typeMatches =
                    expectedType.equalsIgnoreCase(
                            actualType
                    );

            boolean subTypeMatches =
                    expectedSubType.equalsIgnoreCase(
                            actualSubType
                    );

            boolean subSubTypeMatches =
                    expectedSubSubType.equalsIgnoreCase(
                            actualSubSubType
                    );

            LoggerUtils.info(
                    "Network SR detail validation"
                            + " | Expected category: "
                            + expectedCategory
                            + " | Actual category: "
                            + actualCategory
                            + " | Category matched: "
                            + categoryMatches
                            + " | Expected type: "
                            + expectedType
                            + " | Actual type: "
                            + actualType
                            + " | Type matched: "
                            + typeMatches
                            + " | Expected sub-type: "
                            + expectedSubType
                            + " | Actual sub-type: "
                            + actualSubType
                            + " | Sub-Type matched: "
                            + subTypeMatches
                            + " | Expected sub-sub-type: "
                            + expectedSubSubType
                            + " | Actual sub-sub-type: "
                            + actualSubSubType
                            + " | Sub-SubType matched: "
                            + subSubTypeMatches
            );

            return categoryMatches
                    && typeMatches
                    && subTypeMatches
                    && subSubTypeMatches;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Network SR detail validation failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    //---------------------generic section locator--------------------
    private By networkSection(
            String sectionName) {

        return By.xpath(
                "//div[contains(@class,'na-card-container')]"
                        + "[.//span[contains(@class,'na-heading')"
                        + " and normalize-space()='"
                        + sectionName
                        + "']]"
        );
    }

    //-------------------------section-scoped field locator----------------
    private By networkStatusItemInSection(
            String sectionName,
            String fieldName) {

        return By.xpath(
                "//div[contains(@class,'na-card-container')]"
                        + "[.//span[contains(@class,'na-heading')"
                        + " and normalize-space()='"
                        + sectionName
                        + "']]"
                        + "//div[contains(@class,'na-status-item')]"
                        + "[.//span[normalize-space()='"
                        + fieldName
                        + "']]"
        );
    }
    //-----------------------section-scoped green and red locators--------------------
    private By greenIndicatorInSection(
            String sectionName,
            String fieldName) {

        return By.xpath(
                "//div[contains(@class,'na-card-container')]"
                        + "[.//span[contains(@class,'na-heading')"
                        + " and normalize-space()='"
                        + sectionName
                        + "']]"
                        + "//div[contains(@class,'na-status-item')]"
                        + "[.//span[normalize-space()='"
                        + fieldName
                        + "']]"
                        + "//*[local-name()='svg'"
                        + " and @data-icon='circle-check'"
                        + " and not(contains(@class,'error-color'))]"
        );
    }

    private By redIndicatorInSection(
            String sectionName,
            String fieldName) {

        return By.xpath(
                "//div[contains(@class,'na-card-container')]"
                        + "[.//span[contains(@class,'na-heading')"
                        + " and normalize-space()='"
                        + sectionName
                        + "']]"
                        + "//div[contains(@class,'na-status-item')]"
                        + "[.//span[normalize-space()='"
                        + fieldName
                        + "']]"
                        + "//*[local-name()='svg'"
                        + " and ("
                        + "@data-icon='circle-xmark'"
                        + " or contains(@class,'error-color')"
                        + ")]"
        );
    }

    //--------------------------Add section display validation------------------------------
    public boolean isNetworkSectionDisplayed(
            String sectionName) {

        if (sectionName == null
                || sectionName.isBlank()) {

            throw new IllegalArgumentException(
                    "Network section name cannot be blank"
            );
        }

        try {
            LoggerUtils.info(
                    "Validating Network section"
                            + " | Section: "
                            + sectionName
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(30)
            );

            WebElement section = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            networkSection(
                                    sectionName
                            )
                    )
            );

            scrollToElement(
                    section
            );

            boolean displayed =
                    section.isDisplayed();

            LoggerUtils.info(
                    "Network section validation"
                            + " | Section: "
                            + sectionName
                            + " | Displayed: "
                            + displayed
            );

            return displayed;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Network section was not displayed"
                            + " | Section: "
                            + sectionName
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    //--------------------------------non-mandatory indicator logging---------------------------
    public void logNetworkIndicatorState(
            String sectionName,
            String fieldName) {

        LoggerUtils.info(
                "Reading Network indicator state"
                        + " | Section: "
                        + sectionName
                        + " | Field: "
                        + fieldName
        );

        try {
            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(20)
            );

            WebElement statusItem = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            networkStatusItemInSection(
                                    sectionName,
                                    fieldName
                            )
                    )
            );

            scrollToElement(
                    statusItem
            );

            boolean greenDisplayed =
                    DriverFactory.getDriver()
                            .findElements(
                                    greenIndicatorInSection(
                                            sectionName,
                                            fieldName
                                    )
                            )
                            .stream()
                            .anyMatch(element -> {
                                try {
                                    return element.isDisplayed();

                                } catch (Exception exception) {
                                    return false;
                                }
                            });

            boolean redDisplayed =
                    DriverFactory.getDriver()
                            .findElements(
                                    redIndicatorInSection(
                                            sectionName,
                                            fieldName
                                    )
                            )
                            .stream()
                            .anyMatch(element -> {
                                try {
                                    return element.isDisplayed();

                                } catch (Exception exception) {
                                    return false;
                                }
                            });

            String indicatorState;

            if (greenDisplayed
                    && !redDisplayed) {

                indicatorState = "GREEN";

            } else if (redDisplayed
                    && !greenDisplayed) {

                indicatorState = "RED";

            } else if (greenDisplayed
                    && redDisplayed) {

                indicatorState = "AMBIGUOUS";

            } else {

                indicatorState = "UNKNOWN";
            }

            LoggerUtils.info(
                    "NETWORK INDICATOR OBSERVATION"
                            + " | Section: "
                            + sectionName
                            + " | Field: "
                            + fieldName
                            + " | State: "
                            + indicatorState
                            + " | Green displayed: "
                            + greenDisplayed
                            + " | Red displayed: "
                            + redDisplayed
            );

        } catch (Exception exception) {

            /*
             * Observation only:
             * Do not fail the scenario at this stage.
             */
            LoggerUtils.error(
                    "NETWORK INDICATOR OBSERVATION"
                            + " | Section: "
                            + sectionName
                            + " | Field: "
                            + fieldName
                            + " | State: NOT AVAILABLE"
                            + " | Reason: "
                            + exception.getMessage()
            );
        }
    }

    //-----------------------Network Enquiry locators----------------------
    private final By networkEnquiryModal = By.xpath(
            "//div[contains(@class,'guided-network-modal')]"
                    + "[.//span[contains(@class,'page-title')"
                    + " and contains("
                    + "translate(normalize-space(.),"
                    + "'abcdefghijklmnopqrstuvwxyz',"
                    + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ'),"
                    + "'ENQUIRY')]]"
    );

    private final By networkEnquirySubmitButton = By.xpath(
            "//div[contains(@class,'guided-network-modal')]"
                    + "[.//span[contains(@class,'page-title')"
                    + " and contains("
                    + "translate(normalize-space(.),"
                    + "'abcdefghijklmnopqrstuvwxyz',"
                    + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ'),"
                    + "'ENQUIRY')]]"
                    + "//div[contains(@class,'form-footer')]"
                    + "//button[contains(@class,'gj-submit-btn')"
                    + " and normalize-space()='Submit']"
    );
    //--------------------generic Network SR success locators-----------------
    private final By networkSrSuccessPopup = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]"
                    + "[.//p[contains(@class,'bodyMsgText')"
                    + " and ("
                    + "normalize-space()='SR Submitted Successfully'"
                    + " or normalize-space()='Enquiry Submitted Successfully'"
                    + ")]]"
    );

    private final By networkSrSuccessMessage = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]"
                    + "//p[contains(@class,'bodyMsgText')"
                    + " and ("
                    + "normalize-space()='SR Submitted Successfully'"
                    + " or normalize-space()='Enquiry Submitted Successfully'"
                    + ")]"
    );

    private final By networkSrNumber = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]"
                    + "[.//p[contains(@class,'bodyMsgText')"
                    + " and ("
                    + "normalize-space()='SR Submitted Successfully'"
                    + " or normalize-space()='Enquiry Submitted Successfully'"
                    + ")]]"
                    + "//*[contains(@class,'infoLine')"
                    + " and contains(normalize-space(.),'SR #')]"
    );

    private final By networkSrSuccessOkButton = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]"
                    + "[.//p[contains(@class,'bodyMsgText')"
                    + " and ("
                    + "normalize-space()='SR Submitted Successfully'"
                    + " or normalize-space()='Enquiry Submitted Successfully'"
                    + ")]]"
                    + "//button[@type='button'"
                    + " and normalize-space()='OK']"
    );

    //-----------------------Validate Network Enquiry form----------------------
    public boolean isNetworkEnquiryFormDisplayed() {

        try {
            LoggerUtils.info(
                    "Validating Network Enquiry form"
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(20)
            );

            WebElement enquiryModal = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            networkEnquiryModal
                    )
            );

            boolean displayed =
                    enquiryModal.isDisplayed();

            LoggerUtils.info(
                    "Network Enquiry form state"
                            + " | Displayed: "
                            + displayed
            );

            return displayed;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Network Enquiry form was not displayed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    //-------------------------Submit Network Enquiry-------------------
    public void submitNetworkEnquiry() {

        LoggerUtils.info(
                "Submitting Network Enquiry"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement submitButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        networkEnquirySubmitButton
                )
        );

        String disabled =
                submitButton.getAttribute(
                        "disabled"
                );

        String ariaDisabled =
                submitButton.getAttribute(
                        "aria-disabled"
                );

        if (!submitButton.isEnabled()
                || disabled != null
                || "true".equalsIgnoreCase(
                        ariaDisabled
                )) {

            throw new IllegalStateException(
                    "Network Enquiry Submit button is disabled"
            );
        }

        scrollToElement(
                submitButton
        );

        safeClick(
                submitButton
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        networkSrSuccessPopup
                )
        );

        LoggerUtils.info(
                "Network Enquiry submitted"
                        + " | Success popup displayed: true"
        );
    }

    //---------------------Validate generic Network SR submission----------------------
    public boolean isNetworkSrSubmittedSuccessfully() {

        try {
            WebElement successMessage =
                    Wait.waitForVisibility(
                            networkSrSuccessMessage
                    );

            String actualMessage =
                    successMessage.getText()
                            .trim()
                            .replaceAll("\\s+", " ");

            boolean validMessage =
                    "SR Submitted Successfully"
                            .equalsIgnoreCase(
                                    actualMessage
                            )
                    || "Enquiry Submitted Successfully"
                            .equalsIgnoreCase(
                                    actualMessage
                            );

            LoggerUtils.info(
                    "Network SR submission validation"
                            + " | Actual message: "
                            + actualMessage
                            + " | Valid success message: "
                            + validMessage
            );

            return successMessage.isDisplayed()
                    && validMessage;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Network SR submission validation failed"
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    //---------------------Capture generic Network SR number---------------------------
    public boolean captureNetworkSrNumber() {

        try {
            LoggerUtils.info(
                    "Capturing Network SR number"
            );

            String srText =
                    Wait.waitForVisibility(
                            networkSrNumber
                    )
                    .getText()
                    .trim()
                    .replaceAll("\\s+", " ");

            Pattern srPattern = Pattern.compile(
                    "\\b[A-Z]{3}-?S\\d+\\b",
                    Pattern.CASE_INSENSITIVE
            );

            Matcher matcher =
                    srPattern.matcher(
                            srText
                    );

            if (!matcher.find()) {

                LoggerUtils.error(
                        "Network SR number was not found"
                                + " | Popup text: "
                                + srText
                );

                return false;
            }

            String srNumber =
                    matcher.group()
                            .trim()
                            .toUpperCase();

            NetworkComplaintContext.addSrNumber(
                    srNumber
            );

            LoggerUtils.info(
                    "Network SR number captured"
                            + " | SR number: "
                            + srNumber
                            + " | Captured count: "
                            + NetworkComplaintContext
                                    .getSrCount()
            );

            return true;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Network SR number capture failed"
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    //-----------------------------------Close generic Network SR success popup------------------

    public void closeNetworkSrSuccessPopup() {

        LoggerUtils.info(
                "Closing Network SR success popup"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        WebElement okButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        networkSrSuccessOkButton
                )
        );

        safeClick(
                okButton
        );

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        networkSrSuccessPopup
                )
        );

        LoggerUtils.info(
                "Network SR success popup closed"
        );
    }

    //--------------------------


}

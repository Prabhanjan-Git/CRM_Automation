package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;
import base.BasePage;
import base.DriverFactory;
import core.LoggerUtils;
import utils.FileUploadUtils;
import utils.ScenarioContext;

public class PwdUpdatePage extends BasePage {

    private String selectedDocumentName;

    private final By globalSearchInput = By.xpath(
            "//input[@id='searchNumber'"
                    + " and contains(@class,'crm-search-input')"
                    + " and not(@disabled)]"
    );

    private final By globalSearchClearButton = By.xpath(
            "//div[contains(@class,'crm-search-control')]"
                    + "//span[@role='button'"
                    + " and @aria-label='Clear search']"
    );

    private final By updateProfileSuggestion = By.xpath(
            "//div[contains(@class,'crm-search-suggestions')]"
                    + "//button[@type='button'"
                    + " and contains(@class,'crm-search-suggestion-item')]"
                    + "[translate(normalize-space(.),"
                    + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ',"
                    + "'abcdefghijklmnopqrstuvwxyz')="
                    + "'update profile']"
    );

    private final By guidedJourneyPopover = By.xpath(
            "//div[contains(@class,'guided-popover')]"
                    + "[.//div[contains(@class,'guided-popover-header')"
                    + " and normalize-space()='What is your Query?']]"
    );

    private final By pwdUpdateJourneyCard = By.xpath(
            "//div[contains(@class,'guided-popover')]"
                    + "//button[contains(@class,'guided-journey-card')]"
                    + "[.//div[contains(@class,'journey-title')"
                    + " and normalize-space()='PWD Update']]"
                    + "[.//div[contains(@class,'journey-desc')"
                    + " and contains(normalize-space(.),'PWD update')]]"
    );

    /*
     * Security-question popup.
     */
//    private final By securityQuestionList = By.xpath(
//            "//div[contains(@class,'simex-question-list')]"
//                    + "[.//div[contains(@class,'simex-question-row')]]"
//    );
//
//    private final By unansweredYesOptions = By.xpath(
//            "//div[contains(@class,'simex-question-row')]"
//                    + "[not(.//div[contains(@class,'simex-question-number')"
//                    + " and contains(@class,'completed')])]"
//                    + "//label[.//input[@type='radio']"
//                    + " and .//span[normalize-space()='Yes']]"
//    );

    private final By pwdSecurityModal = By.xpath(
            "//div[contains(@class,'modal-content')]"
                    + "[.//div[contains(@class,'modal-title')"
                    + " and normalize-space()="
                    + "'Verify Customer To Update PWD Status']]"
    );

    private final By pwdSecurityQuestionRows = By.xpath(
            "//div[contains(@class,'modal-content')]"
                    + "[.//div[contains(@class,'modal-title')"
                    + " and normalize-space()="
                    + "'Verify Customer To Update PWD Status']]"
                    + "//div[contains(@class,'simex-question-row')]"
    );

    private final By pwdCompletedSecurityQuestions = By.xpath(
            "//div[contains(@class,'modal-content')]"
                    + "[.//div[contains(@class,'modal-title')"
                    + " and normalize-space()="
                    + "'Verify Customer To Update PWD Status']]"
                    + "//div[contains(@class,'simex-question-row')]"
                    + "[.//div[contains(@class,'simex-question-number')"
                    + " and contains(@class,'completed')]]"
    );


    private final By pwdUnansweredYesOptions = By.xpath(
            "//div[contains(@class,'modal-content')]"
                    + "[.//div[contains(@class,'modal-title')"
                    + " and normalize-space()="
                    + "'Verify Customer To Update PWD Status']]"
                    + "//div[contains(@class,'simex-question-row')]"
                    + "[not(.//div[contains(@class,'simex-question-number')"
                    + " and contains(@class,'completed')])]"
                    + "//label[.//input[@type='radio']"
                    + " and .//span[normalize-space()='Yes']]"
    );


    /*
     * PWD Category Change form.
     */
    private final By pwdRequestModal = By.xpath(
            "//div[contains(@class,'guided-network-modal')]"
                    + "[.//div[contains(@class,'form-field')]"
                    + "[.//label[contains("
                    + "normalize-space(.),'PwD Flag')]]]"
                    + "[.//div[contains(@class,'form-field')]"
                    + "[.//label[contains("
                    + "normalize-space(.),"
                    + "'Percentage of Disability')]]]"
    );

    private By pwdFieldContainer(
            String label) {

        return By.xpath(
                "//div[contains(@class,'guided-network-modal')]"
                        + "//div[contains(@class,'form-field')]"
                        + "[.//label[contains(normalize-space(.),'"
                        + label
                        + "')]]"
        );
    }

    private By pwdSelectByLabel(
            String label) {

        return By.xpath(
                "//div[contains(@class,'guided-network-modal')]"
                        + "//div[contains(@class,'form-field')]"
                        + "[.//label[contains(normalize-space(.),'"
                        + label
                        + "')]]"
                        + "//select"
        );
    }

    private By pwdInputByLabel(
            String label) {

        return By.xpath(
                "//div[contains(@class,'guided-network-modal')]"
                        + "//div[contains(@class,'form-field')]"
                        + "[.//label[contains(normalize-space(.),'"
                        + label
                        + "')]]"
                        + "//input"
        );
    }

    /*
     * Document section.
     */
    private final By documentUploadSection = By.xpath(
            "//div[contains(@class,'guided-network-modal')]"
                    + "//div[contains(@class,'attach-docs-container')]"
                    + "[.//span[contains(@class,'attach-docs-label')"
                    + " and normalize-space()='Upload Documents']]"
    );

    private final By documentTypeValue = By.xpath(
            "//div[contains(@class,'attach-docs-container')]"
                    + "//span[contains(@class,"
                    + "'attach-docs-doctype-chip-value')]"
    );

    private final By uploadCounter = By.xpath(
            "//div[contains(@class,'attach-docs-container')]"
                    + "//span[contains(@class,'attach-docs-counter')]"
    );

    private final By uploadRulesNote = By.xpath(
            "//div[contains(@class,'attach-docs-container')]"
                    + "//p[contains(@class,'attach-docs-note')]"
    );

    /*
     * Locate the actual hidden file input, not the Choose file label.
     * The generated ID is intentionally not hardcoded.
     */
    private final By pwdDocumentFileInput = By.xpath(
            "//div[contains(@class,'attach-docs-container')]"
                    + "//input[@type='file'"
                    + " and contains(@class,'attach-docs-file-input')]"
    );

    private final By documentUploadButton = By.xpath(
            "//div[contains(@class,'attach-docs-container')]"
                    + "//button[@type='button'"
                    + " and contains(@class,'attach-docs-upload-btn')"
                    + " and normalize-space()='Upload']"
    );

    private final By pwdSubmitButton = By.xpath(
            "//div[contains(@class,'guided-network-modal')]"
                    + "//div[contains(@class,'form-footer')]"
                    + "//button[contains(@class,'gj-submit-btn')"
                    + " and normalize-space()='Submit']"
    );

    private By uploadedDocumentRow(
            String fileName) {

        return By.xpath(
                "//div[contains(@class,'attach-docs-doc-row')]"
                        + "[.//span[contains(@class,'attach-docs-doc-name')"
                        + " and (@title='"
                        + fileName
                        + "'"
                        + " or normalize-space()='"
                        + fileName
                        + "')]]"
        );
    }

    private By uploadedDocumentStatus(
            String fileName) {

        return By.xpath(
                "//div[contains(@class,'attach-docs-doc-row')]"
                        + "[.//span[contains(@class,'attach-docs-doc-name')"
                        + " and (@title='"
                        + fileName
                        + "'"
                        + " or normalize-space()='"
                        + fileName
                        + "')]]"
                        + "//span[contains(@class,"
                        + "'attach-docs-doc-status-text')]"
        );
    }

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

    private void scrollToElement(
            WebElement element) {

        ((JavascriptExecutor)
                DriverFactory.getDriver())
                .executeScript(
                        "arguments[0].scrollIntoView("
                                + "{block:'center',"
                                + "inline:'nearest'});",
                        element
                );
    }

    private void safeClick(
            WebElement element) {

        try {
            element.click();

        } catch (Exception exception) {

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            element
                    );
        }
    }

    //---------------------------Guided-journey search methods---------------------------

    public void searchForUpdateProfileJourney(
            String searchText) {

        if (searchText == null
                || searchText.isBlank()) {

            throw new IllegalArgumentException(
                    "Update Profile search text cannot be blank"
            );
        }

        LoggerUtils.info(
                "Searching for Update Profile guided journey"
                        + " | Search text: "
                        + searchText
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement searchInput = wait.until(driver ->
                findVisibleEnabledElement(
                        globalSearchInput
                )
        );

        scrollToElement(
                searchInput
        );

        WebElement clearButton =
                findVisibleEnabledElement(
                        globalSearchClearButton
                );

        if (clearButton != null) {

            LoggerUtils.info(
                    "Clearing CRM Global Search "
                            + "using Clear button"
            );

            safeClick(
                    clearButton
            );

        } else {

            LoggerUtils.info(
                    "CRM Clear button unavailable. "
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

        wait.until(driver -> {

            WebElement currentInput =
                    findVisibleEnabledElement(
                            globalSearchInput
                    );

            if (currentInput == null) {
                return null;
            }

            String value =
                    currentInput.getAttribute(
                            "value"
                    );

            return value == null
                    || value.isBlank()
                    ? true
                    : null;
        });

        /*
         * React may replace the input after clearing it.
         */
        searchInput = wait.until(driver ->
                findVisibleEnabledElement(
                        globalSearchInput
                )
        );

        searchInput.click();

        searchInput.sendKeys(
                searchText
        );

        wait.until(driver -> {

            WebElement currentInput =
                    findVisibleEnabledElement(
                            globalSearchInput
                    );

            if (currentInput == null) {
                return null;
            }

            String actualValue =
                    currentInput.getAttribute(
                            "value"
                    );

            return actualValue != null
                    && actualValue.trim()
                            .equalsIgnoreCase(
                                    searchText.trim()
                            )
                    ? true
                    : null;
        });

        LoggerUtils.info(
                "Update Profile search text entered"
                        + " | Search text: "
                        + searchText
        );

        WebElement visibleSuggestion = wait
                .ignoring(
                        StaleElementReferenceException.class
                )
                .until(driver -> {

                    List<WebElement> suggestions =
                            driver.findElements(
                                    updateProfileSuggestion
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
                            "Update Profile suggestion state"
                                    + " | Total matches: "
                                    + suggestions.size()
                                    + " | Visible matches: "
                                    + visibleCount
                    );

                    return suggestions.stream()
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
                });

        LoggerUtils.info(
                "Visible Update Profile suggestion displayed"
                        + " | Suggestion text: "
                        + visibleSuggestion.getText()
                                .trim()
        );
    }

    public void selectUpdateProfileSuggestion() {

        LoggerUtils.info(
                "Selecting visible Update Profile suggestion"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement visibleSuggestion = wait
                .ignoring(
                        StaleElementReferenceException.class
                )
                .until(driver -> {

                    List<WebElement> suggestions =
                            driver.findElements(
                                    updateProfileSuggestion
                            );

                    LoggerUtils.info(
                            "Matching Update Profile suggestions found: "
                                    + suggestions.size()
                    );

                    return suggestions.stream()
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
                });

        scrollToElement(
                visibleSuggestion
        );

        try {
            visibleSuggestion.click();

            LoggerUtils.info(
                    "Update Profile suggestion clicked "
                            + "using Selenium"
            );

        } catch (
                StaleElementReferenceException exception) {

            LoggerUtils.info(
                    "Update Profile suggestion was refreshed "
                            + "before click. Re-locating."
            );

            visibleSuggestion = wait.until(driver ->
                    driver.findElements(
                            updateProfileSuggestion
                    )
                    .stream()
                    .filter(element -> {
                        try {
                            return element.isDisplayed()
                                    && element.isEnabled();

                        } catch (Exception ignored) {
                            return false;
                        }
                    })
                    .findFirst()
                    .orElse(null)
            );

            visibleSuggestion.click();

        } catch (Exception clickException) {

            LoggerUtils.info(
                    "Normal Update Profile suggestion click failed"
                            + " | Reason: "
                            + clickException.getMessage()
                            + " | Trying JavaScript click"
            );

            visibleSuggestion = wait.until(driver ->
                    driver.findElements(
                            updateProfileSuggestion
                    )
                    .stream()
                    .filter(element -> {
                        try {
                            return element.isDisplayed()
                                    && element.isEnabled();

                        } catch (Exception ignored) {
                            return false;
                        }
                    })
                    .findFirst()
                    .orElse(null)
            );

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            visibleSuggestion
                    );
        }

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        guidedJourneyPopover
                )
        );

        LoggerUtils.info(
                "Update Profile guided journey options displayed"
        );
    }

    public boolean areUpdateProfileJourneyOptionsDisplayed() {

        try {
            return new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(20)
            )
            .until(
                    ExpectedConditions.visibilityOfElementLocated(
                            pwdUpdateJourneyCard
                    )
            )
            .isDisplayed();

        } catch (Exception exception) {

            LoggerUtils.error(
                    "PWD Update journey option was not displayed"
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public void openPwdUpdateJourney() {

        LoggerUtils.info(
                "Opening PWD Update guided journey"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement pwdCard = wait.until(
                ExpectedConditions.elementToBeClickable(
                        pwdUpdateJourneyCard
                )
        );

        scrollToElement(
                pwdCard
        );

        safeClick(
                pwdCard
        );

        /*
         * Depending on previous authentication state,
         * either the security modal or the PWD form
         * may appear.
         */
        String displayedScreen = wait.until(driver -> {

            if (isDisplayed(
                    pwdSecurityModal)) {

                return "SECURITY_MODAL";
            }

            if (isDisplayed(
                    pwdRequestModal)) {

                return "PWD_REQUEST_FORM";
            }

            return null;
        });

        LoggerUtils.info(
                "PWD Update journey opened"
                        + " | Displayed screen: "
                        + displayedScreen
        );
    }
    //---------------------Add a reusable visibility helper----------------
    private boolean isDisplayed(
            By locator) {

        try {
            return DriverFactory.getDriver()
                    .findElements(locator)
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

        } catch (Exception exception) {

            return false;
        }
    }


    //-----------------------Answer all three security questions----------------------------
    public void answerYesToAllPwdSecurityQuestions() {

        LoggerUtils.info(
                "Processing PWD Update security verification"
        );

        WebDriverWait shortWait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(5)
        );

        /*
         * Security verification is optional.
         * The application may directly display the PWD form
         * when the customer is already authenticated.
         */
        try {
            shortWait.until(driver ->
                    isDisplayed(pwdSecurityModal)
                            || isDisplayed(pwdRequestModal)
                            ? true
                            : null
            );

        } catch (TimeoutException exception) {
            throw new TimeoutException(
                    "Neither PWD security verification nor "
                            + "PWD Category Change form was displayed",
                    exception
            );
        }

        /*
         * If the request form is already open,
         * no security answers are required.
         */
        if (isDisplayed(pwdRequestModal)) {
            LoggerUtils.info(
                    "PWD Category Change form is already displayed"
                            + " | Security verification required: false"
            );
            return;
        }

        int totalQuestions =
                DriverFactory.getDriver()
                        .findElements(
                                pwdSecurityQuestionRows
                        )
                        .size();

        int initiallyCompleted =
                DriverFactory.getDriver()
                        .findElements(
                                pwdCompletedSecurityQuestions
                        )
                        .size();

        LoggerUtils.info(
                "PWD security verification state"
                        + " | Total questions: "
                        + totalQuestions
                        + " | Initially completed: "
                        + initiallyCompleted
        );

        int answersSelected = 0;

        /*
         * Use total question count as the safety limit.
         * Do not assume three new clicks are always needed.
         */
        int maximumAttempts =
                Math.max(
                        totalQuestions,
                        1
                );

        while (answersSelected < maximumAttempts) {

            /*
             * Stop immediately if the authentication popup
             * has disappeared or the PWD form has opened.
             */
            if (!isDisplayed(pwdSecurityModal)
                    || isDisplayed(pwdRequestModal)) {

                LoggerUtils.info(
                        "PWD security verification completed"
                                + " | Answers selected by automation: "
                                + answersSelected
                );
                break;
            }

            List<WebElement> unansweredYesOptions =
                    DriverFactory.getDriver()
                            .findElements(
                                    pwdUnansweredYesOptions
                            );

            WebElement nextYesOption =
                    unansweredYesOptions.stream()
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

            /*
             * No unanswered Yes option remains.
             */
            if (nextYesOption == null) {
                LoggerUtils.info(
                        "No unanswered PWD security question "
                                + "was available"
                );
                break;
            }

            scrollToElement(
                    nextYesOption
            );

            safeClick(
                    nextYesOption
            );

            answersSelected++;

            LoggerUtils.info(
                    "PWD security question answered Yes"
                            + " | Answers selected by automation: "
                            + answersSelected
            );

            /*
             * Capture the expected count outside the lambda because
             * answersSelected changes during the loop.
             */
            int expectedCompleted =
                    initiallyCompleted + answersSelected;

            /*
             * Wait briefly for React to either:
             * 1. mark the question completed,
             * 2. close the popup, or
             * 3. display the PWD request form.
             */
            new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(5)
            ).until(driver -> {

                if (!isDisplayed(pwdSecurityModal)) {
                    return true;
                }

                if (isDisplayed(pwdRequestModal)) {
                    return true;
                }

                int currentlyCompleted =
                        driver.findElements(
                                pwdCompletedSecurityQuestions
                        )
                        .size();

                return currentlyCompleted >= expectedCompleted
                        ? true
                        : null;
            });
        }

        /*
         * After authentication, wait for the request form.
         */
        WebDriverWait formWait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(30)
        );

        try {
            formWait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            pwdRequestModal
                    )
            );

        } catch (TimeoutException exception) {
            int finalCompletedCount =
                    DriverFactory.getDriver()
                            .findElements(
                                    pwdCompletedSecurityQuestions
                            )
                            .size();

            boolean securityModalStillDisplayed =
                    isDisplayed(
                            pwdSecurityModal
                    );

            throw new TimeoutException(
                    "PWD Category Change form was not displayed "
                            + "after security verification"
                            + " | Total questions: "
                            + totalQuestions
                            + " | Initially completed: "
                            + initiallyCompleted
                            + " | Answers selected: "
                            + answersSelected
                            + " | Final completed count: "
                            + finalCompletedCount
                            + " | Security modal still displayed: "
                            + securityModalStillDisplayed,
                    exception
            );
        }

        LoggerUtils.info(
                "PWD security verification completed successfully"
                        + " | Initially completed: "
                        + initiallyCompleted
                        + " | Answers selected by automation: "
                        + answersSelected
                        + " | PWD form displayed: true"
        );
    }
    //-----------------------------Validate PWD form and enter mandatory values---------------------
    public boolean isPwdCategoryChangeFormDisplayed() {

        try {
            WebElement modal =
                    new WebDriverWait(
                            DriverFactory.getDriver(),
                            Duration.ofSeconds(20)
                    )
                    .until(
                            ExpectedConditions
                                    .visibilityOfElementLocated(
                                            pwdRequestModal
                                    )
                    );

            boolean displayed =
                    modal.isDisplayed();

            LoggerUtils.info(
                    "PWD Category Change form visibility"
                            + " | Displayed: "
                            + displayed
            );

            return displayed;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "PWD Category Change form was not displayed"
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public void selectPwdDropdownValue(
            String fieldLabel,
            String value) {

        LoggerUtils.info(
                "Selecting PWD field"
                        + " | Field: "
                        + fieldLabel
                        + " | Value: "
                        + value
        );

        WebElement dropdown =
                new WebDriverWait(
                        DriverFactory.getDriver(),
                        Duration.ofSeconds(20)
                )
                .until(
                        ExpectedConditions
                                .visibilityOfElementLocated(
                                        pwdSelectByLabel(
                                                fieldLabel
                                        )
                                )
                );

        Select select =
                new Select(dropdown);

        select.selectByValue(
                value
        );

        String selectedValue =
                select.getFirstSelectedOption()
                        .getAttribute(
                                "value"
                        );

        if (!value.equalsIgnoreCase(
                selectedValue)) {

            throw new IllegalStateException(
                    "PWD dropdown value was not selected"
                            + " | Field: "
                            + fieldLabel
                            + " | Expected: "
                            + value
                            + " | Actual: "
                            + selectedValue
            );
        }

        LoggerUtils.info(
                "PWD dropdown value selected successfully"
                        + " | Field: "
                        + fieldLabel
                        + " | Value: "
                        + value
        );
    }

    public void enterPwdInput(
            String fieldLabel,
            String value) {

        if (value == null
                || value.isBlank()) {

            throw new IllegalArgumentException(
                    fieldLabel
                            + " value cannot be blank"
            );
        }

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        By inputLocator =
                pwdInputByLabel(
                        fieldLabel
                );

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(
                        inputLocator
                )
        );

        scrollToElement(
                input
        );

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
                value
        );

        wait.until(driver -> {

            String currentValue =
                    driver.findElement(
                            inputLocator
                    )
                    .getAttribute(
                            "value"
                    );

            return value.equals(
                    currentValue
            )
                    ? true
                    : null;
        });

        LoggerUtils.info(
                "PWD input entered successfully"
                        + " | Field: "
                        + fieldLabel
        );
    }

    public void enterSearchedCustomerAsCallingContact() {

        String searchedMsisdn =
                ScenarioContext.getSearchedMsisdn();

        enterPwdInput(
                "Calling Contact number",
                searchedMsisdn
        );

        LoggerUtils.info(
                "Searched customer number entered "
                        + "as Calling Contact number"
                        + " | MSISDN available: true"
        );
    }

    //----------------------------Upload-section observation-------------------------------
    public boolean isPwdUploadSectionDisplayed() {

        try {
            WebElement section =
                    new WebDriverWait(
                            DriverFactory.getDriver(),
                            Duration.ofSeconds(20)
                    )
                    .until(
                            ExpectedConditions
                                    .visibilityOfElementLocated(
                                            documentUploadSection
                                    )
                    );

            scrollToElement(
                    section
            );

            return section.isDisplayed();

        } catch (Exception exception) {

            LoggerUtils.error(
                    "PWD document upload section "
                            + "was not displayed"
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public void logPwdUploadConfiguration() {

        LoggerUtils.info(
                "Reading PWD document upload configuration"
        );

        try {
            String documentType =
                    getVisibleText(
                            documentTypeValue
                    );

            String counter =
                    getVisibleText(
                            uploadCounter
                    );

            String rulesNote =
                    getVisibleText(
                            uploadRulesNote
                    );

            LoggerUtils.info(
                    "PWD DOCUMENT UPLOAD CONFIGURATION"
                            + " | Document type: "
                            + documentType
                            + " | Current file count: "
                            + counter
                            + " | Configuration note: "
                            + rulesNote
            );

        } catch (Exception exception) {

            /*
             * Observation only for now.
             */
            LoggerUtils.error(
                    "Unable to log PWD document "
                            + "upload configuration"
                            + " | Reason: "
                            + exception.getMessage()
            );
        }
    }

    private String getVisibleText(
            By locator) {

        WebElement element =
                new WebDriverWait(
                        DriverFactory.getDriver(),
                        Duration.ofSeconds(15)
                )
                .until(
                        ExpectedConditions
                                .visibilityOfElementLocated(
                                        locator
                                )
                );

        String value =
                element.getText()
                        .trim()
                        .replaceAll("\\s+", " ");

        return value.isBlank()
                ? "Blank"
                : value;
    }

    //--------------------Choose and upload the file----------------------------
    public void choosePwdDocument(
            String fileName) {

        if (fileName == null
                || fileName.isBlank()) {

            throw new IllegalArgumentException(
                    "PWD document file name cannot be blank"
            );
        }

        LoggerUtils.info(
                "Choosing PWD document"
                        + " | File name: "
                        + fileName
        );

        selectedDocumentName =
                fileName.trim();

        FileUploadUtils.chooseDocument(
                pwdDocumentFileInput,
                selectedDocumentName,
                "PWD CERTIFICATE"
        );

        LoggerUtils.info(
                "PWD document selected"
                        + " | File name: "
                        + selectedDocumentName
        );
    }

    public void uploadSelectedPwdDocument() {

        if (selectedDocumentName == null
                || selectedDocumentName.isBlank()) {

            throw new IllegalStateException(
                    "No PWD document was selected "
                            + "before upload"
            );
        }

        LoggerUtils.info(
                "Uploading selected PWD document"
                        + " | File name: "
                        + selectedDocumentName
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(30)
        );

        WebElement uploadButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        documentUploadButton
                )
        );

        scrollToElement(
                uploadButton
        );

        safeClick(
                uploadButton
        );

        WebElement uploadedRow = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        uploadedDocumentRow(
                                selectedDocumentName
                        )
                )
        );

        WebElement uploadStatus = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        uploadedDocumentStatus(
                                selectedDocumentName
                        )
                )
        );

        String status =
                uploadStatus.getText()
                        .trim();

        LoggerUtils.info(
                "PWD document upload result"
                        + " | File name: "
                        + selectedDocumentName
                        + " | Row displayed: "
                        + uploadedRow.isDisplayed()
                        + " | Upload status: "
                        + status
        );

        if (!"100%".equals(
                status)) {

            throw new IllegalStateException(
                    "PWD document upload did not reach 100%"
                            + " | Actual status: "
                            + status
            );
        }
    }
    //-------------------------Verify uploaded document and Submit button---------------------
    public boolean isUploadedPwdDocumentDisplayed(
            String fileName) {

        try {
            WebElement documentRow =
                    new WebDriverWait(
                            DriverFactory.getDriver(),
                            Duration.ofSeconds(20)
                    )
                    .until(
                            ExpectedConditions
                                    .visibilityOfElementLocated(
                                            uploadedDocumentRow(
                                                    fileName
                                            )
                                    )
                    );

            WebElement status =
                    DriverFactory.getDriver()
                            .findElement(
                                    uploadedDocumentStatus(
                                            fileName
                                    )
                            );

            String uploadPercentage =
                    status.getText()
                            .trim();

            boolean displayed =
                    documentRow.isDisplayed();

            boolean completed =
                    "100%".equals(
                            uploadPercentage
                    );

            LoggerUtils.info(
                    "Uploaded PWD document validation"
                            + " | File name: "
                            + fileName
                            + " | Displayed: "
                            + displayed
                            + " | Upload completed: "
                            + completed
            );

            return displayed
                    && completed;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Uploaded PWD document was not displayed"
                            + " | File name: "
                            + fileName
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public boolean isPwdUpdateSubmitButtonEnabled() {

        try {
            WebElement submitButton =
                    new WebDriverWait(
                            DriverFactory.getDriver(),
                            Duration.ofSeconds(20)
                    )
                    .until(
                            ExpectedConditions
                                    .visibilityOfElementLocated(
                                            pwdSubmitButton
                                    )
                    );

            scrollToElement(
                    submitButton
            );

            String disabled =
                    submitButton.getAttribute(
                            "disabled"
                    );

            String ariaDisabled =
                    submitButton.getAttribute(
                            "aria-disabled"
                    );

            boolean enabled =
                    submitButton.isDisplayed()
                            && submitButton.isEnabled()
                            && disabled == null
                            && !"true".equalsIgnoreCase(
                                    ariaDisabled
                            );

            LoggerUtils.info(
                    "PWD Update Submit button state"
                            + " | Displayed: "
                            + submitButton.isDisplayed()
                            + " | Enabled: "
                            + submitButton.isEnabled()
                            + " | Disabled attribute: "
                            + disabled
                            + " | Aria-disabled: "
                            + ariaDisabled
                            + " | Usable: "
                            + enabled
            );

            return enabled;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "PWD Update Submit button "
                            + "state validation failed"
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public void submitPwdUpdateRequest() {

        LoggerUtils.info(
                "Submitting PWD Update request"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement submitButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        pwdSubmitButton
                )
        );

        scrollToElement(
                submitButton
        );

        String disabled =
                submitButton.getAttribute(
                        "disabled"
                );

        String ariaDisabled =
                submitButton.getAttribute(
                        "aria-disabled"
                );

        boolean usable =
                submitButton.isDisplayed()
                        && submitButton.isEnabled()
                        && disabled == null
                        && !"true".equalsIgnoreCase(
                                ariaDisabled
                        );

        LoggerUtils.info(
                "PWD Update Submit button state before click"
                        + " | Displayed: "
                        + submitButton.isDisplayed()
                        + " | Enabled: "
                        + submitButton.isEnabled()
                        + " | Disabled attribute: "
                        + disabled
                        + " | Aria-disabled: "
                        + ariaDisabled
                        + " | Usable: "
                        + usable
        );

        if (!usable) {

            throw new IllegalStateException(
                    "PWD Update Submit button is not usable"
                            + " | Enabled: "
                            + submitButton.isEnabled()
                            + " | Disabled attribute: "
                            + disabled
                            + " | Aria-disabled: "
                            + ariaDisabled
            );
        }

        /*
         * Re-locate as clickable immediately before clicking
         * because React may update the form after file upload.
         */
        submitButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        pwdSubmitButton
                )
        );

        try {
            submitButton.click();

            LoggerUtils.info(
                    "PWD Update Submit button clicked "
                            + "using Selenium"
            );

        } catch (
                StaleElementReferenceException exception) {

            LoggerUtils.info(
                    "PWD Update Submit button was refreshed "
                            + "before click. Re-locating."
            );

            submitButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            pwdSubmitButton
                    )
            );

            submitButton.click();

            LoggerUtils.info(
                    "PWD Update Submit button clicked "
                            + "after re-location"
            );

        } catch (Exception clickException) {

            LoggerUtils.info(
                    "Normal PWD Update Submit click failed"
                            + " | Reason: "
                            + clickException.getMessage()
                            + " | Trying JavaScript click"
            );

            submitButton = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            pwdSubmitButton
                    )
            );

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            submitButton
                    );

            LoggerUtils.info(
                    "PWD Update Submit button clicked "
                            + "using JavaScript"
            );
        }
    }

}

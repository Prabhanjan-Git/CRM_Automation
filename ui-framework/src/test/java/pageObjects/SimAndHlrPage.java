package pageObjects;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import base.BasePage;
import base.DriverFactory;
import core.ImsNetworkContext;
import core.ImsNetworkStubContext;
import core.LoggerUtils;
import core.Wait;
import helper.ImsBrowserApiMock;
import helper.ImsNetworkMonitor;
import utils.ScenarioContext;

public class SimAndHlrPage extends BasePage {
    /*
     * ========================================================================
     * Locators
     * ========================================================================
     */
	private final ObjectMapper objectMapper =
	        new ObjectMapper();

    private final By simAndHlrTab = By.xpath(
            "//div[@aria-controls='panel-simAndHlr'" +
            " and (@title='SIM & HLR' or .//span[normalize-space()='SIM & HLR'])]"
    );

    private final By activeSimAndHlrTab = By.xpath(
            "//div[@aria-controls='panel-simAndHlr'" +
            " and @aria-selected='true']"
    );

    private final By simDetailsTab = By.xpath(
            "//button[normalize-space()='SIM Details']"
    );

    private final By activeSimDetailsTab = By.xpath(
            "//button[normalize-space()='SIM Details'" +
            " and (contains(@class,'active') or @aria-selected='true')]"
    );

    private final By puk1FieldContainer = By.xpath(
            "//*[normalize-space()='PUK1']" +
            "/ancestor::div[contains(@class,'fieldItem')][1]"
    );

    private final By puk1ViewButton = By.xpath(
            "//*[normalize-space()='PUK1']" +
            "/ancestor::div[contains(@class,'fieldItem')][1]" +
            "//*[@role='button' and normalize-space()='View']"
    );

    private final By authenticationQuestions = By.xpath(
            "//*[contains(@class,'simex-question-content')]"
    );

    private final By alternateNumberYes = By.xpath(
            "//input[@type='radio' and @name='ALT_NUMBER']" +
            "/ancestor::label[.//span[normalize-space()='Yes']]"
    );

    private final By poaTypeYes = By.xpath(
            "//input[@type='radio' and @name='POA_TYPE']" +
            "/ancestor::label[.//span[normalize-space()='Yes']]"
    );

    private final By poiTypeYes = By.xpath(
            "//input[@type='radio' and @name='POI_TYPE']" +
            "/ancestor::label[.//span[normalize-space()='Yes']]"
    );

    private final By alternateNumberYesRadio = By.xpath(
            "//input[@type='radio' and @name='ALT_NUMBER']" +
            "[ancestor::label[.//span[normalize-space()='Yes']]]"
    );

    private final By poaTypeYesRadio = By.xpath(
            "//input[@type='radio' and @name='POA_TYPE']" +
            "[ancestor::label[.//span[normalize-space()='Yes']]]"
    );

    private final By poiTypeYesRadio = By.xpath(
            "//input[@type='radio' and @name='POI_TYPE']" +
            "[ancestor::label[.//span[normalize-space()='Yes']]]"
    );

    private final By revealedPuk1Value =
            getRevealedPinPukValue("PUK1");

    private final By authenticationModal = By.xpath(
            "//div[contains(@class,'modal-dialog')" +
            " and contains(@class,'guidedJourneySimexVerificationDialogClassName')]" +
            "[.//div[contains(@class,'modal-title')" +
            " and contains(normalize-space(.)," +
            "'Verify Customer To View PIN/PUK Details')]]"
    );

    private final By authenticationQuestionRows = By.xpath(
            "//div[contains(@class,'guidedJourneySimexVerificationDialogClassName')]" +
            "//div[contains(@class,'simex-question-row')]"
    );

    private final By fatherNameYes = By.xpath(
            "//div[contains(@class,'guidedJourneySimexVerificationDialogClassName')]" +
            "//input[@type='radio' and @name='FATHER_NAME']" +
            "/ancestor::label[.//span[normalize-space()='Yes']]"
    );

    private final By fatherNameYesRadio = By.xpath(
            "//div[contains(@class,'guidedJourneySimexVerificationDialogClassName')]" +
            "//input[@type='radio' and @name='FATHER_NAME']" +
            "[ancestor::label[.//span[normalize-space()='Yes']]]"
    );

    private final By customerNameYes = By.xpath(
            "//div[contains(@class,'guidedJourneySimexVerificationDialogClassName')]" +
            "//input[@type='radio' and @name='NAME']" +
            "/ancestor::label[.//span[normalize-space()='Yes']]"
    );

    private final By customerNameYesRadio = By.xpath(
            "//div[contains(@class,'guidedJourneySimexVerificationDialogClassName')]" +
            "//input[@type='radio' and @name='NAME']" +
            "[ancestor::label[.//span[normalize-space()='Yes']]]"
    );

    private By getFieldContainer(String fieldName) {

        return By.xpath(
                "//*[normalize-space()='" + fieldName + "']" +
                "/ancestor::div[contains(@class,'fieldItem')][1]"
        );
    }


    private By getFieldViewButton(
            String fieldName) {

        return By.xpath(
                "//div[contains(@class,'fieldItem')]" +
                "[.//div[contains(@class,'fieldHeader')]" +
                "//span[normalize-space()='" + fieldName + "']]" +
                "//*[@role='button'" +
                " and normalize-space()='View']"
        );
    }
    private By getRevealedFieldValue(
            String fieldName) {

        return By.xpath(
                "//div[contains(@class,'fieldItem')]" +
                "[.//div[contains(@class,'fieldHeader')]" +
                "//span[normalize-space()='" + fieldName + "']]" +
                "/div[contains(@class,'value')]" +
                "[not(.//*[@role='button'" +
                " and normalize-space()='View'])]"
        );
    }

    private final By hlrTab = By.xpath(
            "//button[normalize-space()='HLR']"
    );

    private final By activeHlrTab = By.xpath(
            "//button[normalize-space()='HLR'" +
            " and contains(@class,'active')]"
    );

    private final By irPurgeButton = By.xpath(
            "//button[normalize-space()='IR Purge']"
    );

    private final By irPurgeSubmitButton = By.xpath(
            "//div[contains(@class,'otas-actions')]" +
            "//button[@type='button'" +
            " and contains(@class,'otas-submit-btn')" +
            " and normalize-space()='Submit']"
    );

    private final By irPurgeSuccessMessage = By.xpath(
            "//p[contains(@class,'bodyMsgText')" +
            " and normalize-space()='Order Submitted Successfully']"
    );

    private final By irPurgeConfirmationModal = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[normalize-space()='Order Submitted Successfully']]"
    );

    private final By irPurgeConfirmationOkButton = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[normalize-space()='Order Submitted Successfully']]" +
            "//button[@type='button' and normalize-space()='OK']"
    );

    //--------------------------Add No-option locators-----------------------------------
    private final By dateOfBirthNo = By.xpath(
            "//input[@type='radio' and @name='DOB']" +
            "/ancestor::label[.//span[normalize-space()='No']]"
    );

    private final By alternateNumberNo = By.xpath(
            "//input[@type='radio' and @name='ALT_NUMBER']" +
            "/ancestor::label[.//span[normalize-space()='No']]"
    );

    private final By poaTypeNo = By.xpath(
            "//input[@type='radio' and @name='POA_TYPE']" +
            "/ancestor::label[.//span[normalize-space()='No']]"
    );

    private final By fatherNameNo = By.xpath(
            "//input[@type='radio' and @name='FATHER_NAME']" +
            "/ancestor::label[.//span[normalize-space()='No']]"
    );

    private final By customerNameNo = By.xpath(
            "//input[@type='radio' and @name='NAME']" +
            "/ancestor::label[.//span[normalize-space()='No']]"
    );

    private final By answerNoToAvailableAuthenticationQuestions = By.xpath(
            "//input[@type='radio' and @name='NAME']" +
            "/ancestor::label[.//span[normalize-space()='No']]"
    );

    private final By dateOfBirthNoRadio = By.xpath(
            "//input[@type='radio' and @name='DOB']" +
            "[ancestor::label[.//span[normalize-space()='No']]]"
    );

    private final By alternateNumberNoRadio = By.xpath(
            "//input[@type='radio' and @name='ALT_NUMBER']" +
            "[ancestor::label[.//span[normalize-space()='No']]]"
    );

    private final By poaTypeNoRadio = By.xpath(
            "//input[@type='radio' and @name='POA_TYPE']" +
            "[ancestor::label[.//span[normalize-space()='No']]]"
    );

    private final By fatherNameNoRadio = By.xpath(
            "//input[@type='radio' and @name='FATHER_NAME']" +
            "[ancestor::label[.//span[normalize-space()='No']]]"
    );

    private final By customerNameNoRadio = By.xpath(
            "//input[@type='radio' and @name='NAME']" +
            "[ancestor::label[.//span[normalize-space()='No']]]"
    );

    //-----------------------failure-popup locators----------------------------
    private final By simAuthenticationFailurePopup = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[contains(@class,'bodyMsgText')" +
            " and contains(normalize-space(.)," +
            "'Customer authentication unsuccessful')]]"
    );

    private final By simAuthenticationFailureMessage = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "//p[contains(@class,'bodyMsgText')" +
            " and contains(normalize-space(.)," +
            "'Customer authentication unsuccessful')]"
    );

    private final By simAuthenticationFailureOkButton = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[contains(normalize-space(.)," +
            "'Customer authentication unsuccessful')]]" +
            "//button[@type='button' and normalize-space()='OK']"
    );

    //---------------------reusable revealed-value locator-----------------
    private By getRevealedPinPukValue(
            String fieldName) {
        return By.xpath(
                "//*[normalize-space()='" + fieldName + "']" +
                "/ancestor::div[contains(@class,'fieldItem')][1]" +
                "/div[contains(@class,'value')]" +
                "[not(.//*[@role='button'" +
                " and normalize-space()='View'])]"
        );
    }

    private final By handsetSimLostPinPukErrorMessage = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "//p[contains(@class,'bodyMsgText')" +
            " and normalize-space()=" +
            "'PIN/PUK details cannot be viewed because an handset or SIM lost order exists for the customer.']"
    );

    private final By handsetSimLostPinPukErrorPopup = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[contains(@class,'bodyMsgText')" +
            " and normalize-space()=" +
            "'PIN/PUK details cannot be viewed because an handset or SIM lost order exists for the customer.']]"
    );

    private final By handsetSimLostPinPukErrorOkButton = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[normalize-space()=" +
            "'PIN/PUK details cannot be viewed because an handset or SIM lost order exists for the customer.']]" +
            "//button[@type='button' and normalize-space()='OK']"
    );
    private final By imsServerErrorPopup = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[contains(@class,'bodyMsgText')" +
            " and normalize-space()=" +
            "'No response received from IMS for PIN/PUK details']]"
    );
    private final By imsServerErrorMessage = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "//p[contains(@class,'bodyMsgText')" +
            " and normalize-space()=" +
            "'No response received from IMS for PIN/PUK details']"
    );
    private final By imsServerErrorOkButton = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[normalize-space()=" +
            "'No response received from IMS for PIN/PUK details']]" +
            "//button[@type='button'" +
            " and normalize-space()='OK']"
    );

    private final By irPurgeSuccessPopup = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[contains(@class,'bodyMsgText')" +
            " and normalize-space()='Order Submitted Successfully']]"
    );
    private final By irPurgeOrderNumber = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[normalize-space()='Order Submitted Successfully']]" +
            "//*[contains(@class,'infoLine')" +
            " and starts-with(normalize-space(.),'Order Number:')]"
    );
    private final By irPurgeSuccessOkButton = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[normalize-space()='Order Submitted Successfully']]" +
            "//button[@type='button' and normalize-space()='OK']"
    );


    /*
     * ========================================================================
     * Navigation
     * ========================================================================
     */

    public void openSimAndHlrTab() {

        LoggerUtils.info("Opening SIM & HLR tab");

        WebElement tab = Wait.waitForClickability(simAndHlrTab);

        scrollToElement(tab);
        safeClick(tab);

        Wait.waitForVisibility(activeSimAndHlrTab);

        LoggerUtils.info("SIM & HLR tab opened successfully");
    }

    public void openSimDetails() {

        LoggerUtils.info("Opening SIM Details");

        WebElement simDetails =
                Wait.waitForClickability(simDetailsTab);

        scrollToElement(simDetails);
        safeClick(simDetails);

        waitForPuk1Field();

        LoggerUtils.info("SIM Details opened successfully");
    }

    private void waitForPuk1Field() {

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(30)
        );

        wait.ignoring(StaleElementReferenceException.class)
                .until(
                        ExpectedConditions.visibilityOfElementLocated(
                                puk1FieldContainer
                        )
                );
    }

    /*
     * ========================================================================
     * PUK View
     * ========================================================================
     */

    public boolean isPuk1ViewOptionDisplayed() {

        try {
            LoggerUtils.info(
                    "Validating PUK1 View option is displayed"
            );

            WebElement viewButton =
                    Wait.waitForVisibility(puk1ViewButton);

            scrollToElement(viewButton);

            boolean displayed = viewButton.isDisplayed();

            LoggerUtils.info(
                    "PUK1 View option displayed status: " + displayed
            );

            return displayed;

        } catch (Exception e) {

            LoggerUtils.error(
                    "PUK1 View option is not displayed: "
                            + e.getMessage()
            );

            return false;
        }
    }

    public void openPuk1Authentication() {
        LoggerUtils.info(
                "Selecting View option for PUK1"
        );

        WebElement viewButton =
                Wait.waitForClickability(puk1ViewButton);

        scrollToElement(viewButton);
        safeClick(viewButton);

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        wait.until(driver -> {
            boolean modalDisplayed = driver
                    .findElements(authenticationModal)
                    .stream()
                    .anyMatch(element -> {
                        try {
                            return element.isDisplayed();
                        } catch (Exception e) {
                            return false;
                        }
                    });

            int questionCount = driver
                    .findElements(authenticationQuestionRows)
                    .size();

            LoggerUtils.info(
                    "PUK authentication state"
                            + " | Modal displayed: "
                            + modalDisplayed
                            + " | Question count: "
                            + questionCount
            );

            return modalDisplayed
                    && questionCount > 0;
        });

        LoggerUtils.info(
                "PUK1 authentication questions are displayed"
        );
    }


    /*
     * ========================================================================
     * Authentication
     * ========================================================================
     */

    public void answerYesToAllAuthenticationQuestions() {

        LoggerUtils.info(
                "Answering Yes to available "
                        + "SIM authentication questions"
        );

        answerQuestionIfAuthenticationModalOpen(
                alternateNumberYes,
                alternateNumberYesRadio,
                "Alternate Number",
                "Yes"
        );

        answerQuestionIfAuthenticationModalOpen(
                poaTypeYes,
                poaTypeYesRadio,
                "POA Type",
                "Yes"
        );

        answerQuestionIfAuthenticationModalOpen(
                poiTypeYes,
                poiTypeYesRadio,
                "POI Type",
                "Yes"
        );

        answerQuestionIfAuthenticationModalOpen(
                fatherNameYes,
                fatherNameYesRadio,
                "Father/Spouse Name",
                "Yes"
        );

        answerQuestionIfAuthenticationModalOpen(
                customerNameYes,
                customerNameYesRadio,
                "Customer Name",
                "Yes"
        );

        waitForAuthenticationCompletion();

        LoggerUtils.info(
                "SIM authentication question handling completed"
        );
    }

    private void answerQuestionIfAuthenticationModalOpen(
            By answerLabelLocator,
            By answerRadioLocator,
            String questionName,
            String answerValue) {

        if (!isAuthenticationModalDisplayed()) {

            LoggerUtils.info(
                    "Authentication modal is closed. "
                            + "Skipping remaining question: "
                            + questionName
            );

            return;
        }

        List<WebElement> answerOptions =
                DriverFactory.getDriver()
                        .findElements(
                                answerLabelLocator
                        );

        if (answerOptions.isEmpty()) {

            LoggerUtils.info(
                    "Authentication question is not available. "
                            + "Skipping: "
                            + questionName
            );

            return;
        }

        boolean visibleOptionAvailable =
                answerOptions.stream()
                        .anyMatch(element -> {
                            try {
                                return element.isDisplayed();

                            } catch (Exception e) {
                                return false;
                            }
                        });

        if (!visibleOptionAvailable) {

            LoggerUtils.info(
                    "Authentication question is not visible. "
                            + "Skipping: "
                            + questionName
            );

            return;
        }

        LoggerUtils.info(
                "Selecting "
                        + answerValue
                        + " for authentication question: "
                        + questionName
        );

        /*
         * Re-locate before clicking because the modal
         * can re-render after every answer.
         */
        WebElement answerLabel =
                DriverFactory.getDriver()
                        .findElements(
                                answerLabelLocator
                        )
                        .stream()
                        .filter(element -> {
                            try {
                                return element.isDisplayed()
                                        && element.isEnabled();

                            } catch (Exception e) {
                                return false;
                            }
                        })
                        .findFirst()
                        .orElse(null);

        if (answerLabel == null) {

            LoggerUtils.info(
                    "No clickable "
                            + answerValue
                            + " option is available for: "
                            + questionName
            );

            return;
        }

        scrollToElement(answerLabel);
        safeClick(answerLabel);

        waitForQuestionSelectionOrModalClosure(
                answerRadioLocator,
                questionName,
                answerValue
        );
    }

    private boolean isAuthenticationModalDisplayed() {
        try {
            return DriverFactory.getDriver()
                    .findElements(authenticationModal)
                    .stream()
                    .anyMatch(element -> {
                        try {
                            return element.isDisplayed();
                        } catch (StaleElementReferenceException e) {
                            return false;
                        }
                    });
        } catch (Exception e) {
            return false;
        }
    }

    private void waitForQuestionSelectionOrModalClosure(
            By answerRadioLocator,
            String questionName,
            String answerValue) {

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(10)
        );

        wait.ignoring(
                StaleElementReferenceException.class
        ).until(driver -> {

            if (!isAuthenticationModalDisplayed()) {

                LoggerUtils.info(
                        "Authentication modal closed after selecting "
                                + answerValue
                                + " for: "
                                + questionName
                );

                return true;
            }

            List<WebElement> radioButtons =
                    driver.findElements(
                            answerRadioLocator
                    );

            if (radioButtons.isEmpty()) {
                return null;
            }

            for (WebElement radioButton : radioButtons) {

                try {
                    if (radioButton.isSelected()) {

                        LoggerUtils.info(
                                answerValue
                                        + " selected successfully for: "
                                        + questionName
                        );

                        return true;
                    }

                } catch (StaleElementReferenceException e) {
                    return null;
                }
            }

            return null;
        });
    }

    private void waitForAuthenticationCompletion() {
        LoggerUtils.info(
                "Waiting for SIM authentication to complete"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        wait.ignoring(
                StaleElementReferenceException.class
        ).until(driver -> {
            boolean modalClosed =
                    driver.findElements(authenticationModal)
                            .stream()
                            .noneMatch(element -> {
                                try {
                                    return element.isDisplayed();
                                } catch (Exception e) {
                                    return false;
                                }
                            });

            return modalClosed ? true : null;
        });

        LoggerUtils.info(
                "SIM authentication modal closed successfully"
        );

        /*
         * Authentication is complete only when PUK1 has
         * replaced the View link with a numeric value.
         */
        wait.until(driver -> {
            List<WebElement> values =
                    driver.findElements(
                            getRevealedFieldValue("PUK1")
                    );

            for (WebElement valueElement : values) {
                try {
                    if (!valueElement.isDisplayed()) {
                        continue;
                    }

                    String value =
                            valueElement.getText().trim();

                    if (value.matches("\\d+")) {
                        LoggerUtils.info(
                                "PUK1 numeric value rendered "
                                        + "after authentication"
                        );
                        return true;
                    }
                } catch (StaleElementReferenceException e) {
                    return null;
                }
            }

            return null;
        });
    }



    private void selectYesAnswer(
            By yesLabelLocator,
            By yesRadioLocator,
            String questionName) {

        LoggerUtils.info(
                "Selecting Yes for authentication question: "
                        + questionName
        );

        WebElement yesLabel =
                Wait.waitForClickability(yesLabelLocator);

        scrollToElement(yesLabel);
        safeClick(yesLabel);

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(10)
        );

        wait.until(driver -> {

            WebElement radio =
                    driver.findElement(yesRadioLocator);

            return radio.isSelected();
        });

        LoggerUtils.info(
                "Yes selected successfully for: "
                        + questionName
        );
    }

    /*
     * ========================================================================
     * PUK Validation
     * ========================================================================
     */


    public boolean isPuk1NumberDisplayed() {

        try {
            LoggerUtils.info(
                    "Waiting for numeric PUK1 value after authentication"
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(30)
            );

            Boolean pukDisplayed = wait
                    .ignoring(StaleElementReferenceException.class)
                    .until(driver -> {

                        List<WebElement> values =
                                driver.findElements(revealedPuk1Value);

                        if (values.isEmpty()) {
                            return null;
                        }

                        WebElement valueElement = values.get(0);

                        if (!valueElement.isDisplayed()) {
                            return null;
                        }

                        String pukValue =
                                valueElement.getText().trim();

                        if (pukValue.isBlank()
                                || pukValue.equals("-")
                                || pukValue.equalsIgnoreCase("View")
                                || pukValue.equalsIgnoreCase("Loading")
                                || pukValue.equalsIgnoreCase("Loading...")) {

                            return null;
                        }

                        /*
                         * Do not print the actual PUK value in logs.
                         */
                        return pukValue.matches("\\d+")
                                ? true
                                : null;
                    });

            LoggerUtils.info(
                    "Numeric PUK1 value is displayed after successful authentication"
            );

            return Boolean.TRUE.equals(pukDisplayed);

        } catch (Exception e) {

            LoggerUtils.error(
                    "Numeric PUK1 value was not displayed: "
                            + e.getMessage()
            );

            return false;
        }
    }

    /*
     * ========================================================================
     * Generic helpers
     * ========================================================================
     */

    private void scrollToElement(WebElement element) {

        ((JavascriptExecutor) DriverFactory.getDriver())
                .executeScript(
                        "arguments[0].scrollIntoView(" +
                        "{block:'center', inline:'nearest'});",
                        element
                );
    }

    private void safeClick(WebElement element) {

        try {
            element.click();

        } catch (Exception e) {

            ((JavascriptExecutor) DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            element
                    );
        }
    }

    private boolean isNumericPinPukValueDisplayed(
            String fieldName) {

        try {
            LoggerUtils.info(
                    "Validating numeric value is displayed for: "
                            + fieldName
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(30)
            );

            Boolean displayed = wait
                    .ignoring(StaleElementReferenceException.class)
                    .until(driver -> {

                        List<WebElement> values =
                                driver.findElements(
                                        getRevealedFieldValue(
                                                fieldName
                                        )
                                );

                        if (values.isEmpty()) {
                            return null;
                        }

                        WebElement valueElement =
                                values.stream()
                                        .filter(element -> {
                                            try {
                                                return element.isDisplayed();
                                            } catch (Exception e) {
                                                return false;
                                            }
                                        })
                                        .findFirst()
                                        .orElse(null);

                        if (valueElement == null) {
                            return null;
                        }

                        String displayedValue =
                                valueElement.getText().trim();

                        if (displayedValue.isBlank()
                                || displayedValue.equals("-")
                                || displayedValue.equalsIgnoreCase(
                                        "View"
                                )
                                || displayedValue.equalsIgnoreCase(
                                        "Loading"
                                )
                                || displayedValue.equalsIgnoreCase(
                                        "Loading..."
                                )) {

                            return null;
                        }

                        /*
                         * Validate only the format.
                         * Never log the actual PIN or PUK value.
                         */
                        return displayedValue.matches("\\d+")
                                ? true
                                : null;
                    });

            LoggerUtils.info(
                    "Numeric value displayed successfully for: "
                            + fieldName
            );

            return Boolean.TRUE.equals(displayed);

        } catch (Exception e) {

            LoggerUtils.error(
                    "Numeric value was not displayed for "
                            + fieldName
                            + ": "
                            + e.getMessage()
            );

            return false;
        }
    }

    private void revealPinPukField(String fieldName) {

        LoggerUtils.info(
                "Revealing value for: " + fieldName
        );

        /*
         * If the value is already visible, no click is needed.
         */
        if (isPinPukValueAlreadyRevealed(fieldName)) {

            LoggerUtils.info(
                    fieldName
                            + " is already revealed. "
                            + "Skipping View click."
            );

            return;
        }

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement viewButton = wait
                .ignoring(StaleElementReferenceException.class)
                .until(
                        ExpectedConditions.elementToBeClickable(
                                getFieldViewButton(fieldName)
                        )
                );

        scrollToElement(viewButton);
        safeClick(viewButton);

        LoggerUtils.info(
                "View selected for: " + fieldName
        );

        /*
         * Some View actions may open authentication again.
         * Answer questions only when the modal appears.
         */
        if (waitBrieflyForAuthenticationModal()) {

            LoggerUtils.info(
                    "Authentication modal displayed for: "
                            + fieldName
            );

            answerYesToAllAuthenticationQuestions();
        }

        /*
         * Wait until the numeric value replaces the View link.
         */
        wait.until(driver -> {

            return isPinPukValueAlreadyRevealed(fieldName)
                    ? true
                    : null;
        });

        LoggerUtils.info(
                fieldName + " revealed successfully"
        );
    }

    private boolean isPinPukValueAlreadyRevealed(
            String fieldName) {

        try {
            List<WebElement> values =
                    DriverFactory.getDriver()
                            .findElements(
                                    getRevealedFieldValue(
                                            fieldName
                                    )
                            );

            for (WebElement valueElement : values) {
                try {
                    if (!valueElement.isDisplayed()) {
                        continue;
                    }

                    String displayedValue =
                            valueElement.getText().trim();

                    if (displayedValue.matches("\\d+")) {
                        return true;
                    }
                } catch (StaleElementReferenceException e) {
                    return false;
                }
            }

            return false;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean waitBrieflyForAuthenticationModal() {
        try {
            WebDriverWait shortWait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(3)
            );

            return Boolean.TRUE.equals(
                    shortWait.until(driver -> {
                        boolean displayed = driver
                                .findElements(authenticationModal)
                                .stream()
                                .anyMatch(element -> {
                                    try {
                                        return element.isDisplayed();
                                    } catch (Exception e) {
                                        return false;
                                    }
                                });

                        return displayed ? true : null;
                    })
            );
        } catch (Exception e) {
            /*
             * No modal appeared.
             * This is an acceptable condition.
             */
            return false;
        }
    }
    public boolean areAllPinPukNumbersDisplayed() {
        LoggerUtils.info(
                "Revealing and validating all PIN and PUK values"
        );

        boolean allValuesDisplayed = true;

        /*
         * PUK1 View was already selected and authentication
         * was completed in the preceding scenario steps.
         * Wait directly for the numeric PUK1 value.
         */
        boolean puk1Displayed =
                isNumericPinPukValueDisplayed("PUK1");

        LoggerUtils.info(
                "PIN/PUK field validation"
                        + " | Field: PUK1"
                        + " | Numeric value displayed: "
                        + puk1Displayed
        );

        if (!puk1Displayed) {
            allValuesDisplayed = false;
        }

        /*
         * PUK2, PIN1 and PIN2 still require their
         * individual View actions.
         */
        String[] remainingFields = {
                "PUK2",
                "PIN1",
                "PIN2"
        };

        for (String fieldName : remainingFields) {
            try {
                if (!isPinPukValueAlreadyRevealed(fieldName)) {
                    revealPinPukField(fieldName);
                }

                boolean currentFieldDisplayed =
                        isNumericPinPukValueDisplayed(
                                fieldName
                        );

                LoggerUtils.info(
                        "PIN/PUK field validation"
                                + " | Field: "
                                + fieldName
                                + " | Numeric value displayed: "
                                + currentFieldDisplayed
                );

                if (!currentFieldDisplayed) {
                    allValuesDisplayed = false;
                }
            } catch (Exception e) {
                allValuesDisplayed = false;

                LoggerUtils.error(
                        "Unable to reveal or validate "
                                + fieldName
                                + ": "
                                + e.getMessage()
                );
            }
        }

        LoggerUtils.info(
                "All PIN and PUK value validation result: "
                        + allValuesDisplayed
        );

        return allValuesDisplayed;
    }

    public void openHlrTab() {

        LoggerUtils.info("Opening HLR tab");

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        /*
         * HLR may already be selected by default.
         */
        boolean alreadyActive =
                DriverFactory.getDriver()
                        .findElements(activeHlrTab)
                        .stream()
                        .anyMatch(element -> {
                            try {
                                return element.isDisplayed();
                            } catch (Exception e) {
                                return false;
                            }
                        });

        if (!alreadyActive) {

            WebElement hlrTabElement = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            hlrTab
                    )
            );

            scrollToElement(hlrTabElement);
            safeClick(hlrTabElement);
        }

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        activeHlrTab
                )
        );

        LoggerUtils.info(
                "HLR tab opened successfully"
        );
    }

    public boolean isIrPurgeButtonVisibleAndEnabled() {

        try {
            LoggerUtils.info(
                    "Validating IR Purge button is visible and enabled"
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(20)
            );

            /*
             * First locate the button, even if it is currently
             * outside the visible browser viewport.
             */
            WebElement purgeButton = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            irPurgeButton
                    )
            );

            /*
             * Scroll IR Purge button into the center of the viewport.
             */
            scrollToElement(purgeButton);

            /*
             * Re-locate after scrolling because the page may re-render.
             */
            purgeButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            irPurgeButton
                    )
            );

            String disabledAttribute =
                    purgeButton.getAttribute("disabled");

            String ariaDisabled =
                    purgeButton.getAttribute("aria-disabled");

            boolean available =
                    purgeButton.isDisplayed()
                            && purgeButton.isEnabled()
                            && disabledAttribute == null
                            && !"true".equalsIgnoreCase(
                                    ariaDisabled
                            );

            LoggerUtils.info(
                    "IR Purge button state"
                            + " | Displayed: "
                            + purgeButton.isDisplayed()
                            + " | Enabled: "
                            + purgeButton.isEnabled()
                            + " | Disabled attribute: "
                            + disabledAttribute
                            + " | Aria-disabled: "
                            + ariaDisabled
                            + " | Available: "
                            + available
            );

            return available;

        } catch (Exception e) {

            LoggerUtils.error(
                    "IR Purge button availability validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    public void selectIrPurge() {

        LoggerUtils.info(
                "Selecting IR Purge"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement purgeButton = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        irPurgeButton
                )
        );

        scrollToElement(purgeButton);

        purgeButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        irPurgeButton
                )
        );

        safeClick(purgeButton);

        LoggerUtils.info(
                "IR Purge button clicked"
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        irPurgeSubmitButton
                )
        );

        LoggerUtils.info(
                "IR Purge order window displayed successfully"
        );
    }
    public void submitIrPurgeOrder() {
        LoggerUtils.info(
                "Submitting IR Purge order"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement submitButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        irPurgeSubmitButton
                )
        );

        String disabledAttribute =
                submitButton.getAttribute("disabled");

        String ariaDisabled =
                submitButton.getAttribute("aria-disabled");

        if (!submitButton.isEnabled()
                || disabledAttribute != null
                || "true".equalsIgnoreCase(ariaDisabled)) {
            throw new IllegalStateException(
                    "IR Purge Submit button is disabled"
            );
        }

        scrollToElement(submitButton);
        safeClick(submitButton);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        irPurgeConfirmationModal
                )
        );

        LoggerUtils.info(
                "IR Purge order submitted"
        );
    }
    public boolean isIrPurgeSuccessMessageDisplayed() {
        try {
            LoggerUtils.info(
                    "Validating IR Purge success message"
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(30)
            );

            WebElement successMessage = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            irPurgeSuccessMessage
                    )
            );

            String actualMessage = successMessage
                    .getText()
                    .trim()
                    .replaceAll("\\s+", " ");

            boolean displayed =
                    successMessage.isDisplayed()
                            && actualMessage.equalsIgnoreCase(
                                    "Order Submitted Successfully"
                            );

            LoggerUtils.info(
                    "IR Purge success message displayed status: "
                            + displayed
            );

            return displayed;
        } catch (Exception e) {
            LoggerUtils.error(
                    "IR Purge success message was not displayed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    public void closeIrPurgeConfirmationPopup() {
        LoggerUtils.info(
                "Closing IR Purge confirmation popup"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement okButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        irPurgeConfirmationOkButton
                )
        );

        scrollToElement(okButton);
        safeClick(okButton);

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        irPurgeConfirmationModal
                )
        );

        LoggerUtils.info(
                "IR Purge confirmation popup closed successfully"
        );
    }

    //------------------------------------Add the method to answer No------------------------------
    public void answerNoToAvailableAuthenticationQuestions() {

        LoggerUtils.info(
                "Answering No to available "
                        + "SIM authentication questions"
        );

        answerQuestionIfAuthenticationModalOpen(
                dateOfBirthNo,
                dateOfBirthNoRadio,
                "Date of Birth",
                "No"
        );

        answerQuestionIfAuthenticationModalOpen(
                alternateNumberNo,
                alternateNumberNoRadio,
                "Alternate Number",
                "No"
        );

        answerQuestionIfAuthenticationModalOpen(
                poaTypeNo,
                poaTypeNoRadio,
                "POA Type",
                "No"
        );

        answerQuestionIfAuthenticationModalOpen(
                fatherNameNo,
                fatherNameNoRadio,
                "Father/Spouse Name",
                "No"
        );

        answerQuestionIfAuthenticationModalOpen(
                customerNameNo,
                customerNameNoRadio,
                "Customer Name",
                "No"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        simAuthenticationFailurePopup
                )
        );

        LoggerUtils.info(
                "SIM authentication failed as expected"
        );
    }
    //-----------------------------Validate the failure message------------------------------
    public boolean isSimAuthenticationFailureDisplayed() {

        try {
            LoggerUtils.info(
                    "Validating SIM authentication failure message"
            );

            WebElement messageElement =
                    Wait.waitForVisibility(
                            simAuthenticationFailureMessage
                    );

            String actualMessage =
                    messageElement.getText()
                            .trim()
                            .replaceAll("\\s+", " ");

            boolean authenticationFailed =
                    actualMessage
                            .toLowerCase()
                            .contains(
                                    "customer authentication unsuccessful"
                            );

            boolean enquirySrMeaningPresent =
                    actualMessage
                            .toLowerCase()
                            .contains(
                                    "enquiry sr has been raised"
                            );

            LoggerUtils.info(
                    "SIM authentication failure validation"
                            + " | Authentication failure displayed: "
                            + authenticationFailed
                            + " | Enquiry SR message displayed: "
                            + enquirySrMeaningPresent
            );

            return messageElement.isDisplayed()
                    && authenticationFailed
                    && enquirySrMeaningPresent;

        } catch (Exception e) {

            LoggerUtils.error(
                    "SIM authentication failure message "
                            + "validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    //-----------------------------Close the failure popup--------------------------
    public void closeSimAuthenticationFailurePopup() {

        LoggerUtils.info(
                "Closing SIM authentication failure popup"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        WebElement okButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        simAuthenticationFailureOkButton
                )
        );

        try {
            okButton.click();

        } catch (Exception normalClickError) {

            LoggerUtils.info(
                    "Normal OK click failed. "
                            + "Trying JavaScript click."
            );

            okButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            simAuthenticationFailureOkButton
                    )
            );

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            okButton
                    );
        }

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        simAuthenticationFailurePopup
                )
        );

        LoggerUtils.info(
                "SIM authentication failure popup closed"
        );
    }
    public boolean arePinAndPukValuesNotDisplayed() {
        LoggerUtils.info(
                "Validating PIN and PUK numeric values "
                        + "are not displayed after failed authentication"
        );

        String[] fieldNames = {
                "PUK1",
                "PUK2",
                "PIN1",
                "PIN2"
        };

        WebDriverWait observationWait =
                new WebDriverWait(
                        DriverFactory.getDriver(),
                        Duration.ofSeconds(5)
                );

        try {
            /*
             * Keep observing briefly. If any numeric value appears,
             * return the field name immediately and fail validation.
             *
             * If no value appears during the entire observation window,
             * WebDriverWait times out, which is the expected result.
             */
            String unexpectedlyRevealedField =
                    observationWait
                            .ignoring(
                                    StaleElementReferenceException.class
                            )
                            .until(driver -> {
                                for (String fieldName : fieldNames) {
                                    List<WebElement> values =
                                            driver.findElements(
                                                    getRevealedPinPukValue(
                                                            fieldName
                                                    )
                                            );

                                    for (WebElement valueElement : values) {
                                        try {
                                            if (!valueElement.isDisplayed()) {
                                                continue;
                                            }

                                            String displayedValue =
                                                    valueElement
                                                            .getText()
                                                            .trim();

                                            if (displayedValue.matches("\\d+")) {
                                                return fieldName;
                                            }
                                        } catch (
                                                StaleElementReferenceException e) {
                                            return null;
                                        }
                                    }
                                }

                                /*
                                 * Continue observing until timeout.
                                 */
                                return null;
                            });

            LoggerUtils.error(
                    "Unexpected numeric PIN/PUK value was displayed"
                            + " | Field: "
                            + unexpectedlyRevealedField
            );

            return false;

        } catch (TimeoutException expectedTimeout) {
            LoggerUtils.info(
                    "PIN/PUK negative validation passed"
                            + " | PUK1 displayed: false"
                            + " | PUK2 displayed: false"
                            + " | PIN1 displayed: false"
                            + " | PIN2 displayed: false"
            );

            return true;

        } catch (Exception e) {
            LoggerUtils.error(
                    "PIN/PUK negative validation failed"
                            + " | Exception: "
                            + e.getClass().getSimpleName()
                            + " | Reason: "
                            + e.getMessage()
            );

            return false;
        }
    }
    //-----------------------Start monitoring---------------------------------
    public void startImsNetworkMonitoring() {

        ImsNetworkMonitor.startMonitoring();
    }
    //------------------------Validate request and HTTP response----------------------
    public boolean validateImsDetailsApiInvocation(
            String expectedMsisdn) {

        try {
            LoggerUtils.info(
                    "Validating IMS details API invocation"
            );

            boolean networkCallCaptured =
                    ImsNetworkMonitor
                            .captureImsRequestAndResponse();

            if (!networkCallCaptured) {

                LoggerUtils.error(
                        "IMS fetchImsDetails call was not captured"
                );

                return false;
            }

            String requestMethod =
                    ImsNetworkContext
                            .getRequestMethod();

            Integer responseStatus =
                    ImsNetworkContext
                            .getResponseStatus();

            String requestBody =
                    ImsNetworkContext
                            .getRequestBody();

            if (requestBody == null
                    || requestBody.isBlank()) {

                LoggerUtils.error(
                        "IMS request body is unavailable"
                );

                return false;
            }

            JsonNode requestJson =
                    objectMapper.readTree(
                            requestBody
                    );

            String resourceType =
                    requestJson.path("resourceType")
                            .asText();

            String requestMsisdn =
                    getResourceCharacteristicValue(
                            requestJson,
                            "MSISDN"
                    );

            String simValue =
                    getResourceCharacteristicValue(
                            requestJson,
                            "SIM"
                    );

            boolean methodMatches =
                    "POST".equalsIgnoreCase(
                            requestMethod
                    );

            boolean statusMatches =
                    responseStatus != null
                            && responseStatus == 200;

            boolean resourceTypeMatches =
                    "SIM".equalsIgnoreCase(
                            resourceType
                    );

            boolean msisdnMatches =
                    expectedMsisdn.equals(
                            requestMsisdn
                    );

            boolean simAvailable =
                    simValue != null
                            && !simValue.isBlank();

            LoggerUtils.info(
                    "IMS request validation"
                            + " | POST method: "
                            + methodMatches
                            + " | HTTP 200: "
                            + statusMatches
                            + " | Resource type SIM: "
                            + resourceTypeMatches
                            + " | MSISDN matched: "
                            + msisdnMatches
                            + " | SIM resource available: "
                            + simAvailable
            );

            /*
             * Do not log the complete SIM identifier.
             */
            return methodMatches
                    && statusMatches
                    && resourceTypeMatches
                    && msisdnMatches
                    && simAvailable;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "IMS details API invocation validation failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    //------------Helper:---------------
    private String getResourceCharacteristicValue(
            JsonNode requestJson,
            String expectedName) {

        JsonNode characteristics =
                requestJson.path(
                        "resourceCharacteristics"
                );

        if (!characteristics.isArray()) {
            return null;
        }

        for (JsonNode characteristic
                : characteristics) {

            String name =
                    characteristic.path("name")
                            .asText();

            if (expectedName.equalsIgnoreCase(name)) {

                return characteristic.path("value")
                        .asText();
            }
        }

        return null;
    }
    //-----------------------------------Validate the response safely-------------------------
    public boolean validateImsDetailsPinPukResponse() {

        try {
            LoggerUtils.info(
                    "Validating IMS details API response"
            );

            String responseBody =
                    ImsNetworkContext
                            .getResponseBody();

            if (responseBody == null
                    || responseBody.isBlank()) {

                LoggerUtils.error(
                        "IMS response body is unavailable"
                );

                return false;
            }

            JsonNode responseJson =
                    objectMapper.readTree(
                            responseBody
                    );

            String status =
                    responseJson.path("status")
                            .asText();

            String statusCode =
                    responseJson.path("statusCode")
                            .asText();

            String statusDescription =
                    responseJson.path("statusDesc")
                            .asText();

            String correlationId =
                    responseJson.path("correlationId")
                            .asText();

            JsonNode data =
                    responseJson.path("data");

            String pin1 =
                    data.path("pin1").asText();

            String pin2 =
                    data.path("pin2").asText();

            String puk1 =
                    data.path("puk1").asText();

            String puk2 =
                    data.path("puk2").asText();

            boolean statusSuccessful =
                    "SUCCESS".equalsIgnoreCase(
                            status
                    );

            boolean statusCodeMatches =
                    "PIN_PUK_200".equalsIgnoreCase(
                            statusCode
                    );

            boolean descriptionMatches =
                    statusDescription
                            .toLowerCase()
                            .contains(
                                    "pin/puk details fetched successfully"
                            );

            boolean correlationIdAvailable =
                    correlationId != null
                            && !correlationId.isBlank();

            boolean pin1Valid =
                    isNumericValue(pin1);

            boolean pin2Valid =
                    isNumericValue(pin2);

            boolean puk1Valid =
                    isNumericValue(puk1);

            boolean puk2Valid =
                    isNumericValue(puk2);

            LoggerUtils.info(
                    "IMS PIN/PUK response validation"
                            + " | Business status SUCCESS: "
                            + statusSuccessful
                            + " | Status code PIN_PUK_200: "
                            + statusCodeMatches
                            + " | Description matched: "
                            + descriptionMatches
                            + " | Correlation ID available: "
                            + correlationIdAvailable
                            + " | PIN1 available: "
                            + pin1Valid
                            + " | PIN2 available: "
                            + pin2Valid
                            + " | PUK1 available: "
                            + puk1Valid
                            + " | PUK2 available: "
                            + puk2Valid
            );

            /*
             * Never log actual PIN or PUK values.
             */
            return statusSuccessful
                    && statusCodeMatches
                    && descriptionMatches
                    && correlationIdAvailable
                    && pin1Valid
                    && pin2Valid
                    && puk1Valid
                    && puk2Valid;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "IMS PIN/PUK response validation failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    //------------Helper:-------------
    private boolean isNumericValue(
            String value) {

        return value != null
                && !value.isBlank()
                && value.matches("\\d+");
    }
    //------------------------Add the configuration method to your Page Object--------------
    public void configureImsInvalidDetailsResponse() {

        LoggerUtils.info(
                "Configuring IMS invalid-detail response"
        );

        ImsBrowserApiMock.configure404Response();
    }
    public boolean validateInvalidImsRequest(
            String expectedMsisdn) {

        try {
            LoggerUtils.info(
                    "Validating intercepted IMS request"
            );

            if (!ImsNetworkStubContext
                    .wasRequestIntercepted()) {

                LoggerUtils.error(
                        "IMS fetchImsDetails request was not intercepted"
                );

                return false;
            }

            String requestBody =
                    ImsNetworkStubContext
                            .getRequestBody();

            /*
             * If the interceptor could not expose the body,
             * fall back to the body already captured by the
             * performance-log monitor.
             */
            if (requestBody == null
                    || requestBody.isBlank()) {

                requestBody =
                        ImsNetworkContext
                                .getRequestBody();
            }

            if (requestBody == null
                    || requestBody.isBlank()) {

                LoggerUtils.error(
                        "IMS request body is unavailable"
                );

                return false;
            }

            JsonNode requestJson =
                    objectMapper.readTree(
                            requestBody
                    );

            String resourceType =
                    requestJson.path("resourceType")
                            .asText();

            String actualMsisdn =
                    getResourceCharacteristicValue(
                            requestJson,
                            "MSISDN"
                    );

            String simIdentifier =
                    getResourceCharacteristicValue(
                            requestJson,
                            "SIM"
                    );

            boolean typeMatches =
                    "SIM".equalsIgnoreCase(
                            resourceType
                    );

            boolean msisdnMatches =
                    expectedMsisdn.equals(
                            actualMsisdn
                    );

            boolean simAvailable =
                    simIdentifier != null
                            && !simIdentifier.isBlank();

            LoggerUtils.info(
                    "IMS invalid-detail request validation"
                            + " | Request intercepted: true"
                            + " | Resource type SIM: "
                            + typeMatches
                            + " | MSISDN matched: "
                            + msisdnMatches
                            + " | SIM identifier available: "
                            + simAvailable
            );

            return typeMatches
                    && msisdnMatches
                    && simAvailable;

        } catch (Exception exception) {
            LoggerUtils.error(
                    "IMS invalid-detail request validation failed: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    public boolean isImsDetails404Received() {
        try {
            Integer responseStatus =
                    ImsNetworkContext
                            .getResponseStatus();

            boolean statusMatches =
                    responseStatus != null
                            && responseStatus == 404;

            LoggerUtils.info(
                    "IMS invalid-detail HTTP validation"
                            + " | Expected: 404"
                            + " | Actual: "
                            + responseStatus
                            + " | Matches: "
                            + statusMatches
            );

            return statusMatches;

        } catch (Exception exception) {
            LoggerUtils.error(
                    "IMS HTTP 404 validation failed: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    private final By imsInvalidDetailsError = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[contains(@class,'bodyMsgText')" +
            " and normalize-space()='Invalid IMS resource details']]" +
            "//p[contains(@class,'bodyMsgText')" +
            " and normalize-space()='Invalid IMS resource details']"
    );
    public boolean isImsInvalidDetailErrorDisplayed() {

        try {
            LoggerUtils.info(
                    "Validating IMS invalid-detail error message"
            );

            WebElement errorElement =
                    Wait.waitForVisibility(
                            imsInvalidDetailsError
                    );

            String actualErrorMessage =
                    errorElement.getText()
                            .trim()
                            .replaceAll("\\s+", " ");

            String expectedErrorMessage =
                    "Invalid IMS resource details";

            boolean displayed =
                    errorElement.isDisplayed();

            boolean messageMatches =
                    expectedErrorMessage.equalsIgnoreCase(
                            actualErrorMessage
                    );

            LoggerUtils.info(
                    "IMS invalid-detail UI validation"
                            + " | Error displayed: "
                            + displayed
                            + " | Expected message matched: "
                            + messageMatches
            );

            return displayed
                    && messageMatches;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "IMS invalid-detail error validation failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    private final By imsInvalidDetailsErrorOkButton = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[normalize-space()='Invalid IMS resource details']]" +
            "//button[@type='button' and normalize-space()='OK']"
    );
    //-----------------Add a method to close the popup----------------
    public void closeImsInvalidDetailsErrorPopup() {

        LoggerUtils.info(
                "Closing IMS invalid-detail error popup"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        WebElement okButton =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                imsInvalidDetailsErrorOkButton
                        )
                );

        try {
            okButton.click();

            LoggerUtils.info(
                    "IMS invalid-detail popup OK clicked "
                            + "using Selenium"
            );

        } catch (Exception clickException) {

            LoggerUtils.info(
                    "Normal OK click failed. "
                            + "Trying JavaScript click."
            );

            okButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            imsInvalidDetailsErrorOkButton
                    )
            );

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            okButton
                    );
        }

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        imsInvalidDetailsError
                )
        );

        LoggerUtils.info(
                "IMS invalid-detail error popup closed"
        );
    }
    //--------------------------------------Validate that the browser attempted the request-------------------
    public boolean validateMockedImsDetailsRequest(
            String expectedMsisdn) {

        try {
            LoggerUtils.info(
                    "Validating mocked IMS fetchImsDetails request"
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(20)
            );

            Map<String, Object> evidence =
                    wait.until(driver -> {

                        Map<String, Object> currentEvidence =
                                ImsBrowserApiMock.getEvidence();

                        boolean intercepted =
                                Boolean.TRUE.equals(
                                        currentEvidence.get(
                                                "intercepted"
                                        )
                                );

                        return intercepted
                                ? currentEvidence
                                : null;
                    });

            String method =
                    String.valueOf(
                            evidence.get("method")
                    );

            String requestUrl =
                    String.valueOf(
                            evidence.get("url")
                    );

            Object requestBodyObject =
                    evidence.get("requestBody");

            String requestBody =
                    requestBodyObject == null
                            ? ""
                            : requestBodyObject.toString();

            boolean postMethod =
                    "POST".equalsIgnoreCase(method);

            boolean endpointMatches =
                    requestUrl.contains(
                            "/mobility-crm/api/simHistory/fetchImsDetails"
                    );

            boolean requestBodyAvailable =
                    !requestBody.isBlank();

            boolean msisdnMatches = false;
            boolean resourceTypeMatches = false;
            boolean simIdentifierAvailable = false;

            if (requestBodyAvailable) {

                JsonNode requestJson =
                        objectMapper.readTree(
                                requestBody
                        );

                String resourceType =
                        requestJson.path("resourceType")
                                .asText();

                String actualMsisdn =
                        getResourceCharacteristicValue(
                                requestJson,
                                "MSISDN"
                        );

                String simIdentifier =
                        getResourceCharacteristicValue(
                                requestJson,
                                "SIM"
                        );

                resourceTypeMatches =
                        "SIM".equalsIgnoreCase(
                                resourceType
                        );

                msisdnMatches =
                        expectedMsisdn.equals(
                                actualMsisdn
                        );

                simIdentifierAvailable =
                        simIdentifier != null
                                && !simIdentifier.isBlank();
            }

            LoggerUtils.info(
                    "Mocked IMS request validation"
                            + " | Request intercepted: true"
                            + " | POST method: "
                            + postMethod
                            + " | Endpoint matched: "
                            + endpointMatches
                            + " | Request body available: "
                            + requestBodyAvailable
                            + " | Resource type SIM: "
                            + resourceTypeMatches
                            + " | MSISDN matched: "
                            + msisdnMatches
                            + " | SIM identifier available: "
                            + simIdentifierAvailable
            );

            return postMethod
                    && endpointMatches
                    && requestBodyAvailable
                    && resourceTypeMatches
                    && msisdnMatches
                    && simIdentifierAvailable;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Mocked IMS request validation failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    //-------------------------------------Validate that HTTP 404 was returned--------------------------------
    public boolean isMockedImsDetails404Received() {

        try {
            Map<String, Object> evidence =
                    ImsBrowserApiMock.getEvidence();

            Object statusObject =
                    evidence.get(
                            "responseStatus"
                    );

            int actualStatus = -1;

            if (statusObject instanceof Number) {

                actualStatus =
                        ((Number) statusObject)
                                .intValue();

            } else if (statusObject != null) {

                actualStatus =
                        Integer.parseInt(
                                statusObject.toString()
                        );
            }

            boolean statusMatches =
                    actualStatus == 404;

            LoggerUtils.info(
                    "Mocked IMS HTTP response validation"
                            + " | Expected status: 404"
                            + " | Actual status: "
                            + actualStatus
                            + " | Status matched: "
                            + statusMatches
            );

            return statusMatches;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Mocked IMS HTTP 404 validation failed: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    public void answerYesToAuthenticationQuestionsForImsFailure() {

        LoggerUtils.info(
                "Answering Yes to SIM authentication questions "
                        + "for IMS failure validation"
        );

        answerQuestionIfAuthenticationModalOpen(
                alternateNumberYes,
                alternateNumberYesRadio,
                "Alternate Number",
                "Yes"
        );

        answerQuestionIfAuthenticationModalOpen(
                poaTypeYes,
                poaTypeYesRadio,
                "POA Type",
                "Yes"
        );

        answerQuestionIfAuthenticationModalOpen(
                poiTypeYes,
                poiTypeYesRadio,
                "POI Type",
                "Yes"
        );

        answerQuestionIfAuthenticationModalOpen(
                fatherNameYes,
                fatherNameYesRadio,
                "Father/Spouse Name",
                "Yes"
        );

        answerQuestionIfAuthenticationModalOpen(
                customerNameYes,
                customerNameYesRadio,
                "Customer Name",
                "Yes"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        wait.until(driver ->
                !isAuthenticationModalDisplayed()
                        ? true
                        : null
        );

        LoggerUtils.info(
                "SIM authentication completed. "
                        + "Waiting for mocked IMS failure handling."
        );
    }
    public boolean isImsDetailsApiNotInvoked() {

        LoggerUtils.info(
                "Checking that IMS details API was not invoked "
                        + "after failed authentication"
        );

        return ImsNetworkMonitor
                .verifyImsRequestNotInvoked(
                        Duration.ofSeconds(10)
                );
    }

    public void answerYesToAuthenticationQuestionsForBlockedPinPuk() {

        LoggerUtils.info(
                "Answering Yes to SIM authentication questions "
                        + "for blocked PIN/PUK validation"
        );

        answerQuestionIfAuthenticationModalOpen(
                alternateNumberYes,
                alternateNumberYesRadio,
                "Alternate Number",
                "Yes"
        );

        answerQuestionIfAuthenticationModalOpen(
                poaTypeYes,
                poaTypeYesRadio,
                "POA Type",
                "Yes"
        );

        answerQuestionIfAuthenticationModalOpen(
                poiTypeYes,
                poiTypeYesRadio,
                "POI Type",
                "Yes"
        );

        answerQuestionIfAuthenticationModalOpen(
                fatherNameYes,
                fatherNameYesRadio,
                "Father/Spouse Name",
                "Yes"
        );

        answerQuestionIfAuthenticationModalOpen(
                customerNameYes,
                customerNameYesRadio,
                "Customer Name",
                "Yes"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        /*
         * Authentication is complete when its modal closes.
         * Do not wait for PUK1 because the value must remain hidden.
         */
        wait.until(driver ->
                !isAuthenticationModalDisplayed()
                        ? true
                        : null
        );

        /*
         * Wait for the expected blocking popup.
         */
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        handsetSimLostPinPukErrorPopup
                )
        );

        LoggerUtils.info(
                "SIM authentication completed and "
                        + "Handset/SIM Lost PIN/PUK block popup displayed"
        );
    }
    public boolean isPinPukBlockedForHandsetSimLostOrder() {

        try {
            LoggerUtils.info(
                    "Validating PIN/PUK is blocked because "
                            + "an open Handset/SIM Lost order exists"
            );

            WebElement errorMessage =
                    Wait.waitForVisibility(
                            handsetSimLostPinPukErrorMessage
                    );

            String actualMessage =
                    errorMessage.getText()
                            .trim()
                            .replaceAll("\\s+", " ");

            String expectedMessage =
                    "PIN/PUK details cannot be viewed because "
                            + "an handset or SIM lost order exists "
                            + "for the customer.";

            boolean displayed =
                    errorMessage.isDisplayed();

            boolean messageMatches =
                    expectedMessage.equalsIgnoreCase(
                            actualMessage
                    );

            LoggerUtils.info(
                    "Handset/SIM Lost PIN/PUK block validation"
                            + " | Error displayed: "
                            + displayed
                            + " | Expected message matched: "
                            + messageMatches
            );

            return displayed
                    && messageMatches;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Handset/SIM Lost PIN/PUK block validation failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    public void closeHandsetSimLostPinPukErrorPopup() {

        LoggerUtils.info(
                "Closing Handset/SIM Lost PIN/PUK error popup"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        WebElement okButton =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                handsetSimLostPinPukErrorOkButton
                        )
                );

        try {
            okButton.click();

            LoggerUtils.info(
                    "Handset/SIM Lost PIN/PUK popup "
                            + "OK clicked using Selenium"
            );

        } catch (Exception clickException) {

            LoggerUtils.info(
                    "Normal OK click failed. "
                            + "Trying JavaScript click."
            );

            okButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            handsetSimLostPinPukErrorOkButton
                    )
            );

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            okButton
                    );
        }

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        handsetSimLostPinPukErrorPopup
                )
        );

        LoggerUtils.info(
                "Handset/SIM Lost PIN/PUK error popup closed"
        );
    }
    //--------------------------------------Configure the 500 mock-----------------------------
    public void configureImsInternalServerErrorResponse() {

        LoggerUtils.info(
                "Configuring IMS HTTP 500 "
                        + "internal server error response"
        );

        ImsBrowserApiMock.configure500Response();

        boolean configured =
                ImsBrowserApiMock.is500MockConfigured();

        LoggerUtils.info(
                "IMS HTTP 500 mock configuration status: "
                        + configured
        );

        if (!configured) {

            throw new IllegalStateException(
                    "IMS HTTP 500 browser mock "
                            + "was not configured successfully"
            );
        }

        LoggerUtils.info(
                "IMS fetchImsDetails XHR 500 mock "
                        + "configured successfully"
        );
    }
    //------------------------------------Validate the request-------------------------------------
    public boolean validateRealIms500Request(
            String expectedMsisdn) {

        try {
            LoggerUtils.info(
                    "Capturing and validating real IMS HTTP 500 request"
            );

            boolean captured =
                    ImsNetworkMonitor
                            .captureIms500RequestAndResponse();

            if (!captured) {
                LoggerUtils.error(
                        "Real IMS HTTP 500 request and response "
                                + "were not captured"
                );

                return false;
            }

            String requestMethod =
                    ImsNetworkContext
                            .getRequestMethod();

            String requestUrl =
                    ImsNetworkContext
                            .getRequestUrl();

            String requestBody =
                    ImsNetworkContext
                            .getRequestBody();

            Integer responseStatus =
                    ImsNetworkContext
                            .getResponseStatus();

            if (requestBody == null
                    || requestBody.isBlank()) {

                LoggerUtils.error(
                        "IMS HTTP 500 request body is unavailable"
                );

                return false;
            }

            JsonNode requestJson =
                    objectMapper.readTree(
                            requestBody
                    );

            String resourceType =
                    requestJson.path("resourceType")
                            .asText();

            String actualMsisdn =
                    getResourceCharacteristicValue(
                            requestJson,
                            "MSISDN"
                    );

            String simIdentifier =
                    getResourceCharacteristicValue(
                            requestJson,
                            "SIM"
                    );

            boolean postMethod =
                    "POST".equalsIgnoreCase(
                            requestMethod
                    );

            boolean endpointMatches =
                    requestUrl != null
                            && requestUrl.contains(
                                    "/mobility-crm/api/simHistory/fetchImsDetails"
                            );

            boolean statusMatches =
                    responseStatus != null
                            && responseStatus == 500;

            boolean resourceTypeMatches =
                    "SIM".equalsIgnoreCase(
                            resourceType
                    );

            boolean msisdnMatches =
                    expectedMsisdn.equals(
                            actualMsisdn
                    );

            boolean simAvailable =
                    simIdentifier != null
                            && !simIdentifier.isBlank();

            LoggerUtils.info(
                    "Real IMS HTTP 500 request validation"
                            + " | POST method: "
                            + postMethod
                            + " | Endpoint matched: "
                            + endpointMatches
                            + " | HTTP 500: "
                            + statusMatches
                            + " | Resource type SIM: "
                            + resourceTypeMatches
                            + " | MSISDN matched: "
                            + msisdnMatches
                            + " | SIM identifier available: "
                            + simAvailable
            );

            return postMethod
                    && endpointMatches
                    && statusMatches
                    && resourceTypeMatches
                    && msisdnMatches
                    && simAvailable;

        } catch (Exception exception) {
            LoggerUtils.error(
                    "Real IMS HTTP 500 request validation failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    //----------------------------------Validate HTTP status 500------------------------------------
    public boolean isMockedImsDetails500Received() {

        try {
            Map<String, Object> evidence =
                    ImsBrowserApiMock
                            .get500Evidence();

            Object statusObject =
                    evidence.get(
                            "responseStatus"
                    );

            int actualStatus = -1;

            if (statusObject instanceof Number) {

                actualStatus =
                        ((Number) statusObject)
                                .intValue();

            } else if (statusObject != null) {

                actualStatus =
                        Integer.parseInt(
                                statusObject.toString()
                        );
            }

            boolean statusMatches =
                    actualStatus == 500;

            LoggerUtils.info(
                    "Mocked IMS HTTP response validation"
                            + " | Expected status: 500"
                            + " | Actual status: "
                            + actualStatus
                            + " | Status matched: "
                            + statusMatches
            );

            return statusMatches;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Mocked IMS HTTP 500 validation failed: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    //-----------------------------------Validate the error response body-----------------------------
    public boolean validateIms500ErrorResponse() {

        try {
            Map<String, Object> evidence =
                    ImsBrowserApiMock
                            .get500Evidence();

            Object responseBodyObject =
                    evidence.get(
                            "responseBody"
                    );

            if (responseBodyObject == null) {

                LoggerUtils.error(
                        "IMS HTTP 500 response body is unavailable"
                );

                return false;
            }

            JsonNode responseJson =
                    objectMapper.readTree(
                            responseBodyObject.toString()
                    );

            String status =
                    responseJson.path("status")
                            .asText();

            String statusCode =
                    responseJson.path("statusCode")
                            .asText();

            String statusDescription =
                    responseJson.path("statusDesc")
                            .asText();

            String errorType =
                    responseJson.path("errorType")
                            .asText();

            String correlationId =
                    responseJson.path("correlationId")
                            .asText();

            String path =
                    responseJson.path("path")
                            .asText();

            boolean failureStatus =
                    "FAILURE".equalsIgnoreCase(
                            status
                    );

            boolean codeMatches =
                    "PIN_PUK_500".equalsIgnoreCase(
                            statusCode
                    );

            boolean descriptionMatches =
                    statusDescription
                            .toLowerCase()
                            .contains(
                                    "no response received from ims"
                            );

            boolean errorTypeMatches =
                    "PLATFORM-EXCEPTION"
                            .equalsIgnoreCase(
                                    errorType
                            );

            boolean correlationAvailable =
                    correlationId != null
                            && !correlationId.isBlank();

            boolean pathMatches =
                    path.contains(
                            "fetchImsDetails"
                    );

            LoggerUtils.info(
                    "IMS HTTP 500 response validation"
                            + " | FAILURE status: "
                            + failureStatus
                            + " | PIN_PUK_500 code: "
                            + codeMatches
                            + " | Description matched: "
                            + descriptionMatches
                            + " | Platform exception: "
                            + errorTypeMatches
                            + " | Correlation ID available: "
                            + correlationAvailable
                            + " | Path matched: "
                            + pathMatches
            );

            return failureStatus
                    && codeMatches
                    && descriptionMatches
                    && errorTypeMatches
                    && correlationAvailable
                    && pathMatches;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "IMS HTTP 500 response validation failed: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    public boolean isRealImsDetails500Received() {
        try {
            Integer actualStatus =
                    ImsNetworkContext
                            .getResponseStatus();

            boolean statusMatches =
                    actualStatus != null
                            && actualStatus == 500;

            LoggerUtils.info(
                    "Real IMS HTTP response validation"
                            + " | Expected status: 500"
                            + " | Actual status: "
                            + actualStatus
                            + " | Status matched: "
                            + statusMatches
            );

            return statusMatches;

        } catch (Exception exception) {
            LoggerUtils.error(
                    "Real IMS HTTP 500 validation failed: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    public boolean validateRealIms500ErrorResponse() {
        try {
            String responseBody =
                    ImsNetworkContext
                            .getResponseBody();

            if (responseBody == null
                    || responseBody.isBlank()) {

                LoggerUtils.error(
                        "IMS HTTP 500 response body is unavailable"
                );

                return false;
            }

            JsonNode responseJson =
                    objectMapper.readTree(
                            responseBody
                    );

            String status =
                    responseJson.path("status")
                            .asText();

            String statusCode =
                    responseJson.path("statusCode")
                            .asText();

            String statusDescription =
                    responseJson.path("statusDesc")
                            .asText();

            String errorType =
                    responseJson.path("errorType")
                            .asText();

            String correlationId =
                    responseJson.path("correlationId")
                            .asText();

            String path =
                    responseJson.path("path")
                            .asText();

            boolean failureStatus =
                    "FAILURE".equalsIgnoreCase(
                            status
                    );

            boolean codeMatches =
                    "PIN_PUK_500".equalsIgnoreCase(
                            statusCode
                    );

            boolean descriptionMatches =
                    statusDescription
                            .toLowerCase()
                            .contains(
                                    "no response received from ims"
                            );

            boolean errorTypeMatches =
                    "PLATFORM-EXCEPTION"
                            .equalsIgnoreCase(
                                    errorType
                            );

            boolean correlationAvailable =
                    correlationId != null
                            && !correlationId.isBlank();

            boolean pathMatches =
                    path != null
                            && path.contains(
                                    "fetchImsDetails"
                            );

            LoggerUtils.info(
                    "Real IMS HTTP 500 response validation"
                            + " | FAILURE status: "
                            + failureStatus
                            + " | PIN_PUK_500 code: "
                            + codeMatches
                            + " | Description matched: "
                            + descriptionMatches
                            + " | Platform exception: "
                            + errorTypeMatches
                            + " | Correlation ID available: "
                            + correlationAvailable
                            + " | Path matched: "
                            + pathMatches
            );

            return failureStatus
                    && codeMatches
                    && descriptionMatches
                    && errorTypeMatches
                    && correlationAvailable
                    && pathMatches;

        } catch (Exception exception) {
            LoggerUtils.error(
                    "Real IMS HTTP 500 response validation failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    //-------------------------------------Add popup validation------------------------------------
    public boolean isImsServerErrorMessageDisplayed() {

        try {
            LoggerUtils.info(
                    "Validating IMS HTTP 500 error message"
            );

            WebElement messageElement =
                    Wait.waitForVisibility(
                            imsServerErrorMessage
                    );

            String actualMessage =
                    messageElement.getText()
                            .trim()
                            .replaceAll("\\s+", " ");

            String expectedMessage =
                    "No response received from IMS "
                            + "for PIN/PUK details";

            boolean displayed =
                    messageElement.isDisplayed();

            boolean matches =
                    expectedMessage.equalsIgnoreCase(
                            actualMessage
                    );

            LoggerUtils.info(
                    "IMS HTTP 500 UI validation"
                            + " | Error displayed: "
                            + displayed
                            + " | Expected message matched: "
                            + matches
            );

            return displayed
                    && matches;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "IMS HTTP 500 UI validation failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    //----------------------------------Add popup close method---------------------------
    public void closeImsServerErrorPopup() {

        LoggerUtils.info(
                "Closing IMS HTTP 500 error popup"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        WebElement okButton =
                wait.until(
                        ExpectedConditions
                                .elementToBeClickable(
                                        imsServerErrorOkButton
                                )
                );

        try {
            okButton.click();

            LoggerUtils.info(
                    "IMS HTTP 500 popup OK clicked "
                            + "using Selenium"
            );

        } catch (Exception clickException) {

            LoggerUtils.info(
                    "Normal IMS error popup click failed. "
                            + "Trying JavaScript click."
            );

            okButton = wait.until(
                    ExpectedConditions
                            .elementToBeClickable(
                                    imsServerErrorOkButton
                            )
            );

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            okButton
                    );
        }

        wait.until(
                ExpectedConditions
                        .invisibilityOfElementLocated(
                                imsServerErrorPopup
                        )
        );

        LoggerUtils.info(
                "IMS HTTP 500 error popup closed"
        );
    }
    public boolean validateMockedIms500Request(
            String expectedMsisdn) {

        try {
            LoggerUtils.info(
                    "Validating mocked IMS HTTP 500 request"
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(20)
            );

            Map<String, Object> evidence =
                    wait.until(driver -> {

                        Map<String, Object> currentEvidence =
                                ImsBrowserApiMock
                                        .get500Evidence();

                        boolean intercepted =
                                Boolean.TRUE.equals(
                                        currentEvidence.get(
                                                "intercepted"
                                        )
                                );

                        return intercepted
                                ? currentEvidence
                                : null;
                    });

            String method =
                    String.valueOf(
                            evidence.get("method")
                    );

            String requestUrl =
                    String.valueOf(
                            evidence.get("url")
                    );

            Object requestBodyObject =
                    evidence.get("requestBody");

            String requestBody =
                    requestBodyObject == null
                            ? ""
                            : requestBodyObject.toString();

            boolean postMethod =
                    "POST".equalsIgnoreCase(
                            method
                    );

            boolean endpointMatches =
                    requestUrl.contains(
                            "/mobility-crm/api/simHistory/fetchImsDetails"
                    );

            boolean requestBodyAvailable =
                    !requestBody.isBlank();

            boolean resourceTypeMatches =
                    false;

            boolean msisdnMatches =
                    false;

            boolean simIdentifierAvailable =
                    false;

            if (requestBodyAvailable) {

                JsonNode requestJson =
                        objectMapper.readTree(
                                requestBody
                        );

                String resourceType =
                        requestJson.path(
                                "resourceType"
                        )
                        .asText();

                String actualMsisdn =
                        getResourceCharacteristicValue(
                                requestJson,
                                "MSISDN"
                        );

                String simIdentifier =
                        getResourceCharacteristicValue(
                                requestJson,
                                "SIM"
                        );

                resourceTypeMatches =
                        "SIM".equalsIgnoreCase(
                                resourceType
                        );

                msisdnMatches =
                        expectedMsisdn.equals(
                                actualMsisdn
                        );

                simIdentifierAvailable =
                        simIdentifier != null
                                && !simIdentifier.isBlank();
            }

            LoggerUtils.info(
                    "Mocked IMS HTTP 500 request validation"
                            + " | Request intercepted: true"
                            + " | POST method: "
                            + postMethod
                            + " | Endpoint matched: "
                            + endpointMatches
                            + " | Request body available: "
                            + requestBodyAvailable
                            + " | Resource type SIM: "
                            + resourceTypeMatches
                            + " | MSISDN matched: "
                            + msisdnMatches
                            + " | SIM identifier available: "
                            + simIdentifierAvailable
            );

            return postMethod
                    && endpointMatches
                    && requestBodyAvailable
                    && resourceTypeMatches
                    && msisdnMatches
                    && simIdentifierAvailable;

        } catch (TimeoutException exception) {

            Map<String, Object> evidence =
                    ImsBrowserApiMock
                            .get500Evidence();

            LoggerUtils.error(
                    "Mocked IMS HTTP 500 request was not intercepted"
                            + " | Mock configured: "
                            + evidence.get("configured")
                            + " | XHR open matched: "
                            + evidence.get("openMatched")
                            + " | Intercepted: "
                            + evidence.get("intercepted")
                            + " | Request count: "
                            + evidence.get("requestCount")
                            + " | Transport: "
                            + evidence.get("transport")
                            + " | Method: "
                            + evidence.get("method")
                            + " | URL available: "
                            + (evidence.get("url") != null)
            );


            return false;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Mocked IMS HTTP 500 request validation failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }
    public boolean captureIrPurgeOrderId() {

        try {
            LoggerUtils.info(
                    "Capturing generated IR Purge Order ID"
            );

            WebElement orderNumberElement =
                    Wait.waitForVisibility(
                            irPurgeOrderNumber
                    );

            String orderNumberText =
                    orderNumberElement.getText()
                            .trim()
                            .replaceAll("\\s+", " ");

            Pattern orderPattern =
                    Pattern.compile(
                            "\\b[A-Z]{3,4}O\\d+\\b",
                            Pattern.CASE_INSENSITIVE
                    );

            Matcher matcher =
                    orderPattern.matcher(
                            orderNumberText
                    );

            if (!matcher.find()) {

                LoggerUtils.error(
                        "Generated IR Purge Order ID "
                                + "was not found in success popup"
                );

                return false;
            }

            String orderId =
                    matcher.group()
                            .toUpperCase();

            ScenarioContext.setOrderId(
                    orderId
            );

            LoggerUtils.info(
                    "IR Purge Order ID captured successfully"
                            + " | Order ID available: true"
            );

            return true;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "IR Purge Order ID capture failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

}

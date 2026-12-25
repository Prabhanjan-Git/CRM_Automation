package validation;

import java.awt.Desktop.Action;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import core.Assertion;
import core.LoggerUtils;
import core.Wait;
import model.Agent;
import utils.ScenarioContext;

public class ValidationEngine {

    /*
     * this function is used to check if details given and expected agent is same or
     * not
     */
    public static void validateAgent(Agent actual, Agent expected) {

    	String expectedFullName = expected.getFirstName() + " " + expected.getLastName();
    	String actualFullName = actual.getFirstName() + " " + actual.getLastName();

    	Assertion.softAssertEquals(actualFullName, expectedFullName, "Fullname mismatch");
    	Assertion.softAssertEquals(actual.getEmail(), expected.getEmail(), "Email mismatch");
    	Assertion.softAssertEquals(actual.getCircleId(), expected.getCircleId(), "Circle mismatch");
    	Assertion.softAssertEquals(actual.getPrimaryGroup(), expected.getPrimarySubGroup(), "Division mismatch");
    	Assertion.softAssertEquals(actual.getPrimarySubGroup(), expected.getPrimaryGroup(), "Position mismatch");
    	Assertion.softAssertEquals(actual.getUpdatedBy(), expected.getUpdatedBy(), "Role mismatch");

    	// Optional
    	// assertEquals(actual.getLastLoginAt(), expected.getLastLoginAt());
    }

    /*
     * Validates whether user has successfully navigated to Upload Page
     *
     * Validation Criteria: 1. Browse link should be visible 2. Download sample file
     * link should be visible 3. Upload button should be visible
     */
    public static boolean isUserOnUploadPage() {

    	By browseLink = By.xpath("//*[text()='Browse']");
    	By downloadSampleFile = By.xpath("//*[text()='Download sample file']");
    	By uploadButton = By.xpath("//button[normalize-space()='Upload']");

    	try {

    		boolean isBrowseVisible = Wait.waitForVisibility(browseLink).isDisplayed();

    		boolean isDownloadLinkVisible = Wait.waitForVisibility(downloadSampleFile).isDisplayed();

    		boolean isUploadButtonVisible = Wait.waitForVisibility(uploadButton).isDisplayed();

    		boolean result = isBrowseVisible && isDownloadLinkVisible && isUploadButtonVisible;

    		LoggerUtils.info("Upload Page Validation Result : " + result);

    		return result;

    	} catch (Exception e) {

    		LoggerUtils.error("Failed to validate Upload Page. User is not on Upload Page.");

    		return false;
    	}
    }

    /*
     *
     */

    public static boolean validatePopupMessage(String expectedMessage) {

//		final By POPUP_MESSAGE = By.xpath("//div[contains(@class,'errorResp')]//div[1]/div");
    	final By POPUP_MESSAGE = By.cssSelector(".modal-body .errorResp");
    	final By POPUP_OK_BUTTON = By.xpath("//button[contains(@class,'customAlertOkBtn')]");

    	try {

    		String actualMessage = Wait.waitForVisibility(POPUP_MESSAGE).getText().trim();

    		LoggerUtils.info("Expected : " + expectedMessage);
    		LoggerUtils.info("Actual   : " + actualMessage);

    		return actualMessage.toLowerCase().contains(expectedMessage.toLowerCase());

    	} catch (Exception e) {

    		LoggerUtils.error("Failed while validating popup message");

    		return false;
    	}
    }

    /**
     * Validates a popup message, clicks its confirmation button, and verifies that
     * the popup closes.
     *
     * @param popupLocator    locator of the complete popup
     * @param messageLocator  locator of the popup message
     * @param buttonLocator   locator of the confirmation button
     * @param expectedMessage expected popup message
     * @param popupName       readable popup name for logging
     */
    public static void validatePopupAndClickButton(By popupLocator, By messageLocator, By buttonLocator,
    		String expectedMessage, String popupName) {

    	LoggerUtils.info("Validating popup: " + popupName);

    	WebElement popup = Wait.waitForVisibility(popupLocator);

    	Assertion.assertTrue(popup != null && popup.isDisplayed(), popupName + " popup is not displayed");

    	WebElement messageElement = Wait.waitForVisibility(messageLocator);

    	String actualMessage = messageElement.getText().trim();

    	LoggerUtils.info(popupName + " message: " + actualMessage);

    	Assertion.assertEquals(actualMessage, expectedMessage, popupName + " message does not match");

    	WebElement button = Wait.waitForClickability(buttonLocator);

    	Assertion.assertTrue(button.isDisplayed() && button.isEnabled(),
    			popupName + " confirmation button is not clickable");

    	button.click();

    	Assertion.assertTrue(Wait.waitForInVisibility(popupLocator),
    			popupName + " popup did not close " + "after clicking the button");

    	LoggerUtils.info(popupName + " validated and closed successfully");
    }

    public static boolean validateErrorMessage(String expectedMessage) {

    	final By ERROR_MESSAGE = By.cssSelector(".alert.alert-danger");

    	try {

    		String actualMessage = Wait.waitForVisibility(ERROR_MESSAGE).getText().trim();

    		LoggerUtils.info("Expected : " + expectedMessage);
    		LoggerUtils.info("Actual   : " + actualMessage);

    		return actualMessage.equalsIgnoreCase(expectedMessage);

    	} catch (Exception e) {

    		LoggerUtils.error("Failed while validating error message");

    		return false;
    	}
    }

    public static void verifySRCreatedSuccessfully(String msg) {

    	By srSuccessMessage = By.xpath("//p[contains(text(),'SR Submitted Successfully')]");

    	By srDetailsMessage = By.xpath("//div[contains(@class,'_bodyInfoContainer')]");

    	By successOkButton = By.xpath("//button[normalize-space()='OK']");

    	Assertion.assertTrue(Wait.waitForVisibility(srSuccessMessage).isDisplayed(),
    			"SR success popup is not displayed");

    	String details = Wait.waitForVisibility(srDetailsMessage).getText().trim();

    	Assertion.assertTrue(details.contains(msg), "Invalid SR creation message : " + details);

    	Matcher matcher = Pattern.compile("SR\\s*#\\s*-\\s*([A-Z]+\\d+)").matcher(details);

    	String srNumber = matcher.find() ? matcher.group(1) : null;

    	LoggerUtils.info("Captured SR Number : " + srNumber);

    	ScenarioContext.setSR(srNumber);

    	core.Action.click(successOkButton, "Success OK Button");
    }

    /*
     * =============================================================================
     * =================== customer not found ======================================
     * =============================================================================
     */
    public static void validateCustomerNotFoundPopup(String msisdn) {

//		Locators
    	By customerNotFoundPopup = By.xpath("//p[contains(@class,'bodyMsgText')]");
    	By yesButton = By.xpath("//button[normalize-space()='Yes']");
    	By noButton = By.xpath("//button[normalize-space()='No']");
    	String expectedMessage = "Customer Not found for " + msisdn;

    	WebElement messageElement = Wait.waitForVisibility(customerNotFoundPopup);

    	Assertion.assertTrue(messageElement.isDisplayed(), "Customer Not Found popup is not displayed");

    	String actualMessage = messageElement.getText().trim().replaceAll("\\s+", " ");

    	LoggerUtils.info("Customer Not Found Popup Message : " + actualMessage);

    	Assertion.assertTrue(actualMessage.contains(expectedMessage),
    			"Expected message not found. Actual : " + actualMessage);

    	Assertion.assertTrue(Wait.waitForVisibility(yesButton).isDisplayed(), "Yes button is not displayed");

    	Assertion.assertTrue(Wait.waitForVisibility(noButton).isDisplayed(), "No button is not displayed");

    	LoggerUtils.info("Customer Not Found popup validated successfully");
    }

    public static void validateNoDetailsFoundPopup() {

    	By noDetailsPopup = By.xpath("//div[contains(@class,'modal-body')]");
    	By noDetailsMessage = By.xpath("//div[@class='errorResp']//div[contains(text(),'No details found')]");
    	By noDetailsOkButton = By.xpath("//button[normalize-space()='OK']");

    	LoggerUtils.info("Validating No Details Found popup");

    	WebElement popup = Wait.waitForVisibility(noDetailsPopup);

    	Assertion.assertTrue(popup.isDisplayed(), "No Details Found popup is not displayed");

    	String actualMessage = Wait.waitForVisibility(noDetailsMessage).getText().trim();

    	Assertion.assertEquals(actualMessage, "No details found", "Incorrect popup message displayed");

    	WebElement okButton = Wait.waitForClickability(noDetailsOkButton);

    	Assertion.assertTrue(okButton.isDisplayed() && okButton.isEnabled(), "OK button is not clickable");

    	LoggerUtils.info("Popup Message : " + actualMessage);

    	okButton.click();

    	Assertion.assertTrue(Wait.waitForInVisibility(noDetailsPopup), "Popup did not close after clicking OK");

    	LoggerUtils.info("No Details Found popup validated successfully");
    }


    public static void validateErrorPopup(String expectedMessage) {

        By popup = By.xpath("//div[contains(@class,'modal-body')]");
        By message = By.xpath("//div[@class='errorResp']");
        By okButton = By.xpath("//button[normalize-space()='OK']");

        LoggerUtils.info("Validating Error Popup");

        WebElement popupElement = Wait.waitForVisibility(popup);

        Assertion.assertTrue(
                popupElement.isDisplayed(),
                "Error popup is not displayed");

        String actualMessage = Wait.waitForVisibility(message)
                .getText()
                .trim()
                .replaceAll("\\s+", " ");

        LoggerUtils.info("Actual Message : " + actualMessage);
        LoggerUtils.info("Expected Message : " + expectedMessage);

        Assertion.assertTrue(
                actualMessage.toLowerCase()
                        .contains(expectedMessage.toLowerCase()),
                "Expected message not found."
                        + "\nExpected Contains: " + expectedMessage
                        + "\nActual: " + actualMessage);

        WebElement okBtn = Wait.waitForClickability(okButton);

        Assertion.assertTrue(
                okBtn.isDisplayed() && okBtn.isEnabled(),
                "OK button is not clickable");

        okBtn.click();

        Assertion.assertTrue(
                Wait.waitForInVisibility(popup),
                "Popup did not close after clicking OK");

        LoggerUtils.info("Error popup validated successfully");
    }


}

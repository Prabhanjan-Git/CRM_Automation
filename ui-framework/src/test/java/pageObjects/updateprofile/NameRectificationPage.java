package pageObjects.updateprofile;

import java.awt.Desktop.Action;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import base.BasePage;
import core.Assertion;
import core.Wait;
import utils.LoggerUtils;
import utils.ScenarioContext;
import utils.Utils;

public class NameRectificationPage extends BasePage {

	/*
	 * =============================== LOCATORS ====================================
	 */
	private By firstNameRectification = By.xpath("//label[contains(text(),'First Name')]/following::input[1]");

	private By middleNameRectification = By.xpath("//label[contains(text(),'Middle Name')]/following::input[1]");

	private By lastNameRectification = By.xpath("//label[contains(text(),'Last Name')]/following::input[1]");

	private By salutationRectification = By.xpath("//label[contains(text(),'Salutation')]/following::select[1]");

	private By genderRectification = By.xpath("//label[contains(text(),'Gender')]/following::select[1]");

	private By noChangeMessage = By.xpath("//div[contains(@class,'no-change-message')]");

	private By submitButton = By.xpath("//button[contains(@class,'gj-submit-btn')]");

	private By srSuccessMessage = By.xpath("//p[contains(text(),'SR Submitted Successfully')]");

	private By srDetailsMessage = By.xpath("//div[contains(@class,'_bodyInfoContainer')]");

	private By successOkButton = By.xpath("//button[normalize-space()='OK']");
	
	private By validationErrorMessage =
	        By.xpath("//div[contains(@class,'validation-section')]//li");

	/*
	 * =============================================================== ACTIONS
	 * ================================================================
	 */

	public void verifyCustomerDetailsAutoPopulated() {

		String firstName = getValue(firstNameRectification, "firstname");
		String middleName = getValue(middleNameRectification, "middle name");
		String lastName = getValue(lastNameRectification, "last name");

		String salutation = new Select(Wait.waitForPresence(salutationRectification)).getFirstSelectedOption().getText()
				.trim();

		String gender = new Select(Wait.waitForPresence(genderRectification)).getFirstSelectedOption().getText().trim();

		LoggerUtils.info("First Name Value = [" + firstName + "]");
		LoggerUtils.info("Middle Name Value = [" + middleName + "]");
		LoggerUtils.info("Last Name Value = [" + lastName + "]");

		Assertion.assertTrue(!firstName.isBlank(), "First Name is not auto populated");

		Assertion.assertTrue(!lastName.isBlank(), "Last Name is not auto populated");

		LoggerUtils.info("Customer details auto-populated successfully");
	}

	/*
	 * function to validate no change msg will show in case on no change
	 */
	public void verifyNoChangeMessageDisplayed() {

		String actualMessage = Wait.waitForVisibility(noChangeMessage).getText().trim();

		Assertion.assertEquals(actualMessage, "Please change at least one value before submitting the SR.",
				"No Change message mismatch");

		LoggerUtils.info("No Change message validated successfully");
	}

	/*
	 * function to validate if no change is made then, submit button should be
	 * disabled
	 */
	public void verifySubmitButtonDisabled() {
		
		core.Action.scrollByPixels(50, 0);

		WebElement submit = Wait.waitForPresence(submitButton);

		Assertion.assertFalse(submit.isEnabled(), "Submit button should be disabled");

		LoggerUtils.info("Submit button is disabled as expected");
	}

	protected void clearAndType(By locator, String value, String elementName) {

		WebElement element = Wait.waitForVisibility(locator);

		element.clear();
		element.sendKeys(value);

		LoggerUtils.info("Entered [" + value + "] in " + elementName);
	}

	public void verifySubmitDisabledForInvalidFirstName() {

		clearAndType(firstNameRectification, "@@@123", "First Name");

		Assertion.assertFalse(Wait.waitForPresence(submitButton).isEnabled(),
				"Submit button should be disabled for invalid First Name");

		LoggerUtils.info("Submit button is disabled for invalid First Name");
	}

	public void verifySubmitDisabledForInvalidMiddleName() {

		clearAndType(firstNameRectification, "abc", "First Name");
		clearAndType(middleNameRectification, "@@@123", "Middle Name");
		clearAndType(lastNameRectification, "xyz", "Last Name");

		Assertion.assertFalse(Wait.waitForPresence(submitButton).isEnabled(),
				"Submit button should be disabled for invalid Middle Name");

		LoggerUtils.info("Submit button is disabled for invalid Middle Name");
	}

	public void verifySubmitDisabledForInvalidLastName() {

		clearAndType(firstNameRectification, "abc", "First Name");
		clearAndType(middleNameRectification, "xyz", "Middle Name");
		clearAndType(lastNameRectification, "@@123", "Last Name");

		Assertion.assertFalse(Wait.waitForPresence(submitButton).isEnabled(),
				"Submit button should be disabled for invalid Last Name");

		LoggerUtils.info("Submit button is disabled for invalid Last Name");
	}

	public void submitNameRectificationRequest() {

		Wait.waitForClickability(submitButton).click();

		LoggerUtils.info("Clicked Submit button");
	}

	public void updateFirstNameForRectification(String firstName) {

		WebElement firstNameField = Wait.waitForPresence(firstNameRectification);

		firstNameField.clear();
		firstNameField.sendKeys(firstName);

		LoggerUtils.info("Updated First Name : " + firstName);
	}

	public void verifyNameRectificationSRCreatedSuccessfully() {

		Assertion.assertTrue(Wait.waitForVisibility(srSuccessMessage).isDisplayed(),
				"SR success popup is not displayed");

		String details = Wait.waitForVisibility(srDetailsMessage).getText().trim();

		Assertion.assertTrue(details.contains("Request under process for Demographic Related_Name_Rectification"),
				"Invalid SR creation message : " + details);

		String srNumber = getGeneratedSRNumber();

		LoggerUtils.info("Generated SR Number : " + srNumber);

		ScenarioContext.setSR(srNumber);

		click(successOkButton, "Success OK Button");
	}

	public String getGeneratedSRNumber() {

		String details = Wait.waitForVisibility(srDetailsMessage).getText().trim();

		Matcher matcher = Pattern.compile("SR\\s*#\\s*-\\s*([A-Z]+\\d+)").matcher(details);

		String srNumber = matcher.find() ? matcher.group(1) : null;

		LoggerUtils.info("Captured SR Number : " + srNumber);

		return srNumber;
	}

	public void verifyUpdatedNameInCustomer360() {
		
		core.Action.scrollByPixels(0, 100);

		String expectedName = ScenarioContext.getName();
		
		LoggerUtils.info("Expected name is "+ expectedName);

		By customerName = By.xpath("//span[normalize-space()='First Name']/ancestor::div[contains(@class,'_fieldItem')]//div[contains(@class,'_value')]");

		String actualName = Wait.waitForVisibility(customerName).getText().trim();

		Assertion.assertEquals(actualName, expectedName, "Updated name is visible in Customer360");

		LoggerUtils.info("Updated name validated successfully in Customer360" + " | Expected: " + expectedName
				+ " | Actual: " + actualName);
	}
	
	public void verifyValidationErrorMessage(String expectedMessage) {

	    String actualMessage =
	            Wait.waitForVisibility(validationErrorMessage)
	                    .getText()
	                    .trim()
	                    .replace("✖", "")
	                    .trim();

	    Assertion.assertEquals(
	            actualMessage,
	            expectedMessage,
	            "Validation error message displayed correctly");

	    LoggerUtils.info(
	            "Validation error message verified successfully"
	                    + " | Expected: " + expectedMessage
	                    + " | Actual: " + actualMessage);
	}

}

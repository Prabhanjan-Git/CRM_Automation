package pageObjects.updateprofile;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import base.BasePage;
import base.DriverFactory;
import core.Action;
import core.Assertion;
import core.Wait;
import utils.LoggerUtils;
import utils.ScenarioContext;
import utils.Utils;
import validation.ValidationEngine;

public class PWDUpdate extends BasePage{
	
	
	/*
	 * =====================================================================
	 * 				LOCATORS
	 * =====================================================================
	 */
	
	private By pageTitle =
	        By.xpath("//span[contains(text(),'REQUEST (Modify or Update details)']");

	private By typeValue =
	        By.xpath("//div[text()='Type']/following-sibling::div");

	private By subTypeValue =
	        By.xpath("//div[text()='Sub Type']/following-sibling::div");

	private By subSubTypeValue =
	        By.xpath("//div[text()='Sub Sub Type']/following-sibling::div");
	
	private By pwdFlag =
	        By.xpath("//label[contains(text(),'PwD Flag')]/following::select[1]");

	private By disabilityType =
	        By.xpath("//label[contains(text(),'Type of Disability')]/following::select[1]");

	private By disabilityPercentage =
	        By.xpath("//label[contains(text(),'Percentage of Disability')]/following::input[1]");

	private By callingContactNumber =
	        By.xpath("//label[contains(text(),'Calling Contact number')]/following::input[1]");
	
	private By documentType =
	        By.xpath("//span[contains(@class,'attach-docs-doctype-chip-value')]");

	private By chooseFile =
	        By.xpath("//input[@type='file']");
	

	private By uploadNote =
	        By.xpath("//p[contains(@class,'attach-docs-note')]");

	private By submitButton =
	        By.xpath("//button[contains(@class,'gj-submit-btn')]");

	private By saveButton =
	        By.xpath("//button[contains(@class,'gj-save-btn')]");
	


	private By successPopupMessage =
	        By.xpath("//p[contains(text(),'SR Submitted Successfully')]");

	private By successPopupDetails =
	        By.xpath("//div[contains(@class,'_bodyInfoContainer')]");

	private By successPopupOKButton =
	        By.xpath("//button[normalize-space()='OK']");
	
	private By errorMessage = By.xpath("//p[contains(text(),'Cannot raise a request as a Draft is in process for PWD Category Change')]");
	
	private By okBtnBy = By.xpath("//button[text()='OK']");
	
	
	private By txtServiceRequestError = By.xpath(
	        "//p[contains(text(),'Service request creation is not allowed for the current subscriber status.')]");

	
	private By disabilityPercentageValidationMsg = By.xpath(
		    "//div[@class='validation-section']//li[contains(.,'Percentage of Disability must be between 40 and 100')]");
	

	
	
	/*
	 * ==================================================================================
	 * 		ACTIONS
	 * ===================================================================
	 */
	
	public void verifyPWDCategoryChangeScreen() {

	    Assertion.assertTrue(
	            Wait.waitForVisibility(pwdFlag).isDisplayed(),
	            "PWD Flag field not displayed");

	    Assertion.assertTrue(
	            Wait.waitForVisibility(disabilityType).isDisplayed(),
	            "Type Of Disability field not displayed");

	    Assertion.assertTrue(
	            Wait.waitForVisibility(disabilityPercentage).isDisplayed(),
	            "Disability Percentage field not displayed");

	    Assertion.assertTrue(
	            Wait.waitForVisibility(callingContactNumber).isDisplayed(),
	            "Calling Contact Number field not displayed");

	    Assertion.assertEquals(
	            Wait.waitForVisibility(documentType)
	                    .getText()
	                    .trim(),
	            "PWD CERTIFICATE",
	            "Incorrect document type displayed");

	    Assertion.assertFalse(
	            Wait.waitForPresence(submitButton).isEnabled(),
	            "Submit button should be disabled initially");

	    LoggerUtils.info(
	            "PWD Category Change screen validated successfully");
	}
	
	
	
	public void verifyPWDCategoryChangeSRCreatedSuccessfully(String msg) {

//	    String successMessage =
//	            Wait.waitForVisibility(
//	                    By.xpath("//p[contains(text(),'SR Submitted Successfully')]"))
//	                    .getText();
//
//	    Assertion.assertEquals(
//	            successMessage,
//	            "SR Submitted Successfully",
//	            "SR creation failed");
//
//	    LoggerUtils.info(
//	            "PWD Category Change SR created successfully");
		
		// validate and set the sr number in ScenarioContext
		ValidationEngine.verifySRCreatedSuccessfully(msg);
	}
	
	public void selectPWDFlag(String flag) {

	    Utils.waitAndSelectDropdownByText(
	            pwdFlag,
	            flag);

	    LoggerUtils.info(
	            "Selected PWD Flag : " + flag);
	}
	
	
	public void selectDisabilityType(String disability) {

	    Utils.waitAndSelectDropdownByText(
	            disabilityType,
	            disability);

	    LoggerUtils.info(
	            "Selected Disability Type : " + disability);
	}
	
	
	public void uploadPWDDocument(String fileName) {

	    String filePath =
	            System.getProperty("user.dir")
	            + "/src/test/resources/testData/"
	            + fileName;

	    Wait.waitForPresence(chooseFile)
	            .sendKeys(filePath);

	    LoggerUtils.info(
	            "Uploaded PWD Document : "
	                    + filePath);
	}
	
	public void enterCallingContactNumber(String mobileNumber) {

	    enterText(
	            callingContactNumber,
	            mobileNumber,
	            "Calling Contact Number");

	    LoggerUtils.info(
	            "Entered Calling Contact Number : "
	                    + mobileNumber);
	}
	
	public void enterDisabilityPercentage(String percentage) {

	    enterText(
	            disabilityPercentage,
	            percentage,
	            "Disability Percentage");

	    LoggerUtils.info(
	            "Entered Disability Percentage : "
	                    + percentage);
	}
	
	
	

	
	public void submitPWDCategoryChangeRequest() {

	    click(
	            submitButton,
	            "Submit Button");

	    LoggerUtils.info(
	            "PWD Category Change request submitted");
	}
	
	public void verifySubmitButtonEnabled() {
		
		
		Action.scrollByPixels(50, 0);

	    Assertion.assertTrue(
	            Wait.waitForClickability(submitButton)
	                    .isEnabled(),
	            "Submit button should be enabled");

	    LoggerUtils.info(
	            "Submit button enabled successfully");
	}
	
	
	public String extractPWDCategoryChangeSRNumber(String details) {

	    Matcher matcher =
	            Pattern.compile("SR\\s*#\\s*-\\s*([A-Z]+\\d+)")
	                    .matcher(details);

	    return matcher.find()
	            ? matcher.group(1)
	            : null;
	}
	
	public void verifyDraftRequestErrorMessage() {
	    String actualMessage = getText(By.xpath("//p[contains(@class,'bodyMsgText')]"), "msg");

	    Assertion .assertTrue(
	            actualMessage.contains("Cannot raise a request as a Draft is in process for PWD Category Change"),
	            "Draft request error message validation failed");
	}
	
	public void verifyOKButtonDisplayed() {
		
		WebElement element =  Wait.waitForVisibility(okBtnBy);
	    Assertion .assertTrue( element.isDisplayed()
	           ,
	            "OK button is not displayed");
	    
	    element.click();
	    
	    
	}
	
	public void verifyServiceRequestCreationNotAllowedMessage() {

	    String expectedMessage =
	            "Service request creation is not allowed for the current subscriber status.";

	    String actualMessage = getText(txtServiceRequestError, "err");

	    Assertion .assertEquals(actualMessage, expectedMessage,
	            "Service request restriction message validation failed");
	}
	
	public void verifyDisabilityPercentageValidationMessage() {

	    String expectedMessage =
	            "✖ Percentage of Disability must be between 40 and 100";

	    String actualMessage = getText(
	            disabilityPercentageValidationMsg,
	            "Disability Percentage Validation");

	    Assertion.assertEquals(
	            actualMessage,
	            expectedMessage,
	            "Disability percentage validation message mismatch");
	}
	
	
	public void verifyNameRectificationSRCreatedSuccessfully() {
		
		By srSuccessMessage = By.xpath("//p[contains(text(),'SR Submitted Successfully')]");

		By srDetailsMessage = By.xpath("//div[contains(@class,'_bodyInfoContainer')]");

		By successOkButton = By.xpath("//button[normalize-space()='OK']");

		Assertion.assertTrue(Wait.waitForVisibility(srSuccessMessage).isDisplayed(),
				"SR success popup is not displayed");

		String details = Wait.waitForVisibility(srDetailsMessage).getText().trim();

		Assertion.assertTrue(details.contains("Request under process for Demographic Related_Name_Rectification"),
				"Invalid SR creation message : " + details);

		Matcher matcher = Pattern.compile("SR\\s*#\\s*-\\s*([A-Z]+\\d+)").matcher(details);

		String srNumber = matcher.find() ? matcher.group(1) : null;

		LoggerUtils.info("Captured SR Number : " + srNumber);
		
		ScenarioContext.setSR(srNumber);

		click(successOkButton, "Success OK Button");
	}
	
	
	public void checkCommunicationHistory(String srNumber) {

		Assertion .assertTrue(
		        Wait.waitForVisibility(
		                By.xpath("//tr[td[@title='" + srNumber + "']]/td[contains(@title,'created successfully')]")
		        ).isDisplayed(),
		        "SR Created SMS not found"
		);

		Assertion .assertTrue(
		        Wait.waitForVisibility(
		                By.xpath("//tr[td[@title='" + srNumber + "']]/td[contains(@title,'SR completed Successfully')]")
		        ).isDisplayed(),
		        "SR Completed SMS not found"
		);
	}
	
	
	public void validateNewValue(String expectedValue) {

	    String srNumber = ScenarioContext.getSR();

	    By newValueBy = By.xpath(
	            "//tr[td[@title='" + srNumber + "']]//td[@title='" + expectedValue + "']"
	    );

	    Assert.assertTrue(
	            Wait.waitForVisibility(newValueBy).isDisplayed(),
	            "Expected New Value not found: " + expectedValue
	    );
	}
	

}

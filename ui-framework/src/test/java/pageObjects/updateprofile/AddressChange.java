package pageObjects.updateprofile;

import org.openqa.selenium.By;

import base.BasePage;
import core.Action;
import core.Assertion;
import core.Wait;
import utils.LoggerUtils;
import utils.Utils;

public class AddressChange extends BasePage{
	/*
	 * ====================================================================
	 * 					LOCATORS
	 * =====================================================================
	 */
	
	private By typeOfChange =
	        By.xpath("//label[contains(text(),'Type of Change')]/following::select[1]");

	private By addressType =
	        By.xpath("//label[contains(text(),'Address Type')]/following::select[1]");

	private By addressLine1 =
	        By.xpath("//label[contains(text(),'New Address Line 1')]/following::input[1]");

	private By addressLine2 =
	        By.xpath("//label[contains(text(),'New Address Line 2')]/following::input[1]");

	private By landmark =
	        By.xpath("//label[contains(text(),'New Address Landmark')]/following::input[1]");

	private By state =
	        By.xpath("//label[contains(text(),'New Address State')]/following::input[1]");

	private By city =
	        By.xpath("//label[contains(text(),'New Address City')]/following::input[1]");

	private By pincode =
	        By.xpath("//label[contains(text(),'New Address Pin code')]/following::input[1]");

	private By country =
	        By.xpath("//label[contains(text(),'Country')]/following::input[1]");

	private By area =
	        By.xpath("//label[contains(text(),'Area')]/following::input[1]");

	private By poaType =
	        By.xpath("//label[contains(text(),'POA Type')]/following::select[1]");

	private By documentType =
	        By.xpath("//span[contains(@class,'attach-docs-doctype-chip-value')]");

	private By uploadFile =
	        By.xpath("//input[@type='file']");
	
	private By submitButton = By.xpath("//button[contains(text(),'Submit')]");
	
	private By successPopupMessage =
	        By.xpath("//p[contains(text(),'SR Submitted Successfully')]");

	private By successPopupOKButton =
	        By.xpath("//button[normalize-space()='OK']");
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	/*
	 * =====================================================================
	 * ACTIONS
	 * =====================================================================
	 */
	
	public void verifyAddressChangeScreen() {

	    Assertion .assertTrue(
	            Wait.waitForVisibility(typeOfChange).isDisplayed(),
	            "Type Of Change field not displayed");

	    Assertion.assertTrue(
	            Wait.waitForVisibility(addressType).isDisplayed(),
	            "Address Type field not displayed");

	    Assertion.assertTrue(
	            Wait.waitForVisibility(addressLine1).isDisplayed(),
	            "Address Line 1 field not displayed");

	    Assertion.assertTrue(
	            Wait.waitForVisibility(addressLine2).isDisplayed(),
	            "Address Line 2 field not displayed");

	    Assertion.assertTrue(
	            Wait.waitForVisibility(landmark).isDisplayed(),
	            "Landmark field not displayed");

	    Assertion.assertTrue(
	            Wait.waitForVisibility(pincode).isDisplayed(),
	            "Pincode field not displayed");

	    Assertion.assertTrue(
	            Wait.waitForVisibility(country).isDisplayed(),
	            "Country field not displayed");

	    Assertion.assertTrue(
	            Wait.waitForVisibility(poaType).isDisplayed(),
	            "POA Type field not displayed");

	    Assertion.assertEquals(
	            getText(documentType,"Document Type"),
	            "POA",
	            "Incorrect document type displayed");

	    Assertion.assertFalse(
	            Wait.waitForPresence(submitButton).isEnabled(),
	            "Submit button should be disabled initially");

	    LoggerUtils.info(
	            "Address Change screen validated successfully");
	}
	
	
	public void selectTypeOfChange(String value) {

	    Utils.waitAndSelectDropdownByText(
	            typeOfChange,
	            value);

	    LoggerUtils.info(
	            "Selected Type Of Change : " + value);
	}
	
	public void selectAddressType(String value) {

	    Utils.waitAndSelectDropdownByText(
	            addressType,
	            value);

	    LoggerUtils.info(
	            "Selected Address Type : " + value);
	}
	
	public void enterAddressLine1(String value) {

	    enterText(
	            addressLine1,
	            value,
	            "Address Line 1");
	}
	
	
	public void enterAddressLine2(String value) {

	    enterText(
	            addressLine2,
	            value,
	            "Address Line 2");
	}
	
	public void enterLandmark(String value) {

	    enterText(
	            landmark,
	            value,
	            "Landmark");
	}
	
	
	public void enterPincode(String pin) {

	    enterText(
	            pincode,
	            pin,
	            "Pincode");

	    LoggerUtils.info(
	            "Entered Pincode : " + pin);
	}
	
	public void verifyStateAndCityAutoPopulated() {

	    String stateValue =
	            Wait.waitForVisibility(state)
	                    .getAttribute("value");

	    String cityValue =
	            Wait.waitForVisibility(city)
	                    .getAttribute("value");

	    Assertion.assertTrue(
	            stateValue.trim().isEmpty(),
	            "State not populated");

	    Assertion.assertTrue(
	            cityValue.trim().isEmpty(),
	            "City not populated");

	    LoggerUtils.info(
	            "State and City populated successfully");
	}
	
	public void verifyAddressChangeSRCreatedSuccessfully() {

	    String successMessage =
	            Wait.waitForVisibility(
	                    By.xpath("//p[contains(text(),'SR Submitted Successfully')]"))
	                    .getText();

	    Assertion.assertEquals(
	            successMessage,
	            "SR Submitted Successfully",
	            "Address Change SR creation failed");

	    LoggerUtils.info(
	            "Address Change SR created successfully");
	}
	
	/**
	 * Enter Country name.
	 */
	public void enterCountry(String value) {

	    enterText(
	            country,
	            value,
	            "Country");

	    LoggerUtils.info(
	            "Entered Country : " + value);
	}
	
	
	/**
	 * Enter Area/Locality.
	 */
	public void enterArea(String value) {

	    enterText(
	            area,
	            value,
	            "Area");

	    LoggerUtils.info(
	            "Entered Area : " + value);
	}
	
	/**
	 * Select POA Type.
	 * Supported Values: Y / N
	 */
	public void selectPOAType(String value) {

	    Utils.waitAndSelectDropdownByText(
	            poaType,
	            value);

	    LoggerUtils.info(
	            "Selected POA Type : " + value);
	}
	
	
	/**
	 * Upload Proof Of Address document.
	 */
	public void uploadPOADocument(String fileName) {

	    String filePath =
	            System.getProperty("user.dir")
	            + "/src/test/resources/testData/"
	            + fileName;

	    Wait.waitForPresence(uploadFile)
	            .sendKeys(filePath);

	    LoggerUtils.info(
	            "Uploaded POA document : " + filePath);
	}
	
	/**
	 * Verify Submit button is enabled after
	 * all mandatory fields are populated.
	 */
	public void verifySubmitButtonEnabled() {

	    Action.scrollByPixels(50, 0);

	    Assertion.assertTrue(
	            Wait.waitForPresence(submitButton)
	                    .isEnabled(),
	            "Submit button should be enabled");

	    LoggerUtils.info(
	            "Submit button enabled successfully");
	}

	
	/**
	 * Submit Address Change service request.
	 */
	public void submitAddressChangeRequest() {

	    click(
	            submitButton,
	            "Submit Button");

	    LoggerUtils.info(
	            "Address Change request submitted successfully");
	}
	
	
	
	
}

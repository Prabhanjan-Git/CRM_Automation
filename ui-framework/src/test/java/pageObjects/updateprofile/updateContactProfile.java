package pageObjects.updateprofile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.BasePage;
import core.Assertion;
import core.Wait;
import utils.LoggerUtils;

public class updateContactProfile extends BasePage {
	
	
	/*
	 * 
	 */
	private By customerVerificationPopup =
	        By.xpath("//div[@class='modal-content']");

	private By customerVerificationTitle =
	        By.xpath("//div[contains(@class,'modal-title') and text()='Customer Verification']");

	private By alternateMobileField =
	        By.xpath("//input[@placeholder='Alternate Mobile Number']");

	private By alternateEmailField =
	        By.xpath("//input[@placeholder='Alternate Email ID']");

	private By sendOtpButton =
	        By.xpath("//button[contains(@class,'otp-primary-btn')]");

	private By cancelButton =
	        By.xpath("//button[contains(@class,'otp-cancel-btn')]");

	private By otpDescription =
	        By.xpath("//p[contains(@class,'otp-description')]");
	
	
	
	
	/*
	 * 
	 */
	
	public void verifyCustomerVerificationOTPScreen() {

	    Assertion.assertTrue(
	            Wait.waitForVisibility(customerVerificationTitle)
	                    .isDisplayed(),
	            "Customer Verification popup not displayed");

	    Assertion.assertTrue(
	            Wait.waitForVisibility(alternateMobileField)
	                    .isDisplayed(),
	            "Alternate Mobile Number field not displayed");

	    Assertion.assertTrue(
	            Wait.waitForVisibility(alternateEmailField)
	                    .isDisplayed(),
	            "Alternate Email field not displayed");

	    Assertion.assertTrue(
	            Wait.waitForVisibility(cancelButton)
	                    .isDisplayed(),
	            "Cancel button not displayed");

	    WebElement sendOtp =
	            Wait.waitForPresence(sendOtpButton);

	    Assertion.assertFalse(
	            sendOtp.isEnabled(),
	            "Send OTP button should be disabled initially");

	    String description =
	            Wait.waitForVisibility(otpDescription)
	                    .getText()
	                    .trim();

	    Assertion.assertEquals(
	            description,
	            "Enter Alternate Mobile Number, Alternate Email ID, or both to receive OTP.",
	            "OTP popup description mismatch");

	    LoggerUtils.info(
	            "Customer Verification OTP popup validated successfully");
	}

}

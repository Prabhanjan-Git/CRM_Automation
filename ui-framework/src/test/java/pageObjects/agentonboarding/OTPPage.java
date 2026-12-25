package pageObjects.agentonboarding;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.BasePage;
import base.DriverFactory;
import core.Wait;
import db.PostPaidCrmDAO;import io.cucumber.java.en.Then;
import model.RuntimeUser;
import utils.LoggerUtils;

public class OTPPage extends BasePage {

    /*
     * =============================================================================
     * 								LOCATORS
     * =============================================================================

     */

    By otpDigit1 = By.name("otpDigit1");
    By otpDigit2 = By.name("otpDigit2");
    By otpDigit3 = By.name("otpDigit3");
    By otpDigit4 = By.name("otpDigit4");
    By otpDigit5 = By.name("otpDigit5");
    By otpDigit6 = By.name("otpDigit6");
    By otpVisibilityBtn = By.xpath("//button[@aria-label='Show OTP' or @aria-label='Hide OTP']");
    By verifyBtn = By.xpath("//button[@type='submit' and normalize-space()='Verify']");
    By resendOtpBtn = By.xpath("//button[@type='button' and normalize-space()='Resend OTP']");
    By loginBtn = By.xpath("//button[@type='button' and normalize-space()='Login']");
    By otpExpiredMsg = By.xpath("//*[normalize-space()='OTP expired']");
    By attemptsCounter = By.xpath("//*[contains(text(),'Attempts:')]");
    By accountLockNote = By.xpath("//*[contains(text(),'Your account *ill be locked')]");
    private By otpTimer = By.xpath("//*[contains(text(),':')]");
    private By otpSentMsg = By.xpath("//*[contains(text(),'OTP sent') or contains(text(),'successfully')]");
    private By invalidOtpMsg = By.xpath("//*[contains(text(),'Invalid OTP')]");
    private By toManyOtpErr = By.xpath("//*[contains(text(),'Too many attempts')]");
    private By disabledUserErr = By.xpath("//*[contains(text(),'Disable')]");



    // variables
    private String oldOtp;
    private String newOtp;

    /*
     * =============================================================================
     * ===================== LOCATORS
     * =============================================================================
     */

    public void enterOtp(String otp) {

    	List<WebElement> otpFields = DriverFactory.getDriver().findElements(By.cssSelector("input.otp-box"));



    	for (int i = 0; i < otp.length(); i++) {
    		otpFields.get(i).sendKeys(String.valueOf(otp.charAt(i)));
    	}
    }

    public void submitOTP() {
    	click(verifyBtn, "Verify");
    }

    public static String getOtpWithRetry(String username) {

    	int maxAttempts = 12; // 12 x 5 sec = 60 sec
    	int retryInterval = 5000;

    	for (int attempt = 1; attempt <= maxAttempts; attempt++) {

    		String otp = PostPaidCrmDAO.getOtpForUser(username);

    		if (otp != null && !otp.isEmpty()) {
    			LoggerUtils.info("OTP fetched from DB : " + otp);
    			return otp;
    		}

    		LoggerUtils.info("OTP not found. Retry " + attempt + "/" + maxAttempts);

    		try {
    			Thread.sleep(retryInterval);
    		} catch (InterruptedException e) {
    			Thread.currentThread().interrupt();
    		}
    	}

    	throw new RuntimeException("OTP not generated in DB within expected time");
    }

    public void fetchAndEnterOtp() {
    	String crm = getOtpWithRetry("CHANGE_ME");
    	enterOtp(crm);
    }

    public void otpMasked() {

    	List<WebElement> otpFields = DriverFactory.getDriver().findElements(By.cssSelector("input.otp-box"));

    	for (WebElement field : otpFields) {
    		Assert.assertEquals(field.getAttribute("type"), "password", "OTP field should be masked");
    	}
    }

    public void toggleEyeIcon() {

    	List<WebElement> otpFields = DriverFactory.getDriver().findElements(By.cssSelector("input.otp-box"));

    	click(otpVisibilityBtn, "Password Toggle");

    	for (WebElement field : otpFields) {
    		Assert.assertEquals(field.getAttribute("type"), "text", "OTP field should be visible");
    	}
    }

    public void otpBtnDisabledEnabled() {
    	Assert.assertFalse(DriverFactory.getDriver().findElement(resendOtpBtn).isEnabled(),
    			"Resend OTP button should be disabled");

    	// Wait for timer completion

    	new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(120))
    			.until(ExpectedConditions.elementToBeClickable(resendOtpBtn));

    	Assert.assertTrue(DriverFactory.getDriver().findElement(resendOtpBtn).isEnabled(),
    			"Resend OTP button should be enabled");
    }

    public void checkMaskedUnMaskedOTP() {
    	otpMasked();
    	toggleEyeIcon();

    }

    /*
     * =============================================================================
     * ======== OTP Resend functionality
     * =============================================================================
     * =========
     */
    public void verifyTimerStarted() {

//		oldOtp = getOtpWithRetry("CHANGE_ME");
    	enterOtp(oldOtp);

        WebElement timer =
                Wait.waitForVisibility(otpTimer);

        Assert.assertNotNull(timer,
                "Timer is not displayed");

        String timerValue = timer.getText();

        LoggerUtils.info("Timer Started : " + timerValue);

        Assert.assertFalse(
                timerValue.trim().isEmpty(),
                "Timer value should not be empty");
    }


    public void verifyTimerVisible() {

        Assert.assertTrue(
                Wait.waitForVisibility(otpTimer).isDisplayed(),
                "OTP timer is not visible");
    }

    public void verifyResendOtpDisabled() {

        WebElement resendButton =
                Wait.waitForPresence(resendOtpBtn);

        Assert.assertFalse(
                resendButton.isEnabled(),
                "Resend OTP button should be disabled");
    }

    public void verifyBtnOtpDisabled() {

        WebElement resendButton =
                Wait.waitForPresence(verifyBtn);

        Assert.assertFalse(
                resendButton.isEnabled(),
                "Verify OTP button should be disabled");
    }

    public void waitForOtpExpiry() {

        LoggerUtils.info("Waiting for OTP expiry");

        Wait.waitForVisibility(
                otpExpiredMsg,
                120);

        LoggerUtils.info("OTP expired");
    }

    public void verifyOtpExpiredMessage() {

        Assert.assertTrue(
                Wait.waitForVisibility(otpExpiredMsg)
                        .isDisplayed(),
                "OTP Expired message not displayed");
    }

    public void verifyResendOtpEnabled() {

        Wait.waitForClickability(resendOtpBtn);

        Assert.assertTrue(
                DriverFactory.getDriver()
                        .findElement(resendOtpBtn)
                        .isEnabled(),
                "Resend OTP button should be enabled");
    }

    public void clickResendOtp() {

        click(resendOtpBtn, "Resend OTP");

        LoggerUtils.info("Clicked Resend OTP");
    }

    public void verifyNewOtpGenerated() {

        Wait.hardWait(2000);

        newOtp = getOtpWithRetry("CHANGE_ME");

        Assert.assertNotNull(newOtp);

        Assert.assertNotEquals(
                newOtp,
                oldOtp,
                "New OTP was not generated");

        LoggerUtils.info(
                "New OTP Generated : " + newOtp);
    }

    public void verifyTimerRestarted() {

        String restartedTimer =
                Wait.waitForVisibility(otpTimer).getText();

        LoggerUtils.info(
                "Restarted Timer : "
                        + restartedTimer);

        Assert.assertNotEquals(
                restartedTimer,
                "00:00",
                "Timer did not restart");
    }

    public void verifyOtpSentConfirmation() {

        Assert.assertTrue(
                Wait.waitForVisibility(otpSentMsg)
                        .isDisplayed(),
                "OTP confirmation message not displayed");
    }

    public void ReEnterOtp() {
    	LoggerUtils.info("User Re-enter OTP");
    	enterOtp(newOtp);
    }


    public void enterInvalidOtp() {

        enterOtp("111111");
    }

    public void verifyInvalidOtpError() {

        Assert.assertTrue(
                Wait.waitForVisibility(invalidOtpMsg)
                        .isDisplayed(),
                "Invalid OTP message is not displayed");
    }

    public void verifytoManyOtpError() {

        Assert.assertTrue(
                Wait.waitForVisibility(toManyOtpErr)
                        .isDisplayed(),
                "To Many OTP Error is not displayed");
    }

    public void disabledtUserError() {

        Assert.assertTrue(
                Wait.waitForVisibility(disabledUserErr)
                        .isDisplayed(),
                "Disabled is not displayed");
    }



    public void fetchAndEnterOtpForUser() {
    	String crm = getOtpWithRetry(RuntimeUser.getUsername().toLowerCase());
    	enterOtp(crm);

    }



}

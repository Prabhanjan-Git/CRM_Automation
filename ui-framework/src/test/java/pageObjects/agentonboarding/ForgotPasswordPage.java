package pageObjects.agentonboarding;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import base.BasePage;
import core.Wait;
import db.PostPaidCrmDAO;
import utils.LoggerUtils;
import utils.PasswordUtils;
import utils.ScenarioContext;

public class ForgotPasswordPage extends BasePage {

	/*
	 * Locators
	 */

	private By userIdTxt = By.id("fpUserNameSearch");

	private By searchBtn = By.xpath("//button[normalize-space()='Search']");

	private By forgotPasswordTitle = By.xpath("//h4[normalize-space()='Forgot Password']");

	private By securityQuestionPage = By.xpath("//h5[contains(text(),'Verify using security question')]");

	private By answerTxt = By.id("answer");

	private By resetPasswordBtn = By.xpath("//button[normalize-space()='Reset Password']");

	private By successMsg = By.xpath("//*[contains(text(),'Password reset') " + "or contains(text(),'successfully')]");

	private By loginTitle = By.xpath("//h5[normalize-space()='Mobility Postpaid CRM']");

//	private By invalidCredentialsMsg = By.xpath("//*[contains(text(),'Invalid Credentials')]");
	By invalidCredentialsMsg = By.xpath("//*[contains(text(),'Invalid Credentials') or contains(text(),'Temporary password')]");

	private By forgotPasswordBtn = By.cssSelector(".forgot-passwd-link");
	private By newPassword = By.xpath("//input[@id='password-new']");
    private By confirmPassword = By.xpath("//input[@id='password-confirm']");
    private By updateBtn = By.xpath("//input[@type='submit' and @value='Update']");
    
	By invalidUsernameMsg = By.xpath("//*[contains(text(),'Please Enter valid username.')]");
	private By passwordValidationError =
	        By.cssSelector("div.alert.alert-danger");
	
	private By guidelineSection =
	        By.cssSelector(".password-guidelines");

	private By lengthRule =
	        By.id("rule-length");

	private By upperRule =
	        By.id("rule-upper");

	private By lowerRule =
	        By.id("rule-lower");

	private By numberRule =
	        By.id("rule-number");

	private By specialRule =
	        By.id("rule-special");


    
    /*
     * ========================================================================
     * 				Variables
     * =======================================================================
     */
    String newPasswordTempString; 
    
    
	/*
	 * Actions
	 */

    
    public void resetPassword() {
		String password = PasswordUtils.generateValidPassword("", "", "");
		enterText(newPassword, password, "New Password");
		enterKey(confirmPassword, password, "Confirm Password");
		newPasswordTempString = password;
//		clickLogin();
		click(updateBtn, "Update");
	}
    
    
	public void verifyInvalidCredentialsMessage() {

		Assert.assertTrue(Wait.waitForVisibility(invalidCredentialsMsg).isDisplayed(),
				"Invalid Credentials message is not displayed");

		LoggerUtils.info("Invalid Credentials message displayed");
	}

	public void clickForgotPassword(){

		click(forgotPasswordBtn, "Forgot Password");
	}

	public void verifyForgotPasswordPageDisplayed() {

		Assert.assertTrue(Wait.waitForVisibility(forgotPasswordTitle).isDisplayed(),
				"Forgot Password page is not displayed");
	}

	public void verifyUserIdFieldDisplayed() {

		Assert.assertTrue(Wait.waitForVisibility(userIdTxt).isDisplayed(), "User ID field is not displayed");
	}

	public void verifySearchButtonDisabled() {

		Assert.assertFalse(Wait.waitForPresence(searchBtn).isEnabled(), "Search button should be disabled");
	}

	public void enterUserId(String userId) {

		enterText(userIdTxt, userId, "User ID");
	}

	public void clickSearch() {

		click(searchBtn, "Search");
	}

	public void verifySecurityQuestionPageDisplayed() {

		Assert.assertTrue(Wait.waitForVisibility(securityQuestionPage).isDisplayed(),
				"Security Question page is not displayed");
	}

	public void enterAnswer(String answer) {

		enterText(answerTxt, answer, "Security Answer");
	}

	public void clickResetPassword() {

		click(resetPasswordBtn, "Reset Password");
	}

	public void answerSecurityQuestion1() {
		LoggerUtils.info("Entering Security question 1 ans");
		enterAnswer("crm");
//		clickResetPassword();
	}

	public void answerSecurityQuestion2() {
		
		Wait.hardWait(3000);
		LoggerUtils.info("Entering Security question 1 ans");
		enterAnswer("crm");
//		clickResetPassword();
	}

	public void verifyPasswordResetRequestCreated() {

		LoggerUtils.info("Password reset request created successfully");

		Assert.assertTrue(Wait.isElementPresent(successMsg), "Password reset request was not created");
	}

	public void verifyPasswordResetSuccessMessage() {

		Assert.assertTrue(Wait.waitForVisibility(successMsg).isDisplayed(),
				"Password reset success message not displayed");
	}

	public void verifyRedirectedToLoginPage() {

		Assert.assertTrue(Wait.waitForVisibility(loginTitle).isDisplayed(), "User is not redirected to Login page");
	}
	
	public void loginWithNewPassword(String username) {
		LoginPage loginPage = new LoginPage();
		loginPage.LoginWithTempPassword(username, newPasswordTempString);
	}


	public void userEnterKBA() {
		LoginPage loginPage = new LoginPage();
		loginPage.enterSecurityAnswer("crm");
		loginPage.clickSubmit();
		
	}
	
	public Boolean isInvalidUsernameMsgDisplayed() {
		return Wait.waitForVisibility(invalidUsernameMsg).isDisplayed();
	}


	public void enterInvalidPassword(String type) {

	    PasswordUtils.InvalidPasswordType invalidType =
	            PasswordUtils.fromString(type);

	    String password =
	            PasswordUtils.generateInvalidPassword(
	                    invalidType,
	                    ScenarioContext.getUsername());

	    LoggerUtils.info(
	            "Generated invalid password : " + password);

	    WebElement passwordField =
	            Wait.waitForVisibility(newPassword);

	    passwordField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
	    passwordField.sendKeys(Keys.DELETE);

	    passwordField.sendKeys(password);

	    LoggerUtils.info(
	            "Invalid password entered successfully");
	}

	
	public void enterPassword(String password) {
		enterText(newPassword, password, "New Password");
		enterKey(confirmPassword, password, "Confirm Password");
//		clickLogin();
		click(updateBtn, "Update");
		
		

	}
	
	
	public void verifyPasswordGuidelinesDisplayed() {

	    Assert.assertTrue(
	            Wait.waitForVisibility(guidelineSection).isDisplayed(),
	            "Password Guidelines section is not displayed");

	    Assert.assertEquals(
	            Wait.waitForVisibility(lengthRule).getText().trim(),
	            "At least 12 characters");

	    Assert.assertEquals(
	            Wait.waitForVisibility(upperRule).getText().trim(),
	            "At least 1 uppercase letter");

	    Assert.assertEquals(
	            Wait.waitForVisibility(lowerRule).getText().trim(),
	            "At least 1 lowercase letter");

	    Assert.assertEquals(
	            Wait.waitForVisibility(numberRule).getText().trim(),
	            "At least 1 number");

	    Assert.assertEquals(
	            Wait.waitForVisibility(specialRule).getText().trim(),
	            "At least 1 special character (@, #, $, !)");

	    LoggerUtils.info("Password Guidelines displayed successfully");
	}
	
	public void verifyPasswordValidation(String validationType) {

	    By locator;

	    switch (validationType) {

	        case "NO_UPPER":
	            locator = By.id("rule-upper");
	            break;

	        case "NO_LOWER":
	            locator = By.id("rule-lower");
	            break;

	        case "NO_NUMBER":
	            locator = By.id("rule-number");
	            break;

	        case "NO_SPECIAL":
	            locator = By.id("rule-special");
	            break;

	        case "TOO_SHORT":
	            locator = By.id("rule-length");
	            break;

	        default:
	            return;
	    }

	    WebElement rule =
	            Wait.waitForVisibility(locator);

	    Assert.assertTrue(
	            rule.getAttribute("class")
	                    .contains("invalid"),
	            "Validation rule is not marked invalid");
	}


	public void enterValidPasswordOfType(String type) {
		 PasswordUtils.InvalidPasswordType invalidType =
		            PasswordUtils.fromString(type);

		    String password =
		            PasswordUtils.generateInvalidPassword(
		                    invalidType,
		                    ScenarioContext.getUsername());

		    LoggerUtils.info(
		            "Generated invalid password : " + password);
		    
		    enterPassword(password);
		
	}
	
	public void verifyPasswordValidationError(
	      ) {

	    WebElement errorMessage =
	            Wait.waitForVisibility(passwordValidationError);

	    Assert.assertTrue(
	            errorMessage.isDisplayed(),
	            "Password validation error message is not displayed");

//	    Assert.assertEquals(
//	            errorMessage.getText().trim(),
//	            expectedMessage,
//	            "Incorrect validation message displayed");

//	    LoggerUtils.info(
//	            "Password validation message verified successfully : "
//	                    + expectedMessage);
	}


}

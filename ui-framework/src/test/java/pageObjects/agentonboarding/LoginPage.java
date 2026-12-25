package pageObjects.agentonboarding;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.Keys;

import base.BasePage;
import base.DriverFactory;
import core.Action;
import core.Assertion;
import core.LoggerUtils;
import core.Wait;
import groovyjarjarantlr4.v4.parse.ANTLRParser.finallyClause_return;
import utils.PasswordUtils;
import utils.Utils;

import org.openqa.selenium.JavascriptExecutor;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {

	// =====================================================================================================
	// Locators
	// ======================================================================================================
	private final By txtUsername = By.xpath("//input[@placeholder='Enter User ID']");

	private final By txtPassword = By.xpath("//input[@placeholder='Enter Password']");

	private final By txtAnswer = By.xpath("//input[@id='answer' and @placeholder='Enter your answer']");

	String newPasswordTempString;

	private final By loginErrorMessage = By.xpath("//div[contains(@class,'alert-danger')]");

	private final By securityQuestion = By.xpath("//*[contains(normalize-space(.),'Security Question')"
			+ " or contains(normalize-space(.),'security question')]");

	private final By securityAnswerError = By.xpath(
		    "//*[contains(normalize-space(), 'Incorrect answer') or contains(normalize-space(), 'Too many attempts')]"
		);
	private final By vilUserRadio = By.xpath("//input[@type='radio' and @value='VIL']");

	private final By nonVilUserRadio = By.xpath("//input[@type='radio' and @value='NonVIL']");

	private final By securityQuestionInput = By.xpath("//input[@placeholder='Security Question' and @readonly]");

	private final By homePageSearchInput = By
			.xpath("//div[contains(@class,'topbar-search')]" + "//input[@id='searchNumber']");
	private final By userIdRequiredMessage = By
			.xpath("//input[@placeholder='Enter User ID']" + "/following::*[contains(@class,'error')"
					+ " or contains(@class,'invalid')" + " or contains(@class,'text-danger')][1]");

	private final By passwordRequiredMessage = By.xpath("//input[@placeholder='Enter Password']"
			+ "/ancestor::div[contains(@class,'mb-3')][1]" + "//*[contains(@class,'error')"
			+ " or contains(@class,'invalid')" + " or contains(@class,'text-danger')]");

	private final By visibleLoginValidationMessages = By.xpath("//form//*[contains(@class,'error')"
			+ " or contains(@class,'invalid')" + " or contains(@class,'text-danger')]");
	private final By technicalErrorDetails = By.xpath("//*[contains(normalize-space(.),'NullPointerException')"
			+ " or contains(normalize-space(.),'SQLException')" + " or contains(normalize-space(.),'Stack trace')"
			+ " or contains(normalize-space(.),'Internal Server Error')"
			+ " or contains(normalize-space(.),'Unhandled exception')"
			+ " or contains(normalize-space(.),'java.lang.')]");
	private final By securityAnswerAttemptCounter =
	        By.cssSelector("div.sf-attempts");
	// For the limit message, use an initial locator based on expected visible
	// wording: Once you get the exact limit-message HTML, replace this with a
	// specific locator.
	private final By securityAttemptLimitMessage = By.xpath("//*[self::div or self::p or self::span]"
			+ "[contains(translate(normalize-space(.)," + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ',"
			+ "'abcdefghijklmnopqrstuvwxyz'),'maximum attempt')" + " or contains(translate(normalize-space(.),"
			+ "'ABCDEFGHIJKLMNOPQRSTUVWXYZ'," + "'abcdefghijklmnopqrstuvwxyz'),'attempt limit')"
			+ " or contains(translate(normalize-space(.)," + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ',"
			+ "'abcdefghijklmnopqrstuvwxyz'),'account locked')" + " or contains(translate(normalize-space(.),"
			+ "'ABCDEFGHIJKLMNOPQRSTUVWXYZ'," + "'abcdefghijklmnopqrstuvwxyz'),'too many incorrect attempts')]");

	/*
	 * First login screen Submit button.
	 */
	private final By loginSubmitButton = By.xpath("//form[.//input[@placeholder='Enter User ID']"
			+ " and .//input[@placeholder='Enter Password']]" + "//button[@type='submit'"
			+ " and contains(@class,'btn-submit-sf')" + " and normalize-space()='Submit']");

	/*
	 * Second Factor Verification Submit button.
	 *
	 * Important: Its type is "button", not "submit".
	 */
	private final By securityAnswerSubmitButton = By
			.xpath("//h4[normalize-space()='Second Factor Verification']" + "/following::button[@type='submit'"
					+ " and contains(@class,'btn-submit-sf')" + " and normalize-space()='Submit'][1]");

	private final By securityAnswerCancelButton = By.xpath("//div[contains(@class,'sf-card')]"
			+ "[.//h4[normalize-space()='Second Factor Verification']]" + "//form[.//input[@id='answer']]"
			+ "//div[contains(@class,'sf-actions-row')]" + "//button[" + "@type='submit'"
			+ " and contains(@class,'btn-submit-sf')" + " and normalize-space()='Cancel'" + "]");

	/*
	 * -----------------------------------------------------------------------------
	 * ------------------------ RESET PASSWORD
	 * -----------------------------------------------------------------------------
	 * -----------------------
	 */

	private By newPassword = By.xpath("//input[@id='password-new']");
	private By confirmPassword = By.xpath("//input[@id='password-confirm']");
	private By updateBtn = By.xpath("//input[@type='submit' and @value='Update']");

	private String password = "CHANGE_ME";

	private By securityQuestionDropdown1 = By.xpath("//select[@id='sq-q1']");
	private By securityQuestionDropdown2 = By.xpath("//select[@id='sq-q2']");
	private By securityQuestionDropdown3 = By.xpath("//select[@id='sq-q3']");
	private final By securityAnswerTextbox = By.xpath("//input[@placeholder='Your Answer']");
	private final By nextButton = By.xpath("//button[contains(text(),'Next')]");

	// ===================================================================================================
	// Actions
	// ====================================================================================================

	private void setSecurityAnswerUsingJavaScript(String answer) {

		WebElement answerField = DriverFactory.getDriver().findElement(txtAnswer);

		JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getDriver();

		js.executeScript("const input = arguments[0];" + "const value = arguments[1];"
				+ "const setter = Object.getOwnPropertyDescriptor(" + "HTMLInputElement.prototype, 'value').set;"
				+ "setter.call(input, value);" + "input.dispatchEvent(new Event('input', {bubbles: true}));"
				+ "input.dispatchEvent(new Event('change', {bubbles: true}));", answerField, answer);

		LoggerUtils.info("Security answer input events dispatched");
	}

	private boolean waitForAnswerValue(String expectedAnswer, Duration timeout) {

		try {
			WebDriverWait shortWait = new WebDriverWait(DriverFactory.getDriver(), timeout);

			return shortWait.until(driver -> {

				String currentValue = driver.findElement(txtAnswer).getAttribute("value");

				return expectedAnswer.equals(currentValue);
			});

		} catch (Exception e) {
			return false;
		}
	}

	public void enterUsername(String username) {

		enterText(txtUsername, username, "User Name");
	}

	public void enterPassword(String password) {

		enterText(txtPassword, password, "Password");
	}

	public void clickLogin() {
		LoggerUtils.info("Waiting for Login Submit button");

		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(20));

		WebElement loginButton = wait.until(driver -> {
			List<WebElement> buttons = driver.findElements(loginSubmitButton);

			LoggerUtils.info("Matching Login Submit buttons found: " + buttons.size());

			for (WebElement button : buttons) {
				try {
					String disabled = button.getAttribute("disabled");

					String ariaDisabled = button.getAttribute("aria-disabled");

					boolean usable = button.isDisplayed() && button.isEnabled() && disabled == null
							&& !"true".equalsIgnoreCase(ariaDisabled);

					LoggerUtils.info("Login Submit button state" + " | Text: " + button.getText() + " | Displayed: "
							+ button.isDisplayed() + " | Enabled: " + button.isEnabled() + " | Disabled: " + disabled
							+ " | Aria-disabled: " + ariaDisabled + " | Usable: " + usable);

					if (usable) {
						return button;
					}
				} catch (StaleElementReferenceException exception) {
					/*
					 * React may replace the button. WebDriverWait will locate it again.
					 */
				}
			}

			return null;
		});

		try {
			loginButton.click();

			LoggerUtils.info("Login Submit button clicked using Selenium");
		} catch (Exception normalClickError) {
			LoggerUtils.info("Normal Login Submit click failed. " + "Trying JavaScript click.");

			loginButton = wait.until(ExpectedConditions.elementToBeClickable(loginSubmitButton));

			((JavascriptExecutor) DriverFactory.getDriver()).executeScript("arguments[0].click();", loginButton);

			LoggerUtils.info("Login Submit button clicked " + "using JavaScript");
		}
//
//	    /*
//	     * The next expected screen is the
//	     * Security Question page.
//	     */
//	    wait.until(
//	            ExpectedConditions.visibilityOfElementLocated(
//	                    txtAnswer
//	            )
//	    );
//
//	    LoggerUtils.info(
//	            "Security Question page displayed "
//	                    + "after Login submission"
//	    );
	}

	public void loginAndSubmit(String user, String password) {
		login(user, password);
		clickLogin();
	}

	public void enterSecurityAnswer(String answer) {

		LoggerUtils.info("Entering security answer");

		if (answer == null || answer.isBlank()) {
			throw new IllegalArgumentException("Security answer cannot be null or blank");
		}

		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(20));

		WebElement answerField = wait.until(ExpectedConditions.elementToBeClickable(txtAnswer));

		/*
		 * Clear the field using keyboard actions because clear() may not update
		 * controlled form state correctly.
		 */
		answerField.click();
		answerField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		answerField.sendKeys(Keys.BACK_SPACE);
		answerField.sendKeys(answer);

		boolean enteredNormally = waitForAnswerValue(answer, Duration.ofSeconds(3));

		/*
		 * Fallback for a JavaScript-controlled input. Use only if normal sendKeys did
		 * not update the field.
		 */
		if (!enteredNormally) {

			LoggerUtils.info("Normal security answer entry did not persist. " + "Using input-event fallback.");

			setSecurityAnswerUsingJavaScript(answer);
		}

		/*
		 * Verify the answer has actually remained in the textbox.
		 */
		wait.until(driver -> {

			WebElement refreshedField = driver.findElement(txtAnswer);

			String currentValue = refreshedField.getAttribute("value");

			boolean populated = answer.equals(currentValue);

			LoggerUtils.info("Security answer field populated status: " + populated + " | Expected length: "
					+ answer.length() + " | Current length: " + (currentValue == null ? 0 : currentValue.length()));

			return populated;
		});

		LoggerUtils.info("Security answer entered and verified successfully");
	}

	public void clickSubmit() {

		LoggerUtils.info("Submitting Security Answer using Enter key");

		WebDriver driver = DriverFactory.getDriver();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement answerField = wait.until(ExpectedConditions.elementToBeClickable(txtAnswer));

		/*
		 * Temporary workaround: Clicking the visible Submit button currently behaves
		 * like Cancel, while pressing Enter submits correctly.
		 */
		answerField.click();
		answerField.sendKeys(Keys.ENTER);

		LoggerUtils.info("Enter key pressed in Security Answer field");

	}

	/*
	 * -----------------------------------------------------------------------------
	 * ----------------------------- Login Validation
	 * -----------------------------------------------------------------------------
	 * -----------------------------
	 */

	public boolean isLoginPageDisplayed() {

		WebElement username = Wait.waitForVisibility(txtUsername);

		WebElement password = Wait.waitForVisibility(txtPassword);

		return username != null && username.isDisplayed() && password != null && password.isDisplayed();
	}

	public void verifyLoginErrorMessage(String expectedMessage) {

		WebElement errorElement = Wait.waitForVisibility(loginErrorMessage);

		// Level 1 Assertion - Error message displayed
		Assertion.assertTrue(errorElement.isDisplayed(), "Login error message is not displayed");

		String actualMessage = errorElement.getText().trim();

		LoggerUtils.info("Actual Error Message : " + actualMessage);

		// Level 2 Assertion - Correct error message displayed
		Assertion.assertEquals(actualMessage, expectedMessage, "Incorrect login error message displayed");
	}

	public boolean isSecurityQuestionPageDisplayed() {

		WebElement answerField = Wait.waitForVisibility(txtAnswer);

		return answerField != null && answerField.isDisplayed();
	}

	public boolean isSecurityAnswerErrorDisplayed() {

		WebElement error = Wait.waitForVisibility(securityAnswerError);

		if (error == null) {
			return false;
		}

		LoggerUtils.info("Security answer error message: " + error.getText().trim());

		return error.isDisplayed();
	}

	public void login(String user, String password) {

		LoggerUtils.info("Entering login credentials");

		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(20));

		WebElement usernameInput = wait.until(ExpectedConditions.elementToBeClickable(txtUsername));

		usernameInput.click();
		usernameInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		usernameInput.sendKeys(Keys.BACK_SPACE);
		usernameInput.sendKeys(user);
		usernameInput.sendKeys(Keys.TAB);

		WebElement passwordInput = wait.until(ExpectedConditions.elementToBeClickable(txtPassword));

		passwordInput.click();
		passwordInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		passwordInput.sendKeys(Keys.BACK_SPACE);
		passwordInput.sendKeys(password);
		// passwordInput.sendKeys(Keys.TAB);

		wait.until(driver -> {

			String actualUsername = driver.findElement(txtUsername).getAttribute("value");

			String actualPassword = driver.findElement(txtPassword).getAttribute("value");

			boolean usernameEntered = user.equals(actualUsername);

			boolean passwordEntered = password.equals(actualPassword);

			LoggerUtils.info("Credential status" + " | Username populated: " + usernameEntered
					+ " | Password populated: " + passwordEntered);

			return usernameEntered && passwordEntered;
		});

		LoggerUtils.info("Login credentials entered and verified");
	}

//    public void clickOAuth_URL() {
//    	Wait.waitForVisibility(oAuthURL).click();
//    }

	public boolean isSecurityQuestionDisplayed() {

		try {
			LoggerUtils.info("Validating security question contains a value");

			WebElement question = Wait.waitForVisibility(securityQuestionInput);

			String questionValue = question.getAttribute("value");

			if (questionValue == null || questionValue.isBlank()) {
				questionValue = question.getAttribute("title");
			}

			boolean valid = question.isDisplayed() && questionValue != null && !questionValue.isBlank()
					&& !questionValue.equalsIgnoreCase("Security Question");

			LoggerUtils.info("Security question value available: " + valid);

			return valid;

		} catch (Exception e) {

			LoggerUtils.error("Security question validation failed: " + e.getMessage());

			return false;
		}
	}

	public boolean isCrmHomePageDisplayed() {

		try {
			LoggerUtils.info("Waiting for CRM home page after successful login");

			WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(30));

			WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(homePageSearchInput));

			LoggerUtils.info("CRM home page displayed successfully");

			return searchInput.isDisplayed();

		} catch (Exception e) {

			LoggerUtils.error("CRM home page was not displayed: " + e.getMessage());

			return false;
		}
	}

	public void selectUserType(String userType) {

		LoggerUtils.info("Selecting login user type: " + userType);

		By userTypeLocator;

		if ("NonVIL".equalsIgnoreCase(userType) || "Non VIL".equalsIgnoreCase(userType)) {

			userTypeLocator = nonVilUserRadio;

		} else if ("VIL".equalsIgnoreCase(userType)) {

			userTypeLocator = vilUserRadio;

		} else {

			throw new IllegalArgumentException("Unsupported login user type: " + userType);
		}

		WebElement radio = Wait.waitForVisibility(userTypeLocator);

		if (!radio.isSelected()) {
			radio.click();
		}

		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10));

		wait.until(driver -> driver.findElement(userTypeLocator).isSelected());

		LoggerUtils.info("Login user type selected successfully: " + userType);
	}

	public void enterActiveUserCredentials(String username, String password) {

		LoggerUtils.info("Entering active-user credentials");

		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(20));

		WebElement usernameInput = wait.until(ExpectedConditions.elementToBeClickable(txtUsername));

		usernameInput.click();
		usernameInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		usernameInput.sendKeys(Keys.BACK_SPACE);
		usernameInput.sendKeys(username);
		usernameInput.sendKeys(Keys.TAB);

		WebElement passwordInput = wait.until(ExpectedConditions.elementToBeClickable(txtPassword));

		passwordInput.click();
		passwordInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		passwordInput.sendKeys(Keys.BACK_SPACE);
		passwordInput.sendKeys(password);
		passwordInput.sendKeys(Keys.TAB);

		wait.until(driver -> {

			String actualUsername = driver.findElement(txtUsername).getAttribute("value");

			String actualPassword = driver.findElement(txtPassword).getAttribute("value");

			boolean usernameEntered = username.equals(actualUsername);

			boolean passwordEntered = password.equals(actualPassword);

			LoggerUtils.info("Credential field status" + " | User ID populated: " + usernameEntered
					+ " | Password populated: " + passwordEntered);

			return usernameEntered && passwordEntered;
		});

		LoggerUtils.info("Active-user credentials entered and verified");
	}

	public void submitActiveUserLogin() {

		LoggerUtils.info("Waiting for Login button to become enabled");

		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(20));

		WebElement loginButton = wait.until(driver -> {

			WebElement button = driver.findElement(loginSubmitButton);

			String disabled = button.getAttribute("disabled");

			LoggerUtils.info("Login button state" + " | Displayed: " + button.isDisplayed() + " | Enabled: "
					+ button.isEnabled() + " | Disabled attribute: " + disabled);

			if (button.isDisplayed() && button.isEnabled() && disabled == null) {

				return button;
			}

			return null;
		});

		loginButton.click();

		LoggerUtils.info("Enabled Login button clicked successfully");

		wait.until(ExpectedConditions.visibilityOfElementLocated(txtAnswer));

		LoggerUtils.info("Security-question answer field displayed after Login");
	}

	public boolean isSecurityQuestionReadOnly() {

		try {
			LoggerUtils.info("Validating Security Question field is read-only");

			WebElement questionField = Wait.waitForVisibility(securityQuestionInput);

			String readonlyAttribute = questionField.getAttribute("readonly");

			boolean readOnly = questionField.isDisplayed() && readonlyAttribute != null;

			LoggerUtils.info("Security Question field state" + " | Displayed: " + questionField.isDisplayed()
					+ " | Readonly attribute: " + readonlyAttribute + " | Read-only result: " + readOnly);

			return readOnly;

		} catch (Exception e) {

			LoggerUtils.error("Security Question read-only validation failed: " + e.getMessage());

			return false;
		}
	}

	public boolean isSecurityAnswerFieldBlank() {

		try {
			LoggerUtils.info("Validating Security Answer field is blank");

			WebElement answerField = Wait.waitForVisibility(txtAnswer);

			String currentValue = answerField.getAttribute("value");

			boolean blank = answerField.isDisplayed() && (currentValue == null || currentValue.isBlank());

			LoggerUtils.info("Security Answer field state" + " | Displayed: " + answerField.isDisplayed()
					+ " | Current value length: " + (currentValue == null ? 0 : currentValue.length())
					+ " | Blank result: " + blank);

			return blank;

		} catch (Exception e) {

			LoggerUtils.error("Security Answer blank validation failed: " + e.getMessage());

			return false;
		}
	}

	public boolean isSecurityAnswerSubmitButtonDisabled() {
		try {
			WebElement submitButton = Wait.waitForVisibility(securityAnswerSubmitButton);

			return submitButton.isDisplayed() && !submitButton.isEnabled();

		} catch (Exception e) {
			LoggerUtils.error("Security Answer Submit disabled validation failed: " + e.getMessage());
			return false;
		}
	}

	public boolean isSecurityQuestionPageNotDisplayed() {

		try {
			LoggerUtils.info("Validating Security Question page is not displayed");

			List<WebElement> answerFields = DriverFactory.getDriver().findElements(txtAnswer);

			boolean notDisplayed = answerFields.isEmpty() || answerFields.stream().noneMatch(element -> {
				try {
					return element.isDisplayed();
				} catch (Exception e) {
					return false;
				}
			});

			LoggerUtils.info("Security Question page not displayed status: " + notDisplayed);

			return notDisplayed;

		} catch (Exception e) {

			LoggerUtils.error("Unable to validate absence of Security Question page: " + e.getMessage());

			return false;
		}
	}

	private void clearFieldAndTriggerValidation(By locator, String fieldName) {

		LoggerUtils.info("Clearing field and triggering validation: " + fieldName);

		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10));

		WebElement field = wait.until(ExpectedConditions.elementToBeClickable(locator));

		field.click();
		field.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		field.sendKeys(Keys.BACK_SPACE);
		field.sendKeys(Keys.TAB);

		wait.until(driver -> {

			String currentValue = driver.findElement(locator).getAttribute("value");

			return currentValue == null || currentValue.isEmpty();
		});

		LoggerUtils.info(fieldName + " is blank");
	}

	public void leaveUserIdBlank() {

		clearFieldAndTriggerValidation(txtUsername, "User ID");
	}

	public void leavePasswordBlank() {

		clearFieldAndTriggerValidation(txtPassword, "Password");
	}

	public void enterValidFormatPassword() {

		String validFormatPassword = "CHANGE_ME";

		LoggerUtils.info("Entering a valid-format password");

		WebElement passwordInput = Wait.waitForVisibility(txtPassword);

		passwordInput.click();
		passwordInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		passwordInput.sendKeys(Keys.BACK_SPACE);
		passwordInput.sendKeys(validFormatPassword);
		passwordInput.sendKeys(Keys.TAB);

		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10));

		wait.until(driver -> {

			String currentValue = driver.findElement(txtPassword).getAttribute("value");

			return validFormatPassword.equals(currentValue);
		});

		LoggerUtils.info("Valid-format password entered successfully");
	}

	public void enterValidFormatUserId() {

		String validFormatUserId = "test_user_001";

		LoggerUtils.info("Entering a valid-format User ID");

		WebElement userIdInput = Wait.waitForVisibility(txtUsername);

		userIdInput.click();
		userIdInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		userIdInput.sendKeys(Keys.BACK_SPACE);
		userIdInput.sendKeys(validFormatUserId);
		userIdInput.sendKeys(Keys.TAB);

		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10));

		wait.until(driver -> {

			String currentValue = driver.findElement(txtUsername).getAttribute("value");

			return validFormatUserId.equals(currentValue);
		});

		LoggerUtils.info("Valid-format User ID entered successfully");
	}

	public boolean isLoginButtonDisabled() {

		try {
			LoggerUtils.info("Validating Login button is disabled");

			WebElement loginButton = Wait.waitForVisibility(loginSubmitButton);

			String disabledAttribute = loginButton.getAttribute("disabled");

			String ariaDisabled = loginButton.getAttribute("aria-disabled");

			boolean disabled = !loginButton.isEnabled() || disabledAttribute != null
					|| "true".equalsIgnoreCase(ariaDisabled);

			LoggerUtils.info("Login button disabled state" + " | Displayed: " + loginButton.isDisplayed()
					+ " | Enabled: " + loginButton.isEnabled() + " | Disabled attribute: " + disabledAttribute
					+ " | Aria-disabled: " + ariaDisabled + " | Disabled result: " + disabled);

			return loginButton.isDisplayed() && disabled;

		} catch (Exception e) {

			LoggerUtils.error("Login button disabled validation failed: " + e.getMessage());

			return false;
		}
	}

	public boolean isUserIdFieldRequired() {

		try {
			LoggerUtils.info("Validating User ID field is required");

			WebElement userId = Wait.waitForVisibility(txtUsername);

			String requiredAttribute = userId.getAttribute("required");

			String ariaRequired = userId.getAttribute("aria-required");

			boolean required = requiredAttribute != null || "true".equalsIgnoreCase(ariaRequired);

			boolean blank = userId.getAttribute("value") == null || userId.getAttribute("value").isBlank();

			LoggerUtils.info("User ID required state" + " | Required attribute: " + requiredAttribute
					+ " | Aria-required: " + ariaRequired + " | Blank: " + blank + " | Required result: " + required);

			return userId.isDisplayed() && blank && required;

		} catch (Exception e) {

			LoggerUtils.error("User ID required validation failed: " + e.getMessage());

			return false;
		}
	}

	public boolean isPasswordFieldRequired() {

		try {
			LoggerUtils.info("Validating Password field is required");

			WebElement password = Wait.waitForVisibility(txtPassword);

			String requiredAttribute = password.getAttribute("required");

			String ariaRequired = password.getAttribute("aria-required");

			boolean required = requiredAttribute != null || "true".equalsIgnoreCase(ariaRequired);

			String currentValue = password.getAttribute("value");

			boolean blank = currentValue == null || currentValue.isBlank();

			LoggerUtils.info("Password required state" + " | Required attribute: " + requiredAttribute
					+ " | Aria-required: " + ariaRequired + " | Blank: " + blank + " | Required result: " + required);

			return password.isDisplayed() && blank && required;

		} catch (Exception e) {

			LoggerUtils.error("Password required validation failed: " + e.getMessage());

			return false;
		}
	}

	public void enterSpacesInUserId() {

		LoggerUtils.info("Entering spaces in User ID");

		WebElement userId = Wait.waitForVisibility(txtUsername);

		userId.click();
		userId.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		userId.sendKeys(Keys.BACK_SPACE);
		userId.sendKeys("   ");
		userId.sendKeys(Keys.TAB);
	}

	public void enterSpacesInPassword() {

		LoggerUtils.info("Entering spaces in Password");

		WebElement password = Wait.waitForVisibility(txtPassword);

		password.click();
		password.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		password.sendKeys(Keys.BACK_SPACE);
		password.sendKeys("   ");
		password.sendKeys(Keys.TAB);
	}

	public boolean areSpacesOnlyCredentialsRejected() {

		try {
			LoggerUtils.info("Validating spaces-only Login credentials were rejected");

			WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10));

			/*
			 * Wait until the application settles into one of the acceptable rejection
			 * states.
			 */
			wait.until(driver -> {

				boolean loginPageDisplayed = isAnyVisible(txtUsername, txtPassword);

				boolean securityQuestionDisplayed = isAnyVisible(txtAnswer);

				boolean homePageDisplayed = isAnyVisible(homePageSearchInput);

				boolean validationDisplayed = isAnyVisible(visibleLoginValidationMessages);

				WebElement loginButton = driver.findElements(loginSubmitButton).stream().filter(element -> {
					try {
						return element.isDisplayed();
					} catch (Exception e) {
						return false;
					}
				}).findFirst().orElse(null);

				boolean buttonDisabled = loginButton != null
						&& (!loginButton.isEnabled() || loginButton.getAttribute("disabled") != null
								|| "true".equalsIgnoreCase(loginButton.getAttribute("aria-disabled")));

				/*
				 * Accepted rejection behavior:
				 *
				 * 1. Login page remains visible. 2. Security Question page is not displayed. 3.
				 * CRM home page is not displayed.
				 *
				 * The UI may additionally disable Login or display validation, but neither is
				 * mandatory.
				 */
				boolean rejected = loginPageDisplayed && !securityQuestionDisplayed && !homePageDisplayed;

				LoggerUtils.info("Spaces-only Login rejection state" + " | Login page displayed: " + loginPageDisplayed
						+ " | Security Question displayed: " + securityQuestionDisplayed + " | Home page displayed: "
						+ homePageDisplayed + " | Login disabled: " + buttonDisabled + " | Validation displayed: "
						+ validationDisplayed + " | Rejected: " + rejected);

				return rejected ? true : null;
			});

			/*
			 * Perform the final verification after the wait.
			 */
			boolean loginPageDisplayed = areAllVisible(txtUsername, txtPassword);

			boolean securityQuestionDisplayed = areAllVisible(txtAnswer);

			boolean homePageDisplayed = areAllVisible(homePageSearchInput);

			boolean validationDisplayed = areAllVisible(visibleLoginValidationMessages);

			boolean rejected = loginPageDisplayed && !securityQuestionDisplayed && !homePageDisplayed;

			LoggerUtils.info("Final spaces-only credential rejection result: " + rejected);

			return rejected;

		} catch (Exception e) {

			LoggerUtils.error("Spaces-only credential rejection validation failed: " + e.getMessage());

			return false;
		}
	}

	private boolean isAnyVisible(By... locators) {

		for (By locator : locators) {

			List<WebElement> elements = DriverFactory.getDriver().findElements(locator);

			boolean visible = elements.stream().anyMatch(element -> {
				try {
					return element.isDisplayed();
				} catch (Exception e) {
					return false;
				}
			});

			if (!visible) {
				return false;
			}
		}

		return true;
	}

	private boolean areAllVisible(By... locators) {

		for (By locator : locators) {

			boolean visible = DriverFactory.getDriver().findElements(locator).stream().anyMatch(element -> {
				try {
					return element.isDisplayed();
				} catch (Exception e) {
					return false;
				}
			});

			if (!visible) {
				return false;
			}
		}

		return true;
	}

	public void enterSpacesInSecurityAnswer() {

		LoggerUtils.info("Entering spaces in Security Answer field");

		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(15));

		WebElement answerField = wait.until(ExpectedConditions.elementToBeClickable(txtAnswer));

		answerField.click();
		answerField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		answerField.sendKeys(Keys.BACK_SPACE);
		answerField.sendKeys("   ");
		answerField.sendKeys(Keys.TAB);

		String currentValue = DriverFactory.getDriver().findElement(txtAnswer).getAttribute("value");

		LoggerUtils.info("Security Answer spaces entered" + " | Current length: "
				+ (currentValue == null ? 0 : currentValue.length()));
	}

	public boolean attemptSecurityAnswerSubmitIfEnabled() {

		LoggerUtils.info("Attempting Security Answer submission if enabled");

		WebElement submitButton = Wait.waitForVisibility(securityAnswerSubmitButton);

		String disabledAttribute = submitButton.getAttribute("disabled");

		String ariaDisabled = submitButton.getAttribute("aria-disabled");

		boolean enabled = submitButton.isDisplayed() && submitButton.isEnabled() && disabledAttribute == null
				&& !"true".equalsIgnoreCase(ariaDisabled);

		LoggerUtils.info("Security Submit attempt state" + " | Enabled: " + enabled + " | Disabled attribute: "
				+ disabledAttribute + " | Aria-disabled: " + ariaDisabled);

		if (!enabled) {
			LoggerUtils.info("Security Answer submission blocked by UI validation");

			return false;
		}

		submitButton.click();

		LoggerUtils.info("Security Answer submission attempted");

		return true;
	}

	public boolean isSecurityAnswerRejected() {

		try {
			LoggerUtils.info("Validating Security Answer was not accepted");

			boolean securityQuestionStillDisplayed = DriverFactory.getDriver().findElements(txtAnswer).stream()
					.anyMatch(element -> {
						try {
							return element.isDisplayed();
						} catch (Exception e) {
							return false;
						}
					});

			boolean homePageDisplayed = DriverFactory.getDriver().findElements(homePageSearchInput).stream()
					.anyMatch(element -> {
						try {
							return element.isDisplayed();
						} catch (Exception e) {
							return false;
						}
					});

			WebElement submitButton = Wait.waitForVisibility(securityAnswerSubmitButton);

			boolean submitDisabled = !submitButton.isEnabled() || submitButton.getAttribute("disabled") != null
					|| "true".equalsIgnoreCase(submitButton.getAttribute("aria-disabled"));

			boolean rejectionMessageDisplayed = DriverFactory.getDriver().findElements(securityAnswerError).stream()
					.anyMatch(element -> {
						try {
							return element.isDisplayed();
						} catch (Exception e) {
							return false;
						}
					});

			boolean rejected = securityQuestionStillDisplayed && !homePageDisplayed
					&& (submitDisabled || rejectionMessageDisplayed);

			LoggerUtils
					.info("Security Answer rejection" + " | Security page displayed: " + securityQuestionStillDisplayed
							+ " | Home page displayed: " + homePageDisplayed + " | Submit disabled: " + submitDisabled
							+ " | Validation displayed: " + rejectionMessageDisplayed + " | Result: " + rejected);

			return rejected;

		} catch (Exception e) {

			LoggerUtils.error("Security Answer rejection validation failed: " + e.getMessage());

			return false;
		}
	}

	public boolean areTechnicalErrorDetailsAbsent() {

		try {
			LoggerUtils.info("Validating technical error details are not exposed");

			boolean technicalDetailsVisible = DriverFactory.getDriver().findElements(technicalErrorDetails).stream()
					.anyMatch(element -> {
						try {
							return element.isDisplayed() && !element.getText().trim().isBlank();
						} catch (Exception e) {
							return false;
						}
					});

			LoggerUtils.info("Technical error details visible: " + technicalDetailsVisible);

			return !technicalDetailsVisible;

		} catch (Exception e) {

			LoggerUtils.error("Technical error-detail validation failed: " + e.getMessage());

			return false;
		}
	}

	public boolean isAccountLoginRejected() {

		try {
			LoggerUtils.info("Validating account login was rejected");

			WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(15));

			wait.until(driver -> {

				boolean loginPageVisible = driver.findElements(txtUsername).stream().anyMatch(element -> {
					try {
						return element.isDisplayed();
					} catch (Exception e) {
						return false;
					}
				});

				boolean accountMessageVisible = driver.findElements(loginErrorMessage).stream().anyMatch(element -> {
					try {
						return element.isDisplayed();
					} catch (Exception e) {
						return false;
					}
				});

				return loginPageVisible || accountMessageVisible;
			});

			boolean loginPageVisible = DriverFactory.getDriver().findElements(txtUsername).stream()
					.anyMatch(element -> {
						try {
							return element.isDisplayed();
						} catch (Exception e) {
							return false;
						}
					});

			boolean securityQuestionVisible = DriverFactory.getDriver().findElements(txtAnswer).stream()
					.anyMatch(element -> {
						try {
							return element.isDisplayed();
						} catch (Exception e) {
							return false;
						}
					});

			boolean homePageVisible = DriverFactory.getDriver().findElements(homePageSearchInput).stream()
					.anyMatch(element -> {
						try {
							return element.isDisplayed();
						} catch (Exception e) {
							return false;
						}
					});

			return loginPageVisible && !securityQuestionVisible && !homePageVisible;

		} catch (Exception e) {

			LoggerUtils.error("Account-login rejection validation failed: " + e.getMessage());

			return false;
		}
	}

	public String getSecurityAnswerAttemptCount() {

		LoggerUtils.info("Reading Security Answer attempt count");

		WebElement counter = Wait.waitForVisibility(securityAnswerAttemptCounter);

		String counterText = counter.getText().trim().replaceAll("\\s+", " ");

		LoggerUtils.info("Security Answer attempt counter: " + counterText);

		return counterText;
	}

	public boolean isSecurityAnswerAttemptCount(String expectedCount) {

		try {
			LoggerUtils.info("Validating Security Answer attempt count" + " | Expected: " + expectedCount);

			WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(15));

			Boolean matched = wait.until(driver -> {

				List<WebElement> counters = driver.findElements(securityAnswerAttemptCounter);

				if (counters.isEmpty()) {
					return null;
				}

				String actualText = counters.get(0).getText().trim().replaceAll("\\s+", " ");

				LoggerUtils.info("Current Security Answer attempt count: " + actualText);

				String normalizedActual = actualText.replaceAll("\\s+", "");

				String normalizedExpected = expectedCount.replaceAll("\\s+", "");

				return normalizedActual.contains(normalizedExpected) ? true : null;
			});

			return Boolean.TRUE.equals(matched);

		} catch (Exception e) {

			LoggerUtils.error("Security Answer attempt-count validation failed: " + e.getMessage());

			return false;
		}
	}

	private int[] parseSecurityAnswerAttemptCount() {

		String counterText = getSecurityAnswerAttemptCount();

		java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("(\\d+)\\s*/\\s*(\\d+)").matcher(counterText);

		if (!matcher.find()) {
			throw new RuntimeException("Unable to parse Security Answer attempt counter: " + counterText);
		}

		int currentAttempt = Integer.parseInt(matcher.group(1));

		int maximumAttempts = Integer.parseInt(matcher.group(2));

		LoggerUtils.info(
				"Parsed Security Answer attempts" + " | Current: " + currentAttempt + " | Maximum: " + maximumAttempts);

		return new int[] { currentAttempt, maximumAttempts };
	}

	public void submitOneIncorrectSecurityAnswer() {

		String previousCount = getSecurityAnswerAttemptCount();

		String incorrectAnswer = "IncorrectAnswer_" + System.currentTimeMillis();

		LoggerUtils.info("Submitting one incorrect Security Answer" + " | Previous attempt count: " + previousCount);

		enterSecurityAnswer(incorrectAnswer);
		clickSubmit();

		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(15));

		wait.until(driver -> {

			List<WebElement> counters = driver.findElements(securityAnswerAttemptCounter);

			if (counters.isEmpty()) {
				return null;
			}

			String updatedCount = counters.get(0).getText().trim().replaceAll("\\s+", " ");

			LoggerUtils.info("Updated Security Answer attempt count: " + updatedCount);

			return !updatedCount.equals(previousCount) ? true : null;
		});
	}

	public void submitIncorrectAnswersUntilLimit() {

		LoggerUtils.info("Submitting incorrect Security Answers until configured limit");

		int[] attemptDetails = parseSecurityAnswerAttemptCount();

		int currentAttempt = attemptDetails[0];

		int maximumAttempts = attemptDetails[1];

		if (currentAttempt >= maximumAttempts) {
			LoggerUtils.info("Security Answer attempt limit is already reached");
			return;
		}

		for (int attempt = currentAttempt + 1; attempt <= maximumAttempts; attempt++) {

			String incorrectAnswer = "IncorrectAnswer_" + attempt + "_" + System.nanoTime();

			LoggerUtils.info("Submitting incorrect Security Answer attempt " + attempt + " of " + maximumAttempts);

			enterSecurityAnswer(incorrectAnswer);
			clickSubmit();

			final int expectedAttempt = attempt;

			WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(15));

			wait.until(driver -> {

				boolean limitMessageDisplayed = driver.findElements(securityAttemptLimitMessage).stream()
						.anyMatch(element -> {
							try {
								return element.isDisplayed();
							} catch (Exception e) {
								return false;
							}
						});

				if (limitMessageDisplayed) {
					LoggerUtils.info("Attempt-limit message displayed after attempt: " + expectedAttempt);
					return true;
				}

				List<WebElement> counters = driver.findElements(securityAnswerAttemptCounter);

				if (counters.isEmpty()) {
					return expectedAttempt == maximumAttempts ? true : null;
				}

				String counterText = counters.get(0).getText().trim().replaceAll("\\s+", " ");

				LoggerUtils.info("Counter after incorrect attempt " + expectedAttempt + ": " + counterText);

				String expectedCounter = expectedAttempt + "/" + maximumAttempts;

				return counterText.replaceAll("\\s+", "").contains(expectedCounter) ? true : null;
			});

			if (isSecurityAttemptLimitMessageDisplayed()) {
				break;
			}
		}
	}

	public boolean isFurtherSecurityAnswerSubmissionBlocked() {

		try {
			LoggerUtils.info("Validating further Security Answer submission is blocked");

			boolean answerFieldUnavailableOrDisabled = DriverFactory.getDriver().findElements(txtAnswer).stream()
					.noneMatch(element -> {
						try {
							return element.isDisplayed() && element.isEnabled();
						} catch (Exception e) {
							return false;
						}
					});

			boolean submitButtonUnavailableOrDisabled = DriverFactory.getDriver()
					.findElements(securityAnswerSubmitButton).stream().noneMatch(element -> {
						try {
							return element.isDisplayed() && element.isEnabled()
									&& element.getAttribute("disabled") == null
									&& !"true".equalsIgnoreCase(element.getAttribute("aria-disabled"));
						} catch (Exception e) {
							return false;
						}
					});

			boolean limitMessageDisplayed = isSecurityAttemptLimitMessageDisplayed();

			boolean blocked = answerFieldUnavailableOrDisabled || submitButtonUnavailableOrDisabled
					|| limitMessageDisplayed;

			LoggerUtils.info("Further Security Answer submission state" + " | Answer unavailable/disabled: "
					+ answerFieldUnavailableOrDisabled + " | Submit unavailable/disabled: "
					+ submitButtonUnavailableOrDisabled + " | Limit message displayed: " + limitMessageDisplayed
					+ " | Blocked result: " + blocked);

			return blocked;

		} catch (Exception e) {

			LoggerUtils.error("Further Security Answer submission validation failed: " + e.getMessage());

			return false;
		}
	}

	// Once you have the exact HTML, strengthen this method by validating the exact
	// expected message.
	public boolean isSecurityAttemptLimitMessageDisplayed() {

		try {
			return DriverFactory.getDriver().findElements(securityAttemptLimitMessage).stream().anyMatch(element -> {
				try {
					return element.isDisplayed() && !element.getText().trim().isBlank();
				} catch (Exception e) {
					return false;
				}
			});

		} catch (Exception e) {

			LoggerUtils.error("Attempt-limit message validation failed: " + e.getMessage());

			return false;
		}
	}

	public boolean isCrmHomePageNotDisplayed() {

		try {
			boolean homePageDisplayed = DriverFactory.getDriver().findElements(homePageSearchInput).stream()
					.anyMatch(element -> {
						try {
							return element.isDisplayed();
						} catch (Exception e) {
							return false;
						}
					});

			LoggerUtils.info("CRM home page displayed after failed authentication: " + homePageDisplayed);

			return !homePageDisplayed;

		} catch (Exception e) {

			LoggerUtils.error("Unable to validate CRM home-page absence: " + e.getMessage());

			return false;
		}
	}

	public boolean attemptSpacesOnlyLoginSubmission() {

		LoggerUtils.info("Attempting Login with spaces-only credentials");

		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10));

		WebElement loginButton = wait.until(ExpectedConditions.visibilityOfElementLocated(loginSubmitButton));

		String disabledAttribute = loginButton.getAttribute("disabled");

		String ariaDisabled = loginButton.getAttribute("aria-disabled");

		boolean enabled = loginButton.isDisplayed() && loginButton.isEnabled() && disabledAttribute == null
				&& !"true".equalsIgnoreCase(ariaDisabled);

		LoggerUtils.info("Spaces-only Login button state" + " | Enabled: " + enabled + " | Disabled attribute: "
				+ disabledAttribute + " | Aria-disabled: " + ariaDisabled);

		if (!enabled) {

			LoggerUtils.info("Spaces-only Login submission was blocked " + "because the Login button is disabled");

			return false;
		}

		loginButton.click();

		LoggerUtils.info("Login clicked with spaces-only credentials");

		return true;
	}

	public void LoginWithTempPassword(String username, String password) {
		selectUserType("Non VIL");
		enterUsername(username);
		enterPassword(password);
//    	clickLogin();
	}

	public void resetPassword() {
		String password = PasswordUtils.generateValidPassword("", "", "");
//		String password = "Idea@531486";
		enterText(newPassword, password, "New Password");
		enterKey(confirmPassword, password, "Confirm Password");
		LoggerUtils.info("Password" + password);
		newPasswordTempString = password;
//		clickLogin();
		click(updateBtn, "Update");
	}

	public void relogin(String username) {
		selectUserType("Non VIL");
		enterUsername(username);
		enterPassword(newPasswordTempString);

	}

	public void setupSecurityQuestions() {

		selectQuestionAndAnswer(securityQuestionDropdown1, "What is the name of your first school?", "crm");

		click(nextButton, "Next Button");

		Wait.hardWait(2000);

		selectQuestionAndAnswer(securityQuestionDropdown2, "What city were you born in?", "crm");

		click(nextButton, "Next Button");

		Wait.hardWait(2000);

		selectQuestionAndAnswer(securityQuestionDropdown3, "What is your mother’s maiden name?", "crm");

		Wait.hardWait(2000);

		enterSecurityAnswer("crm");

		clickSubmit();

	}

	public void setupInvalidSecurityQuestions(String invalidAns) {

		selectQuestionAndAnswer(securityQuestionDropdown1, "What is the name of your first school?", "crm");

		click(nextButton, "Next Button");

		Wait.hardWait(2000);

		selectQuestionAndAnswer(securityQuestionDropdown2, "What city were you born in?", "crm");

		click(nextButton, "Next Button");

		Wait.hardWait(2000);

		selectQuestionAndAnswer(securityQuestionDropdown3, "What is your mother’s maiden name?", "crm");

		Wait.hardWait(2000);

		enterSecurityAnswer(invalidAns);
		clickSubmit();

		enterSecurityAnswer(invalidAns);
		clickSubmit();

		enterSecurityAnswer(invalidAns);
		clickSubmit();

		enterSecurityAnswer(invalidAns);
		clickSubmit();

		enterSecurityAnswer(invalidAns);
		clickSubmit();

	}

	private void selectQuestionAndAnswer(By locator, String question, String answer) {

		Utils.waitAndSelectDropdownByText(locator, question);

		enterText(securityAnswerTextbox, answer, "Security Answer");

	}

	public void clickLoginBtn() {
		click(loginSubmitButton, "Login Submit button");
	}

	private void logLoginPageDiagnostics() {

		WebDriver driver = DriverFactory.getDriver();

		LoggerUtils.error("Login button was not found" + " | Current URL: " + driver.getCurrentUrl() + " | Page title: "
				+ driver.getTitle() + " | Frame count: " + driver.findElements(By.tagName("iframe")).size());

		List<WebElement> controls = driver
				.findElements(By.xpath("//button | " + "//input[@type='submit'] | " + "//input[@type='button']"));

		LoggerUtils.info("Clickable button/input candidates found: " + controls.size());

		for (int index = 0; index < controls.size(); index++) {

			try {
				WebElement control = controls.get(index);

				String tagName = control.getTagName();

				String text = "input".equalsIgnoreCase(tagName) ? control.getAttribute("value") : control.getText();

				LoggerUtils.info("Login-page control candidate" + " | Index: " + index + " | Tag: " + tagName
						+ " | Type: " + control.getAttribute("type") + " | Text: " + text + " | Displayed: "
						+ control.isDisplayed() + " | Enabled: " + control.isEnabled());

			} catch (Exception ignored) {
				// Continue inspecting other candidates.
			}
		}
	}

}

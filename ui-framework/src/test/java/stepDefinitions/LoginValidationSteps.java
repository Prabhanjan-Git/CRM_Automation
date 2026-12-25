package stepDefinitions;

import java.util.Map;
import core.LoggerUtils;
import base.DriverFactory;
import base.UserManager;
import clients.UserClient;
import clients.unlockUser;
import core.Action;
import core.Assertion;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import model.RuntimeUser;
import pageObjects.agentonboarding.ForgotPasswordPage;
import pageObjects.agentonboarding.HomePage;
import pageObjects.agentonboarding.LoginPage;
import pageObjects.agentonboarding.OTPPage;
import utils.ConfigReader;
import utils.Constants.NavActionType;

import org.testng.Assert;

import base.UserManager;
import clients.UserClient;
import core.Action;
import core.Assertion;
import core.ResponseBuilder;
import db.PostPaidCrmDAO;
import groovyjarjarantlr4.v4.parse.ANTLRParser.finallyClause_return;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import model.RuntimeUser;
import utils.FileUtils;
import utils.Utils;
import validation.ValidationEngine;
import validationMsg.SearchMsg;

public class LoginValidationSteps {

    private final LoginPage loginPage = new LoginPage();
    private final UserClient userClient = new UserClient();
    private final ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage();
    private final OTPPage otpPage = new OTPPage();
    private final HomePage homePage = new HomePage();

    private String password;
    private String username;

    private Map<String, String> assignedUser;
    private String enteredOutlineUserId;
    private String enteredOutlinePassword;
    private boolean securityAnswerSubmissionAttempted;
    private String selectedAccountStatus;
    private boolean accountLoginSubmitted;
    private boolean spacesOnlyLoginSubmissionAttempted;

    @Given("user is on the CRM login page")
    public void userIsOnCrmLoginPage() {

    	Action.selectRadioByValue("userType", "NonVIL");

    	Assertion.assertTrue(loginPage.isLoginPageDisplayed(), "CRM login page is not displayed");

    }

    @When("user enters incorrect user ID and password")
    public void enterIncorrectCredentials() {

    	loginPage.login("invalid_user_" + System.currentTimeMillis(), "Invalid@12345");

    	loginPage.clickLogin();
    }

    @Then("login failure message should be displayed {string}")
    public void validateLoginFailureMessage(String err) {

    	loginPage.verifyLoginErrorMessage(err);
    }

    @Then("user should remain on the CRM login page")
    public void validateLoginPageDisplayed() {

    	Assertion.assertTrue(loginPage.isLoginPageDisplayed(), "User did not remain on the CRM login page");
    }

    @When("user enters valid login credentials")
    public void enterValidLoginCredentials() {

    	assignedUser = UserManager.getUser();

    	Assertion.assertTrue(assignedUser != null && !assignedUser.isEmpty(), "Login test user was not assigned");

    	loginPage.login(assignedUser.get("username"), assignedUser.get("password"));

    	loginPage.clickLogin();
    }

    @Then("security question page should be displayed")
    public void validateSecurityQuestionPage() {

    	Assertion.assertTrue(loginPage.isSecurityQuestionPageDisplayed(), "Security question page is not displayed");
    }

    @When("user enters an incorrect security answer")
    public void enterIncorrectSecurityAnswer() {

    	String incorrectAnswer = "InvalidAnswer_" + System.currentTimeMillis();

    	loginPage.enterSecurityAnswer(incorrectAnswer);

    	loginPage.clickSubmit();

//		loginPage.enterSecurityAnswer(incorrectAnswer);
//
//		loginPage.clickSubmit();
//
//		loginPage.enterSecurityAnswer(incorrectAnswer);
//
//		loginPage.clickSubmit();
    }

    @Then("security answer validation error should be displayed")
    public void validateSecurityAnswerError() {

    	Assertion.assertTrue(loginPage.isSecurityAnswerErrorDisplayed(),
    			"Security answer validation error is not displayed");
    }

    @Then("user should remain on the security question page")
    public void validateUserRemainsOnSecurityQuestionPage() {

    	Assertion.assertTrue(loginPage.isSecurityQuestionPageDisplayed(),
    			"User did not remain on the security question page");
    }

    @Given("user selects {string} user type")
    public void userSelectsUserType(String userType) {

    	loginPage.selectUserType(userType);
    }

    @When("user enters valid active user ID and password")
    public void userEntersValidActiveUserIdAndPassword() {

    	assignedUser = UserManager.getUser();

    	Assertion.assertTrue(assignedUser != null && !assignedUser.isEmpty(),
    			"Active login test user was not assigned");

    	String username = assignedUser.get("username");
    	String password = assignedUser.get("password");

    	Assertion.assertTrue(username != null && !username.isBlank(), "Assigned active user ID is unavailable");

    	Assertion.assertTrue(password != null && !password.isBlank(), "Assigned active user password is unavailable");

    	loginPage.login(username, password);
    	loginPage.clickLogin();
    }

    @Then("a security question should be displayed")
    public void aSecurityQuestionShouldBeDisplayed() {

    	Assertion.assertTrue(loginPage.isSecurityQuestionDisplayed(), "A valid security question is not displayed");
    }

    @When("user enters the correct security answer")
    public void userEntersTheCorrectSecurityAnswer() {

    	Assertion.assertTrue(assignedUser != null && !assignedUser.isEmpty(),
    			"Assigned active user data is unavailable");

    	String correctAnswer = getAssignedSecurityAnswer();

    	Assertion.assertTrue(correctAnswer != null && !correctAnswer.isBlank(),
    			"Correct security answer is unavailable");

    	loginPage.enterSecurityAnswer(correctAnswer);
    	loginPage.clickSubmit();
    }

    @Then("user should be redirected to the CRM home page")
    public void userShouldBeRedirectedToCrmHomePage() {

    	Assertion.assertTrue(loginPage.isCrmHomePageDisplayed(), "User was not redirected to the CRM home page");
    }

    private String getAssignedSecurityAnswer() {

    	String answer = assignedUser.get("answer");

    	if (answer == null || answer.isBlank()) {
    		answer = assignedUser.get("securityAnswer");
    	}

    	return answer;
    }

    @Then("security question should be read-only")
    public void securityQuestionShouldBeReadOnly() {

    	Assertion.assertTrue(loginPage.isSecurityQuestionReadOnly(), "Security Question field is not read-only");
    }

    @Then("security answer field should be blank")
    public void securityAnswerFieldShouldBeBlank() {

    	Assertion.assertTrue(loginPage.isSecurityAnswerFieldBlank(),
    			"Security Answer field is not blank before answer submission");
    }

    @Then("security answer Submit button should be disabled")
    public void securityAnswerSubmitButtonShouldBeDisabled() {

    	Assertion.assertTrue(loginPage.isSecurityAnswerSubmitButtonDisabled(),
    			"Security Answer Submit button is enabled while the answer field is blank");
    }

    private String generateIncorrectPassword() {

    	return "Incorrect@" + System.currentTimeMillis();
    }

    @When("user enters valid user ID with incorrect password")
    public void userEntersValidUserIdWithIncorrectPassword() {

    	assignedUser = UserManager.getUser();

    	Assertion.assertTrue(assignedUser != null && !assignedUser.isEmpty(),
    			"Active login test user was not assigned");

    	String validUsername = assignedUser.get("username");

    	String actualPassword = assignedUser.get("password");

    	String incorrectPassword = generateIncorrectPassword();

    	Assertion.assertTrue(validUsername != null && !validUsername.isBlank(),
    			"Assigned valid user ID is unavailable");

    	Assertion.assertTrue(actualPassword != null && !actualPassword.isBlank(),
    			"Assigned user's actual password is unavailable");

    	Assertion.assertTrue(!incorrectPassword.equals(actualPassword),
    			"Generated incorrect password unexpectedly matches the actual password");

    	LoggerUtils.info("Submitting valid user ID with an incorrect password");

    	loginPage.login(validUsername, incorrectPassword);

    	loginPage.clickLogin();
    }

    @When("user enters incorrect user ID with a valid-format password")
    public void userEntersIncorrectUserIdWithValidFormatPassword() {

    	String incorrectUsername = "invalid_user_" + System.currentTimeMillis();

    	String validFormatPassword = "CHANGE_ME";

    	LoggerUtils.info("Submitting an incorrect user ID with a valid-format password");

    	loginPage.login(incorrectUsername, validFormatPassword);

    	loginPage.clickLogin();
    }

    @When("user enters user ID {string} and password {string}")
    public void userEntersUserIdAndPassword(String userId, String password) {

    	Assertion.assertTrue(userId != null && !userId.isBlank(), "Scenario Outline user ID is unavailable");

    	Assertion.assertTrue(password != null && !password.isBlank(), "Scenario Outline password is unavailable");

    	enteredOutlineUserId = userId;
    	enteredOutlinePassword = password;

    	LoggerUtils.info("Entering invalid credential combination" + " | User ID available: true"
    			+ " | Password available: true");

    	loginPage.login(enteredOutlineUserId, enteredOutlinePassword);
    }

    @When("user submits the login form")
    public void userSubmitsTheLoginForm() {

    	loginPage.clickLogin();
    }

    @Then("security question page should not be displayed")
    public void securityQuestionPageShouldNotBeDisplayed() {

    	Assertion.assertTrue(loginPage.isSecurityQuestionPageNotDisplayed(),
    			"Security Question page was displayed after invalid login credentials");
    }

    @When("user leaves User ID blank")
    public void userLeavesUserIdBlank() {

    	loginPage.leaveUserIdBlank();
    }

    @When("user leaves Password blank")
    public void userLeavesPasswordBlank() {

    	loginPage.leavePasswordBlank();
    }

    @When("user enters a valid-format password")
    public void userEntersAValidFormatPassword() {

    	loginPage.enterValidFormatPassword();
    }

    @When("user enters a valid-format user ID")
    public void userEntersAValidFormatUserId() {

    	loginPage.enterValidFormatUserId();
    }

    @Then("Login button should be disabled")
    public void loginButtonShouldBeDisabled() {

    	Assertion.assertTrue(loginPage.isLoginButtonDisabled(),
    			"Login button is enabled while mandatory credentials are blank");
    }

    @Then("User ID field should be marked as required")
    public void userIdFieldShouldBeMarkedAsRequired() {

    	Assertion.assertTrue(loginPage.isUserIdFieldRequired(), "User ID field is not marked as required");
    }

    @Then("Password field should be marked as required")
    public void passwordFieldShouldBeMarkedAsRequired() {

    	Assertion.assertTrue(loginPage.isPasswordFieldRequired(), "Password field is not marked as required");
    }

    @When("user enters spaces in User ID")
    public void userEntersSpacesInUserId() {

    	loginPage.enterSpacesInUserId();
    }

    @When("user enters spaces in Password")
    public void userEntersSpacesInPassword() {

    	loginPage.enterSpacesInPassword();
    }

    @Then("spaces-only login credentials should not be accepted")
    public void spacesOnlyLoginCredentialsShouldNotBeAccepted() {

    	Assertion.assertTrue(loginPage.areSpacesOnlyCredentialsRejected(),
    			"Spaces-only credentials allowed authentication to proceed");
    }

    @When("user enters spaces in the security answer")
    public void userEntersSpacesInSecurityAnswer() {

    	loginPage.enterSpacesInSecurityAnswer();
    }

    @When("user attempts to submit the security answer")
    public void userAttemptsToSubmitSecurityAnswer() {

    	securityAnswerSubmissionAttempted = loginPage.attemptSecurityAnswerSubmitIfEnabled();

    	LoggerUtils.info("Security Answer submission attempted: " + securityAnswerSubmissionAttempted);
    }

    @Then("security answer should not be accepted")
    public void securityAnswerShouldNotBeAccepted() {

    	Assertion.assertTrue(loginPage.isSecurityAnswerRejected(), "Spaces-only Security Answer was accepted");
    }

    @When("user enters security answer {string}")
    public void userEntersSecurityAnswer(String answer) {

    	Assertion.assertTrue(answer != null && !answer.isBlank(), "Security Answer test input is unavailable");

    	LoggerUtils.info("Entering invalid Security Answer test value" + " | Input length: " + answer.length());

    	loginPage.enterSecurityAnswer(answer);
    }

    @When("user submits the security answer")
    public void userSubmitsSecurityAnswer() {

    	loginPage.clickSubmit();
    }


    @When("user enters credentials for a {string} user")
    public void userEntersCredentialsForAccountStatus(String accountStatus) {

    	selectedAccountStatus = accountStatus.trim().toLowerCase();

    	String username = ConfigReader.get(selectedAccountStatus + ".username");
    	String password = ConfigReader.get(selectedAccountStatus + ".password");
    	String answer   = ConfigReader.get(selectedAccountStatus + ".answer");

    	loginPage.login(username, password);
    }

    @Then("login should be rejected for the user account")
    public void loginShouldBeRejectedForUserAccount() {

    	Assertion.assertTrue(loginPage.isAccountLoginRejected(),
    			"Login was not rejected for account status: " + selectedAccountStatus);
    }

    @Then("no technical error details should be displayed")
    public void noTechnicalErrorDetailsShouldBeDisplayed() {

    	Assertion.assertTrue(loginPage.areTechnicalErrorDetailsAbsent(),
    			"Technical or internal error details were exposed on the UI");
    }

    @Then("security answer attempt count should be {string}")
    public void securityAnswerAttemptCountShouldBe(String expectedCount) {

    	Assertion.assertTrue(loginPage.isSecurityAnswerAttemptCount(expectedCount),
    			"Security Answer attempt count did not match: " + expectedCount);
    }

    @When("user submits one incorrect security answer")
    public void userSubmitsOneIncorrectSecurityAnswer() {

    	loginPage.submitOneIncorrectSecurityAnswer();
    }

    @When("user reaches the configured security-answer attempt limit with incorrect answers")
    public void userReachesConfiguredSecurityAnswerAttemptLimit() {

    	loginPage.submitIncorrectAnswersUntilLimit();
    }

    @Then("further security-answer submission should be blocked")
    public void furtherSecurityAnswerSubmissionShouldBeBlocked() {

    	Assertion.assertTrue(loginPage.isFurtherSecurityAnswerSubmissionBlocked(),
    			"Further Security Answer submission was not blocked");
    }

    @Then("attempt-limit message should be displayed")
    public void attemptLimitMessageShouldBeDisplayed() {

    	Assertion.assertTrue(loginPage.isSecurityAttemptLimitMessageDisplayed(),
    			"Security Answer attempt-limit message was not displayed");
    }

    @Then("user should not be redirected to the CRM home page")
    public void userShouldNotBeRedirectedToCrmHomePage() {

    	Assertion.assertTrue(loginPage.isCrmHomePageNotDisplayed(),
    			"User was redirected to CRM home page after failed security authentication");
    }

    @When("user enters credentials for the security attempt-limit user")
    public void userEntersCredentialsForSecurityAttemptLimitUser() {

    	String username = ConfigReader.get("attemptlimit.username");

    	String password = ConfigReader.get("attemptlimit.password");

    	Assertion.assertTrue(username != null && !username.isBlank(), "Attempt-limit test username is unavailable");

    	Assertion.assertTrue(password != null && !password.isBlank(), "Attempt-limit test password is unavailable");

    	loginPage.login(username, password);
    	loginPage.clickLogin();
    }

    @Then("an appropriate account status message should be displayed")
    public void an_appropriate_account_status_message_should_be_displayed() {
    	// Write code here that turns the phrase above into concrete actions
    }

    @When("user attempts to submit spaces-only login credentials")
    public void userAttemptsToSubmitSpacesOnlyLoginCredentials() {

    	spacesOnlyLoginSubmissionAttempted = loginPage.attemptSpacesOnlyLoginSubmission();

    	LoggerUtils.info("Spaces-only Login submission state" + " | Submission attempted: "
    			+ spacesOnlyLoginSubmissionAttempted);
    }



    @Then("unblock the user using api")
    public void unblock_the_user_using_api() {
    	unlockUser.unlockUserApi("unlockUser.json");
    }


    /*
     * ===========================================================================
     * API USER
     * ============================================================================
     */

    @Given("User is created through API")
    public void userCreatedThroughAPI() {

    	System.out.println(utils.TestDataFactory.class.getProtectionDomain().getCodeSource().getLocation());

    	userClient.createUser("createUser.json");

//        int statusCode = ResponseBuilder.getResponse().getStatusCode();
//
//        Assert.assertTrue(
//                statusCode == 200 || statusCode == 201,
//                "User creation failed"
//        );

    	int statusCode = ResponseBuilder.getResponse().getStatusCode();

    	System.out.println("Actual Status Code : " + statusCode);

    	System.out.println(ResponseBuilder.getResponse().asPrettyString());

    	Assert.assertTrue(statusCode == 200 || statusCode == 201,
    			"User creation failed. Actual Status = " + statusCode);

    	username = UserClient.getGeneratedValue("userName");

//        String password = userClient.checkForPasswordInDB();

    	RuntimeUser.setUsername(username);
//        RuntimeUser.setPassword(password);

    	System.out.println("Created User : " + username);
//        System.out.println("Temporary Password : " + password);
    }


    @Given("OTP User is created through API")
    public void otp_user_is_created_through_api() {

    	System.out.println(utils.TestDataFactory.class.getProtectionDomain().getCodeSource().getLocation());

    	userClient.createUser("createOtpUser.json");


    	int statusCode = ResponseBuilder.getResponse().getStatusCode();

    	System.out.println("Actual Status Code : " + statusCode);

    	System.out.println(ResponseBuilder.getResponse().asPrettyString());

    	Assert.assertTrue(statusCode == 200 || statusCode == 201,
    			"User creation failed. Actual Status = " + statusCode);

    	username = UserClient.getGeneratedValue("userName");

//        String password = userClient.checkForPasswordInDB();

    	RuntimeUser.setUsername(username);
//        RuntimeUser.setPassword(password);

    	System.out.println("Created User : " + username);
//        System.out.println("Temporary Password : " + password);
    }

    @Then("User Get User ID and Password from DB")
    public void user_get_user_id_and_password_from_db() {

    	LoggerUtils.info("User fetching password for " + username);
    	password = PostPaidCrmDAO.getTempPassword(username.toLowerCase());
    	LoggerUtils.info(password);
    	Assertion.assertTrue(!password.isEmpty(), "Failed to fetch passsword from DB");

    }

    @When("User logs in with temp password")
    public void login_to_crm_portal_temp_password() {
    	DriverFactory.setDriver("edge", "head");

    	DriverFactory.getDriver().get("https://<your-host>/mobility-crm/login");

    	loginPage.LoginWithTempPassword(username, password);
    }

    @And("User resets password")
    public void reset_password() {
    	loginPage.resetPassword();
    }

    @Then("User should redirect to login page")
    public void relogin() {
    	loginPage.relogin(username);
    }

    @When("User sets security questions")
    public void user_sets_security_questions() {
    	loginPage.setupSecurityQuestions();
    }

    @When("User sets invalid security questions {string}")
    public void user_sets_invalid_security_questions(String invalid) {
    	loginPage.setupInvalidSecurityQuestions(invalid);
    }

    @Then("Dashboard should be displayed")
    public void dashboard_should_be_displayed() {
    	// Write code here that turns the phrase above into concrete actions
    }

    /*
     * ===========================================================================
     * OTP Validation Success
     * ============================================================================
     */

    @Then("User is on Validate OTP screen")
    public void user_is_on_validate_otp_screen() {

    	String username = ConfigReader.get("otp.username");
    	String password = ConfigReader.get("otp.password");
    	String answer   = ConfigReader.get("otp.answer");


    	loginPage.LoginWithTempPassword(username, password);
    }

    @When("User enters valid OTP")
    public void user_enters_valid_otp() {
    	otpPage.fetchAndEnterOtp();
    }

    @When("User enters valid OTP for user")
    public void user_enters_valid_otp_for_user() {
    	otpPage.fetchAndEnterOtpForUser();
    }

    @When("User clicks Submit OTP")
    public void user_clicks_submit_otp() {
    	otpPage.submitOTP();
    }

    @Then("error msg should display")
    public void error_msg_should_display() {
        // Write code here that turns the phrase above into concrete actions
    	otpPage.verifytoManyOtpError();
    }

    @Then("User is Disabled Msg should display")
    public void disabled_msg_should_display() {
        // Write code here that turns the phrase above into concrete actions
    	otpPage.disabledtUserError();
    }

    @Then("OTP should be validated successfully and User Logged in to CRM Portal")
    public void otp_should_be_validated_successfully() {
    	// Write code here that turns the phrase above into concrete actions
    	throw new io.cucumber.java.PendingException();
    }

    @Then("User check or Masked and Unmasked OTP")
    public void check_masked_unmasked_otp() {
    	otpPage.checkMaskedUnMaskedOTP();
    }

    /*
     * =============================================================================
     * ======== OTP Resend functionality
     * =============================================================================
     * =========
     */
    @Then("OTP timer should start automatically")
    public void otp_timer_should_start_automatically() {
    	otpPage.verifyTimerStarted();
    }

    @Then("OTP timer should be displayed beside Resend OTP button")
    public void otp_timer_should_be_displayed() {
    	otpPage.verifyTimerVisible();
    }

    @Then("Resend OTP button should be disabled until timer completion")
    public void resend_otp_disabled() {
    	otpPage.verifyResendOtpDisabled();
    }

    @When("User waits until OTP timer expires")
    public void user_waits_until_otp_timer_expires() {
    	otpPage.waitForOtpExpiry();
    }

    @Then("Verify OTP button should be disabled after timer is completed")
    public void verify_otp_disabled() {
    	otpPage.verifyBtnOtpDisabled();
    }

    @Then("OTP Expired message should be displayed")
    public void otp_expired_message_should_be_displayed() {
    	otpPage.verifyOtpExpiredMessage();
    }

    @Then("Resend OTP button should become enabled")
    public void resend_otp_enabled() {
    	otpPage.verifyResendOtpEnabled();
    }

    @When("User clicks Resend OTP button")
    public void user_clicks_resend_otp_button() {
    	otpPage.clickResendOtp();
    }

    @Then("New OTP should be generated successfully")
    public void new_otp_generated_successfully() {
    	otpPage.verifyNewOtpGenerated();
    }

    @Then("OTP sent confirmation message should be displayed")
    public void otp_confirmation_message_displayed() {
    	otpPage.verifyOtpSentConfirmation();
    }

    @Then("Resend OTP button should be disabled again")
    public void resend_otp_disabled_again() {
    	otpPage.verifyResendOtpDisabled();
    }

    @Then("OTP timer should restart")
    public void otp_timer_should_restart() {
    	otpPage.verifyTimerRestarted();
    }

    @When("User Re-enters new OTP")
    public void user_reenter_otp() {
    	otpPage.ReEnterOtp();
    }

    /*
     * =============================================================================
     * ======== Verify invalid OTP validation
     * =============================================================================
     * =========
     */
    @When("User enters invalid OTP")
    public void user_enters_invalid_otp() {

    	otpPage.enterOtp("111111");
    }


    @When("User Enter Spaces in OTP")
    public void user_enter_spaces_in_otp() {
    	otpPage.enterOtp("      ");
    }

    @When("User Enter Short OTP")
    public void user_enter_short_otp() {
    	otpPage.enterOtp("462");

    }


    @When("User clicks Verify")
    public void user_clicks_verify() {

    	otpPage.submitOTP();
    }

    @Then("Invalid OTP error should be displayed")
    public void invalid_otp_error_should_be_displayed() {

    	otpPage.verifyInvalidOtpError();
    }

    @When("User enters {string} as new password")
    void user_enter_new_password(String passsword) {
    	loginPage.resetPassword();
    }

    /*
     * =============================================================================
     * = Password Validation
     * =============================================================================
     * =====
     */
    @Given("User enters new password of type {string}")
    public void user_enters_as_new_password(String string) {
    	forgotPasswordPage.enterInvalidPassword(string);
    }

    @When("User enters new password with {string}")
    public void user_enters_password_with(String type) {
    	forgotPasswordPage.enterValidPasswordOfType(type);
    }

    @Then("Password Guidelines should be displayed")
    public void password_guidelines_should_be_displayed() {

    	forgotPasswordPage.verifyPasswordGuidelinesDisplayed();
    }

    @Then("password reset should be rejected with {string}")
    public void password_reset_should_be_rejected_with(String validationType) {

    	forgotPasswordPage.verifyPasswordValidation(validationType);
    }

    @Then("password reset should be rejected")
    public void password_should_be_rejected_with() {

    	forgotPasswordPage.verifyPasswordValidationError();
    }

    @When("user enters {string} and {string} for Store Agent")
    public void user_enters_and_for_store_agent(String username, String password) {
    	Utils.loginToCRMPortalWithCredentials(username, password, "crm");
    }

    @When("User Search HNI\\/VIP customer {string}")
    public void user_search_hni_vip_customer(String cust) {
    	Utils.navAction(NavActionType.SEARCH, cust);
    }

    @Then("Unauthorized access msg should display")
    public void unauthorized_access_msg_should_display() {

    	Assertion.assertTrue(ValidationEngine.validatePopupMessage(SearchMsg.USER_NOT_AUTHORIZED_ACCESS_STRING),
    			"No/Invalid Error msg is displayed");
    }

}

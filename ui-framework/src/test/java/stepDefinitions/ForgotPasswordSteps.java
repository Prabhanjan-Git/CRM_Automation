package stepDefinitions;

import core.Assertion;
import db.PostPaidCrmDAO;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import model.RuntimeUser;
import pageObjects.agentonboarding.ForgotPasswordPage;
import pageObjects.agentonboarding.LoginPage;
import validation.ValidationEngine;
import validationMsg.SearchMsg;

public class ForgotPasswordSteps {
	
	ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage();
	LoginPage loginPage = new LoginPage();
	
	String tempForgotPassword;
	
	
	@Given("User is on Login page")
	public void user_is_on_login_page() {
	    
	}

	@When("User enters invalid credentials {string}")
	public void user_enters_invalid_credentials(String username) {
		loginPage.LoginWithTempPassword(username, "Password@12345");
	}

	@When("User clicks Login")
	public void user_clicks_login() {
	   
	}

	@Then("Invalid Credentials message should be displayed")
	public void invalid_credentials_message_should_be_displayed() {

	    forgotPasswordPage.verifyInvalidCredentialsMessage();
	}

	@When("User clicks Forgot Password")
	public void user_clicks_forgot_password() {

	    forgotPasswordPage.clickForgotPassword();
	}
	
	@When("User clicks Login Btn")
	public void user_clicks_login_btn() {

	    loginPage.clickLoginBtn();
	}
	
	
	@Then("User Select Non VIL USER")
	public void user_select_non_vil_user() {
	   loginPage.selectUserType("Non VIL");
;
	}

	@Then("Forgot Password page should be displayed")
	public void forgot_password_page_should_be_displayed() {

	    forgotPasswordPage.verifyForgotPasswordPageDisplayed();
	}

	@Then("User ID field should be displayed")
	public void user_id_field_should_be_displayed() {

	    forgotPasswordPage.verifyUserIdFieldDisplayed();
	}

	@Then("Search button should be disabled initially")
	public void search_button_should_be_disabled_initially() {

	    forgotPasswordPage.verifySearchButtonDisabled();
	}

	@When("User enters valid User ID {string}")
	public void user_enters_valid_user_id(String username) {

	    forgotPasswordPage.enterUserId(username);
	}
	
	@When("User enters valid User ID")
	public void user_enters_valid_user_id() {

	    forgotPasswordPage.enterUserId(RuntimeUser.getUsername());
	}

	@When("User clicks Search")
	public void user_clicks_search() {

	    forgotPasswordPage.clickResetPassword();
	}

	@Then("Security Question verification page should be displayed")
	public void security_question_verification_page_should_be_displayed() {

	    forgotPasswordPage.verifySecurityQuestionPageDisplayed();
	}

	@When("User enters correct answer for security question 1")
	public void user_enters_correct_answer_for_security_question_1() {

	    forgotPasswordPage.answerSecurityQuestion1();
	}

	@When("User enters correct answer for security question 2")
	public void user_enters_correct_answer_for_security_question_2() {
		
	    forgotPasswordPage.answerSecurityQuestion2();
	}


	@Then("Password reset request should be created successfully")
	public void password_reset_request_should_be_created_successfully() {

	    forgotPasswordPage.verifyPasswordResetRequestCreated();
	}

	@Then("Password reset success message should be displayed")
	public void password_reset_success_message_should_be_displayed() {

	    forgotPasswordPage.verifyPasswordResetSuccessMessage();
	}
//
//	@Then("User should be redirected to Login page")
//	public void user_should_be_redirected_to_login_page() {
//
//	    forgotPasswordPage.verifyRedirectedToLoginPage();
//	}
	
	@Then("User Fetch Password From DB {string}")
	public void user_fetch_password_from_db(String username) {

		tempForgotPassword = PostPaidCrmDAO.getTempPassword(username.toLowerCase());
		Assertion.assertTrue(!tempForgotPassword.isEmpty(), "Failed to load password from db");
	    
	}

	@When("User login with user id and temp Password {string}")
	public void user_login_with_user_id_and_temp_password(String username) {
		loginPage.LoginWithTempPassword(username, tempForgotPassword);
	}
	
	
	@When("User login with user id and new Password {string}")
	public void user_login_with_user_id_and_new_password(String username) {
		forgotPasswordPage.loginWithNewPassword(username);
	}

	@Then("User should redirect to change password")
	public void user_should_redirect_to_change_password() {
		
	}
	
	
	@Given("User create new password")
	public void user_create_new_password() {
		forgotPasswordPage.resetPassword();
	}
	
	@When("user enters security answer")
	public void user_enters_security_answer() {
		forgotPasswordPage.userEnterKBA();
	}
	
	
	@Then("Invalid user name message should display")
	public void invalid_user_name_message_should_display() {
	    Assertion.assertTrue(forgotPasswordPage.isInvalidUsernameMsgDisplayed(), "No error msg is displayed");
	}
	
	@Then("Disabled user name message should display")
	public void Disabled_user_name_message_should_display() {
	    Assertion.assertTrue(ValidationEngine.validateErrorMessage(SearchMsg.ACCOUNT_DISABLED), 
	    "No error msg is displayed");
	}
	
//	@When("User enters new password of type {string}")
//	public void user_enters_as_new_password(String type) {
//
//	    forgotPasswordPage.enterInvalidPassword(type);
//	}
}

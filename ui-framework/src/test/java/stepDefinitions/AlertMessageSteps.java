package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AdminObject;
import pageObjects.AlertMessagObject;
import pageObjects.agentonboarding.HomePage;
import utils.Constants;
import utils.FileUploadUtils;
import utils.Utils;

public class AlertMessageSteps {

	AlertMessagObject alert = new AlertMessagObject();
	AdminObject admin = new AdminObject();
	
	@And("User navigates to Alert Message Configuration")
  	public void user_navigates_alert_message_config() {
  		admin.navigateToAlertMessageConfiguration();
  		
  	}
  	
  	@When("User Upload AlertMsg file")
	public void user_upload_file() {
		
  		alert.uploadAlertFile();
  		
	}
  	
  	@And("User clicks on Upload button")
  	public void file_is_ready_to_submit() throws InterruptedException {
  		alert.uploadButton();
  		Thread.sleep(2000);
  		
  	}
  	
  	@When("is Modal is Displayed")
  	public void is_modal_displayed() {
  		Assert.assertTrue(alert.isModalDisplayed());
  	}
  	
  	@Then("is file uploaded in process")
  	public void is_file_uploaded_in_process() {
  		Assert.assertTrue(alert.isFileUploadedProgress());
  	}
  	
  	@Then("is file uploaded")
  	public void is_file_uploaded() {
  		Assert.assertTrue(alert.isFileUploaded());
  	}
  	 
  	@When("Close the pop-up")
  	public void close_the_pop_up() {
  		alert.closePopUp();
  	}
  	
  	@And("User navigates to Alert Message Checker view")
	public void user_navigates_checker_view() {
		admin.clickBackButton();
		admin.clickBackButton();
		admin.navigateToAlertMessageChecker();
	}
  	
  	
}

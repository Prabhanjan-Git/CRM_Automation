package stepDefinitions;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.Customer360Page;

public class Customer360Steps {

	Customer360Page customerObj = new Customer360Page();
	
	
	/*
	 * ===============================================================================================================
	 * 									Verify customer communication history
	 * ===============================================================================================================
	 */
	@When("User opens Customer Communication section")
	public void user_opens_customer_communication_section() {
		customerObj.openCustCommunicationSection();
	}

	@Then("SMS communication history should be displayed")
	public void sms_communication_history_should_be_displayed() {
	    
	}

	@Then("Email communication history should be displayed")
	public void email_communication_history_should_be_displayed() {
	    
	}

	/*
	 *
	 * =====================================================================================================
	 * 					Verify that the user is able to access and obtain a token
	 * =======================================================================================================
	 */

	@When("User click on Token Button")
	public void user_click_token() {
	    customerObj.openTokenManagement();
	}

	@And("Click on Get New Token")
	public void get_new_token() {
	    customerObj.clickGetNewToken();
	}

	@Then("Token number should display")
	public void is_token_visble() {
	    Assert.assertTrue(
	            customerObj.isTokenNumberVisible(),
	            "Token number is not displayed after clicking Get New Token"
	    );
	}

	@And("User clicks on SR button")
	public void user_clicks_SR_button() {
		customerObj.clickServiceRequest();
	}

	@Then("User verify SR Displayed")
	public void user_verify_SR_displayed() {
		Assert.assertTrue(customerObj.isSRDisplayed());
	}

	@And("User clicks on IR button")
	public void user_clicks_IR_button() {
		customerObj.clickInteractionHistory();
	}

	@Then("User verify IR Displayed")
	public void user_verify_IR_displayed() {
		Assert.assertTrue(customerObj.isIRDisplayed());
	}

	@And("User details are present")
	public void user_details_visible() {
		Assert.assertTrue(customerObj.isUserDetailsVisible());

	}

	@And("Widgets are present")
	public void is_widget_visible() {
		Assert.assertTrue(customerObj.isWidgetDisplayed());
	}

	/*
	 * Steps Verify that the Last 5 Orders section is displayed on the Agent
	 * Dashboard
	 */

	@And("User navigate to Order Tab")
	public void user_navigate_to_order_tab() {
		customerObj.clickOrder();
	}

	@Then("Order is displayed")
	public void is_order_displayed() {

	}
	
}

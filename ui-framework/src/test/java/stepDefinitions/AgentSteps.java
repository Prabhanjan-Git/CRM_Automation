package stepDefinitions;

import core.Assertion;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import model.RuntimeUser;
import pageObjects.AdminObject;
import pageObjects.AgentObject;


public class AgentSteps {


    private AgentObject agentPage = new AgentObject();
    private AdminObject admin = new AdminObject();

	String previousLoginTime;

	@Then("Agent details should be displayed")
	public void agent_details_should_be_displayed() {

	    agentPage.isAgentDetailsDisplayed();
	}

	/*
	 * =============================================================================================================
	 *                          Verify User can able to search details by entering valid number
	 * ============================================================================================================
	 */
	

	@When("User search a number by entering valid number")
	public void user_search_a_number_by_entering_valid_number() {
		agentPage.userEnterNumberToSearch();
	}

	@Then("user can view the details")
	public void user_can_view_the_details() {
	   
	}
	
	@When("User clicks on admin page {int}")
	public void user_clicks_on_admin_page(Integer int1) {
		admin.clickOnAdmin();
	    // Write code here that turns the phrase above into concrete actions
	   
	}

	@Then("User click on Bulk and Bulk SR Creation")
	public void user_click_on_bulk_and_bulk_sr_creation() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("Click on Browse and upload the excel file")
	public void click_on_browse_and_upload_the_excel_file() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	
 
  
   
}

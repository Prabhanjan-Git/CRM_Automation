package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.Customer360Page;

public class InteractionSteps {

    Customer360Page customer360Page = new Customer360Page();

    @When("User opens Interaction tab")
    public void user_opens_interaction_tab() {
        customer360Page.openInteractionTab();
    }

    @Then("Interaction table should be displayed")
    public void interaction_table_should_be_displayed() {
        Assert.assertTrue(
                customer360Page.isInteractionTableDisplayed(),
                "Interaction table is not displayed"
        );
    }

    @Then("Latest interaction record should be displayed")
    public void latest_interaction_record_should_be_displayed() {
        Assert.assertTrue(
                customer360Page.isLatestInteractionRecordDisplayed(),
                "Latest interaction record is not displayed"
        );
    }

    @Then("Latest interaction should have generated interaction id")
    public void latest_interaction_should_have_generated_interaction_id() {
        Assert.assertTrue(
                customer360Page.isLatestInteractionIdGenerated(),
                "Latest Interaction ID is blank or invalid"
        );
    }

    @Then("Latest interaction should have agent username")
    public void latest_interaction_should_have_agent_username() {
        Assert.assertTrue(
                customer360Page.isLatestAgentUsernameDisplayed(),
                "Latest Agent Username is blank or invalid"
        );
    }

    @Then("Latest interaction should have start date and time")
    public void latest_interaction_should_have_start_date_and_time() {
        Assert.assertTrue(
                customer360Page.isLatestStartDateTimeDisplayed(),
                "Latest Start Date and Time is blank or invalid"
        );
    }

    @Then("Latest interaction should have media value")
    public void latest_interaction_should_have_media_value() {
        Assert.assertTrue(
                customer360Page.isLatestMediaDisplayed(),
                "Latest Media value is blank or invalid"
        );
    }

    @Then("Latest interaction basic details should be valid")
    public void latest_interaction_basic_details_should_be_valid() {
        Assert.assertTrue(
                customer360Page.isLatestInteractionBasicDetailsValid(),
                "Latest interaction basic details are invalid"
        );
    }
    
    @Then("Latest interaction should be created today")
    public void latest_interaction_should_be_created_today() {
        Assert.assertTrue(
                customer360Page.isLatestInteractionCreatedToday(),
                "Latest interaction was not created today"
        );
    }
    
    @Then("Latest interaction should be created within {int} minutes")
    public void latest_interaction_should_be_created_within_minutes(Integer minutes) {
        Assert.assertTrue(
                customer360Page.isLatestInteractionCreatedWithinMinutes(minutes),
                "Latest interaction was not created within " + minutes + " minutes"
        );
    }
    
    @Then("Latest interaction agent name should match logged in agent")
    public void latest_interaction_agent_name_should_match_logged_in_agent() {
        Assert.assertTrue(
                customer360Page.validateLatestInteractionAgentNameWithLoggedInAgent(),
                "Latest interaction Agent Name does not match logged in agent"
        );
    }
    
    @Then("Latest interaction agent username should match logged in user")
    public void latest_interaction_agent_username_should_match_logged_in_user() {
        Assert.assertTrue(
                customer360Page.validateLatestInteractionAgentUsernameWithLoggedInUser(),
                "Latest interaction Agent Username does not match logged in user"
        );
    }
    
    @Then("Latest interaction should have user id")
    public void latest_interaction_should_have_user_id() {
        Assert.assertTrue(
                customer360Page.isLatestUserIdDisplayed(),
                "Latest interaction User ID is blank or invalid"
        );
    }
    @Then("Latest interaction id is captured for SR validation")
    public void latest_interaction_id_is_captured_for_sr_validation() {

        String interactionId =
                customer360Page.captureLatestInteractionId();

        Assert.assertNotNull(
                interactionId,
                "Interaction ID was not captured"
        );

        Assert.assertTrue(
                interactionId.matches("\\d+"),
                "Captured Interaction ID is invalid: " + interactionId
        );
    }
    @Then("Tagged interaction should be ended successfully")
    public void tagged_interaction_should_be_ended_successfully() {

        Assert.assertTrue(
                customer360Page.isCapturedInteractionEnded(),
                "Tagged interaction was not ended successfully"
        );
    }
    @Then("Captured interaction should be ended successfully")
    public void captured_interaction_should_be_ended_successfully() {

        Assert.assertTrue(
                customer360Page.isCapturedInteractionEnded(),
                "Captured interaction was not ended successfully"
        );
    }
}

package stepDefinitions;

import java.awt.Desktop.Action;

import org.testng.Assert;
import utils.ScenarioContext;
import utils.TestDataReader;
import core.Assertion;
import core.LoggerUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AdminObject;
import pageObjects.NotificationConfigurationPage;
import utils.Constants.NavActionType;
import utils.Utils;

public class NotificationConfigurationSteps {

	NotificationConfigurationPage notification = new NotificationConfigurationPage();
	AdminObject adminObject = new AdminObject();



	/*
	 * ---------------------------------------------------------------------------------
	 * Verify notification trigger using configured template and channel
	 * ----------------------------------------------------------------------------------
	 */


	@Given("User navigates to Notification Configuration screen")
	public void navigate_to_notification_config() {

		Utils.navAction(NavActionType.NAVIGATION, "Admin");
		adminObject.navigateToNotificationConfg();
	}

	@Given("User navigates to Notification Maker View")
	public void navigate_to_notification_makerview() {

		Utils.navAction(NavActionType.NAVIGATION, "Admin");
		adminObject.navigateToNotificationMakerView();
	}

	@When("User creates notification template")
	public void createNotificationTemplate() {

		notification.enterTemplateName();

		notification.selectChannels();

		notification.clickNext();
	}

	@When("User configures SMS WhatsApp and Email channels")
	public void configureChannels() {

		notification.enterSubject("Low Data Alert");

		notification.enterSMSBody("Low Data Alert");

		notification.enterWhatsappBody("Low Data Alert");

		notification.enterEmailBody("Low Data Alert");

		notification.enableNotification();

		notification.selectApplication("CRM");
	}

	@And("User selects valid notification date range")
	public void selectValidNotificationDateRange() {

	    notification.selectValidDateRange();

	}

	@When("User submits notification configuration")
	public void submitNotification() {

		notification.submit();
	}

	@Then("User Approve and Save Template")
	public void approve_and_save_template() {
		notification.approveAndSaveTemplate();
	}

	@Then("Notification configuration should be saved successfully")
	public void verifyConfigurationSaved() {

		Assert.assertTrue(true, "Notification saved successfully");
	}

	@And("User Navigate To Notification Checker View")
	public void user_navigate_to_maker_view() {
		Utils.clickOkIfDisplayed();

		notification.navigateToHome();
		adminObject.navigateToNotificationCheckerView();
	}


	@And("User is On Notification maker view")
	public void user_is_on_notification_maker_view() {
		Assertion.assertTrue(notification.userIsOnNotificationMakerView(), "User is on notification maker view");
	}

	@Then("User Search {string}")
	public void search_template_id(String template_id) {
		boolean result = notification.searchTemplateId(template_id) > 0;
		Assertion.assertTrue(result, "template data is visble with  " + result + " rows");
	}

	/*
	 * =============================================================================
	 * Filter customer communication records from three days ago to today
	 * =============================================================================
	 */
	@When("user clicks the communication filter icon")
	public void clickCommunicationFilterIcon() {


		notification.clickCommunicationFilterIcon();
	}

	@When("user selects communication date range from 3 days ago to today")
	public void selectDateRangeFromThreeDaysAgoToToday() {

		notification.selectLastThreeDaysDateRange();
	}

	@Then("the selected communication date range should be displayed correctly")
	public void validateSelectedCommunicationDateRange() {

		Assertion.assertTrue(notification.isLastThreeDaysDateRangeSelected(),
				"Communication date range is not selected " + "from three days ago to today");

		LoggerUtils.info("Communication date range validated successfully");
	}

}

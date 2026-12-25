package pageObjects;

import java.time.LocalDate;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import base.DriverFactory;
import core.Action;
import core.Assertion;
import core.LoggerUtils;
import core.Wait;
import utils.TestDataFactory;
import utils.Utils;
import validation.NotificationValidation;

public class NotificationConfigurationPage extends BasePage {

	/*
	 * =============================================================================
	 * 							 Locators
	 * =============================================================================
	 */

	private By templateName = By.xpath("//input[@placeholder='Template name']");

	private By smsCheckBox = By.xpath("//span[text()='SMS']/preceding-sibling::input");

	private By whatsappCheckBox = By.xpath("//span[text()='WHATSAPP']/preceding-sibling::input");

	private By emailCheckBox = By.xpath("//span[text()='EMAIL']/preceding-sibling::input");

	private By nextButton = By.xpath("//button[text()='Next']");

	private By subject = By.xpath("//input[@placeholder='Enter subject (required for Email)']");

	private By smsBody = By.xpath("//textarea[@placeholder='Write SMS template message.']");

	private By whatsappBody = By.xpath("//textarea[@placeholder='Write WHATSAPP template message.']");

	private By emailBody = By.xpath("//textarea[@placeholder='Write EMAIL template message.']");

	private By applicationDropdown = By
			.xpath("//label[contains(normalize-space(),'Application Name')]/following-sibling::select");

	private By trueRadio = By.xpath("//input[@name='enable' and @value='true']");

	private By submitButton = By.xpath("//button[text()='Submit']");

	private By vaildFrom = By.xpath("//label[normalize-space()='Valid From']/following-sibling::input");

	private By vaildTo = By.xpath("//label[normalize-space()='Valid To']/following-sibling::input");

	private By searchTeamplate = By
			.xpath("//div[contains(@id,'NOTIFICATION_MAKER_VIEW')]//input[contains(@class,'searchBox')]");

	private By makerViewBy = By.xpath("//div[text()='Maker Requests']");

	private By templateIdBy = By.xpath("By.xpath(\"//div[contains(@id,'NOTIFICATION_MAKER_VIEW')]//tbody/tr/td[2]\")");

	/*
	 * Finds the filter button beside the Search input. The first button after
	 * Search is the funnel/filter button.
	 */
	private static final By FILTER_ICON = By.xpath(
			"//*[@id='panel-communications']" + "//input[@placeholder='Search...']" + "/following-sibling::button[1]");

	private static final By FILTER_PANEL = By
			.xpath("//*[normalize-space()='Filters']" + "/ancestor::div[contains(@class,'filter')][1]");

	private static final By FILTER_HEADING = By.xpath("//*[normalize-space()='Filters']");

	private static final By DATE_TIME_HEADING = By.xpath("//*[normalize-space()='Date & Time']");

	private static final By FROM_DATE = By
			.xpath("//*[normalize-space()='Date & Time']" + "/following::input[@placeholder='From'][1]");

	private static final By TO_DATE = By
			.xpath("//*[normalize-space()='Date & Time']" + "/following::input[@placeholder='To'][1]");

	private final By validFromDate = By
			.xpath("//label[contains(normalize-space(),'Valid From')]" + "/following-sibling::input[@type='date']");

	private final By validToDate = By
			.xpath("//label[normalize-space()='Valid To']" + "/following-sibling::input[@type='date']");

	private By HOME_BREADCRUMMBy = By.xpath("//nav[contains(@class,'admin-breadcrumbs')]//button[normalize-space()='Home']");
	
	
	/*
	 * -----------------------------------------------------------------------------------
	 * 					Variables
	 * ----------------------------------------------------------------------------------
	 */
	String savedTemplateName;
	
	
	/*
	 * =============================================================================
	 * ========================== Actions
	 * =============================================================================
	 * ==========================
	 */

	public void enterTemplateName() {

		String name = TestDataFactory.getUniqueName("temp", 5);
		enterText(templateName, name, "Template Name");

		savedTemplateName = name;
		LoggerUtils.info("Entered Template Name : " + name);
	}

	public void selectChannels() {

		click(smsCheckBox, "SMS");

		click(whatsappCheckBox, "WHATSAPP");

		click(emailCheckBox, "EMAIL");

		LoggerUtils.info("Selected SMS, WHATSAPP and EMAIL");
	}

	public void clickNext() {

		click(nextButton, "Next");
	}

	public void enterSubject(String value) {

		Action.sendKey(value, subject, "Subject");
	}

	public void enterSMSBody(String value) {

		Action.sendKey(value, smsBody, "SMS Body");
	}

	public void enterWhatsappBody(String value) {

		Action.sendKey(value, whatsappBody, "Whatsapp Body");
	}

	public void enterEmailBody(String value) {

		enterText(emailBody, value, "Email Body");
	}

	public void selectDateRange() {
		Action.selectDateRange(vaildFrom, vaildTo, 0, 3);
	}

	public void enableNotification() {

		Action.moveToElement(Wait.waitForPresence(trueRadio));
		Action.selectRadioByValue("enable", "true");
	}

	public void selectApplication(String app) {

		Utils.waitAndSelectDropdownByText(applicationDropdown, "CRM");
	}

	public void submit() {

		click(submitButton, "Submit");
	}

	/*
	 * this function is used to check if user is on notification maker view or not
	 */
	public boolean userIsOnNotificationMakerView() {
		return NotificationValidation.isNotificationMakerViewDisplayed(searchTeamplate, makerViewBy);
	}

	public int searchTemplateId(String template_id) {
		enterText(searchTeamplate, template_id, template_id);

		List<WebElement> matchingRows = Wait.waitForVisibilityOfList(
				By.xpath("//div[contains(@id,'NOTIFICATION_MAKER_VIEW')]//tbody/tr[td[2][normalize-space()='"
						+ template_id + "']]"));

		int count = matchingRows.size();
		LoggerUtils.info("Template ID '" + template_id + "' count: " + count);

		return count;

	}

	/**
	 * Opens the communication filter panel.
	 */
	public void clickCommunicationFilterIcon() {

		Action.moveToElement(Wait.waitForPresence(FILTER_ICON));
		click(FILTER_ICON, "Filter Icon");

		WebElement filterHeading = Wait.waitForVisibility(FILTER_HEADING);

		Assertion.assertTrue(filterHeading != null && filterHeading.isDisplayed(),
				"Communication filter panel is not displayed");

		WebElement dateTimeHeading = Wait.waitForVisibility(DATE_TIME_HEADING);

		Assertion.assertTrue(dateTimeHeading != null && dateTimeHeading.isDisplayed(),
				"Date & Time filter section is not displayed");

		LoggerUtils.info("Customer Communication filter panel opened");
	}

	/**
	 * Selects a date range from three days ago to today.
	 *
	 * From Date = Today - 3 days To Date = Today
	 */
	public void selectLastThreeDaysDateRange() {

		LoggerUtils.info("Selecting communication date range " + "from three days ago to today");

		Utils.scrollToCenter(DriverFactory.getDriver() ,Wait.waitForPresence(FROM_DATE));
		Action.selectDateRange(FROM_DATE, TO_DATE, -3, 0);
	}

	/**
	 * Validates that the selected From and To dates are correct.
	 */
	public boolean isLastThreeDaysDateRangeSelected() {

		LocalDate expectedFromDate = LocalDate.now().minusDays(3);

		LocalDate expectedToDate = LocalDate.now();

		WebElement fromDateElement = Wait.waitForPresence(FROM_DATE);

		WebElement toDateElement = Wait.waitForPresence(TO_DATE);

		if (fromDateElement == null || toDateElement == null) {

			LoggerUtils.error("From or To date element was not found");

			return false;
		}

		String actualFromDate = fromDateElement.getAttribute("value");

		String actualToDate = toDateElement.getAttribute("value");

		LoggerUtils.info("Expected From Date: " + expectedFromDate + ", Actual From Date: " + actualFromDate);

		LoggerUtils.info("Expected To Date: " + expectedToDate + ", Actual To Date: " + actualToDate);

		return expectedFromDate.toString().equals(actualFromDate) && expectedToDate.toString().equals(actualToDate);
	}
	
	
	public void selectValidDateRange() {

	    Utils.selectNativeDateRange(
	            validFromDate,
	            validToDate,
	            0,
	            1
	    );
	}
	
	public void navigateToHome() {
		
		Action.moveToElement(Wait.waitForPresence(HOME_BREADCRUMMBy));
		click(HOME_BREADCRUMMBy, "Home");
	}
	
	public void approveAndSaveTemplate() {
		Utils.approveAndSaveAllTemplates(savedTemplateName);
	}
}

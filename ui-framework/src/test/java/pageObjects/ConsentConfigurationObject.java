package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

import core.Action;
import core.LoggerUtils;
import core.Wait;
import utils.Utils; // where your selectFromInputDropdown exists

public class ConsentConfigurationObject {

	private WebDriver driver = base.DriverFactory.getDriver();

	/*
	 * ============================================================ Locators
	 * ============================================================
	 */

	// ✅ Category
	private By enquiryRadio = By.xpath("//label[.//text()='ENQUIRY']");
	private By requestRadio = By.xpath("//label[.//text()='REQUEST']");
	private By complaintRadio = By.xpath("//label[.//text()='COMPLAINT']");

	// ✅ Dropdown-like inputs (React)
	private By typeInput = By.xpath("//label[text()='Type ']/following::input[1]");
	private By subTypeInput = By.xpath("//label[text()='Sub-Type ']/following::input[1]");
	private By dff1Input = By.xpath("//label[text()='Dff1 ']/following::input[1]");

	// ✅ Select dropdowns
	private By consentType = By.xpath("//label[text()='Consent Type ']/following::select[1]");
	private By circleDropdown = By.xpath("//label[text()='Circle ']/following::select");

	// ✅ Inputs
	private By consentName = By.xpath("//label[text()='Consent Name ']/following::input[1]");
	private By primaryYes = By.xpath("//label[normalize-space()='YES']//input[@name='primaryNumber']");
	private By secondaryYes = By.xpath("//label[normalize-space()='YES']//input[@name='secondaryNumber']");

	private By positiveConsent = By.xpath("//label[text()='Positive Consent ']/following::input[1]");
	private By negativeConsent = By.xpath("//label[text()='Negative Consent ']/following::input[1]");
	private By templateInput = By.xpath("//label[text()='Template Name']/following::input[1]");

	private By effectiveFrom = By.xpath("//label[text()='Effective From ']/following::input[1]");
	private By effectiveTo = By.xpath("//label[text()='Effective To ']/following::input[1]");
	private By tatDays = By.xpath("//label[contains(text(),'Tat')]/following::input[1]");

	private By channelsInput = By.xpath("//label[text()='Channels']/following::input[1]");

	private By enableYes = By
			.xpath("//input[@name='enable' and @checked or following-sibling::text()[contains(.,'Yes')]]");

	private By submitBtn = By.xpath("//button[text()='Submit']");

	/*
	 * ============================================================ Actions
	 * ============================================================
	 */

	public void selectCategory(String category) {
		LoggerUtils.info("Selecting category: " + category);

		switch (category.toUpperCase()) {
		case "ENQUIRY":
			Wait.waitForClickability(enquiryRadio).click();
			break;
		case "REQUEST":
			Wait.waitForClickability(requestRadio).click();
			break;
		case "COMPLAINT":
			Wait.waitForClickability(complaintRadio).click();
			break;
		default:
			LoggerUtils.error("Invalid category: " + category);
			throw new RuntimeException("Invalid category");
		}
	}

	public void selectType(String type) {
		LoggerUtils.info("Selecting Type: " + type);
		Utils.selectFromInputDropdown(typeInput, type);
	}

	public void selectSubType(String subType) {
		LoggerUtils.info("Selecting SubType: " + subType);
		Utils.selectFromInputDropdown(subTypeInput, subType);
	}

	public void selectDff1(String dff1) {
		LoggerUtils.info("Selecting DFF1: " + dff1);
		Utils.selectFromInputDropdown(dff1Input, dff1);
	}

	public void selectConsentType(String value) {
		LoggerUtils.info("Selecting Consent Type: " + value);
		new Select(Wait.waitForVisibility(consentType)).selectByVisibleText(value);
	}

	public void selectCircle(String circle) {
		LoggerUtils.info("Selecting Circle: " + circle);
		new Select(Wait.waitForVisibility(circleDropdown)).selectByVisibleText(circle);
	}

	public void enterConsentName(String name) {
		LoggerUtils.info("Entering Consent Name: " + name);
		WebElement el = Wait.waitForVisibility(consentName);
		el.clear();
		el.sendKeys(name);
	}

	public void selectPrimary(boolean value) {
		LoggerUtils.info("Selecting Primary: " + value);
		if (value)
			Wait.waitForClickability(primaryYes).click();
	}

	public void selectSecondary(boolean value) {
		LoggerUtils.info("Selecting Secondary: " + value);
		if (value)
			Wait.waitForClickability(secondaryYes).click();
	}

	public void enterPositiveConsent(String value) {

	    LoggerUtils.info("Entering Positive Consent: " + value);

	    WebElement el = Wait.waitForVisibility(positiveConsent);

	    el.click(); // ensure focus

	    // ✅ Select all and delete existing value (React-safe)
	    el.sendKeys(Keys.CONTROL + "a");
	    el.sendKeys(Keys.DELETE);

	    // ✅ Now send correctly formatted value
	    el.sendKeys(value);
	}

	public void enterNegativeConsent(String value) {

	    LoggerUtils.info("Entering Negative Consent: " + value);

	    WebElement el = Wait.waitForVisibility(negativeConsent);

	    el.click();

	    el.sendKeys(Keys.CONTROL + "a");
	    el.sendKeys(Keys.DELETE);

	    el.sendKeys(value);
	}


	public void selectTemplate(String template) {
		LoggerUtils.info("Selecting Template: " + template);
		Utils.selectFromInputDropdown(templateInput, template);
	}

	public void setEffectiveDates(String from, String to) {
		LoggerUtils.info("Setting Effective Dates");

		Wait.waitForVisibility(effectiveFrom).sendKeys(from);
		Wait.waitForVisibility(effectiveTo).sendKeys(to);
	}

	public void enterTatDays(String tat) {
		LoggerUtils.info("Entering TAT Days: " + tat);
		WebElement el = Wait.waitForVisibility(tatDays);
		el.clear();
		el.sendKeys(tat);
	}

	public void selectChannels(String channel) {
		LoggerUtils.info("Selecting Channel: " + channel);
		Utils.selectFromInputDropdown(channelsInput, channel);
	}

	public void clickSubmit() {
		LoggerUtils.info("Clicking Submit button");
		Wait.waitForClickability(submitBtn).click();
	}
	
	public void selectYesEnable(boolean value) {
		LoggerUtils.info("Selecting Enable: " + value);
		if (value)
			Wait.waitForClickability(enableYes).click();
	}
	/*
	 * ============================================================ High-level
	 * method (FULL FORM FLOW)
	 * ============================================================
	 */

	public void fillConsentForm() {

		selectCategory("ENQUIRY");

		selectType("Channel Assistance");
		selectSubType("Digital");
		selectDff1("Mobile Vi App");

		selectConsentType("SMS");
		selectCircle("Delhi");

		enterConsentName("TestConsent_" + System.currentTimeMillis());

		selectPrimary(true);
		selectSecondary(true);

		enterPositiveConsent("Yes");
		enterNegativeConsent("No");

		setEffectiveDates("10-05-2026", "15-05-2026");

		enterTatDays("2");

		selectChannels("CRM");
		
		Action.clickAnyWhere(driver, 0, 0);
		
		selectYesEnable(true);

		clickSubmit();
	}
}

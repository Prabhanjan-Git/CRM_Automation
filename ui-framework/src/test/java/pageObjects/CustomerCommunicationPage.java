package pageObjects;

import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

import javax.xml.xpath.XPath;
import base.PinPukCommunicationContext;
import java.time.Duration;
import java.time.LocalDateTime;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.StaleElementReferenceException;

import org.openqa.selenium.support.ui.WebDriverWait;

import org.apache.commons.io.filefilter.FalseFileFilter;
import org.apache.commons.io.filefilter.TrueFileFilter;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import base.BasePage;
import base.DriverFactory;
import core.Action;
import core.LoggerUtils;
import core.Wait;
import core.exceptions.UIException;
import io.cucumber.java.en.When;
import utils.Utils;
import validation.NotificationValidation;
import validation.ValidationEngine;

public class CustomerCommunicationPage extends BasePage {

	/*
	 * =============================================================================
	 * == Locators
	 * =============================================================================
	 *
	 *
	 */
	private By communicationTab = By.xpath("//span[normalize-space()='Communication']");

	private By activityHisoryTab = By.xpath("//span[normalize-space()='Activity History']");

	
	private By smsTab = By.xpath("//button[normalize-space()='SMS']");

	private By emailTab = By.xpath("//button[contains(.,'MAIL')]");

	private By whatsappTab = By.xpath("//button[contains(.,'WhatsApp')]");

	private By sendSMSTab = By.xpath("//button[contains(.,'Push SMS')]");

	private By sendEmailTab = By.xpath("//button[contains(.,'Push eMail')]");

	private By accessDenied = By.xpath("//h5[contains(text(),'Access Denied')]");

	private By smsCommunicationTable = By.xpath("//h6[contains(text(),'SMS Communication')]");

	private By emailCommunicationTable = By.xpath("//*[contains(text(),'Email Communication')]");

	private By whatsappCommunicationTable = By.xpath(
			"//h6[normalize-space()='Whatsapp Communication']/ancestor::div[contains(@class,'card-header')]//button[1]");

	private By searchTemp = By.xpath(
			"//h6[normalize-space()='Push SMS Templates']/ancestor::div[contains(@class,'card-header')]//input[contains(@id,'pref-search')]");

	private By sendSmsButton = By
			.xpath("//button[contains(@class,'push-sms-send-btn') and normalize-space()='Send SMS']");

	private By srNumberInput = By.xpath("//input[contains(@placeholder,'Enter SR Number')]");

	private By pushSmsButton = By.id("emailActionBtn");

	private static final By PUSH_SMS_SUCCESS_POPUP = By.cssSelector("div.push-sms-success-body.modal-body");

	private static final By SUCCESS_MESSAGE = By.cssSelector(".push-sms-success-body .push-sms-success-message");

	private static final By OK_BUTTON = By.cssSelector(".push-sms-success-body " + "button.push-sms-success-ok-btn");

	private By ROW_ELEMENT_DATA = By.xpath("//table//tbody/tr/td[3]");

	private final By pushSmsPopup = By.cssSelector(".push-sms-modal-body");

	private final By smsTemplate = By.cssSelector(".push-sms-template-box");

	private final By smsPreview = By.cssSelector(".push-sms-preview-box");

	private final By smsSearch = By.xpath("//h6[normalize-space()='SMS Communication']"
			+ "/ancestor::div[contains(@class,'card-header')]" + "//input[@placeholder='Search...']");

	private final By emailSearch = By.xpath("//h6[normalize-space()='Email Communication']" + "/ancestor::div"
			+ "[contains(concat(' ',normalize-space(@class),' '),' card ')][1]" + "//input[@placeholder='Search...']");

	private final By emailRows = By.xpath("//h6[normalize-space()='Email Communication']" + "/ancestor::div"
			+ "[contains(concat(' ',normalize-space(@class),' '),' card ')][1]" + "//tbody/tr[td[not(@colspan)]]");

	private final By smsRows = By.xpath("//h6[normalize-space()='SMS Communication']" + "/ancestor::div"
			+ "[contains(concat(' ',normalize-space(@class),' '),' card ')][1]" + "//tbody/tr[td[not(@colspan)]]");

	private final By emailNoDataMessage = By.xpath("//h6[normalize-space()='Email Communication']" + "/ancestor::div"
			+ "[contains(concat(' ',normalize-space(@class),' '),' card ')][1]"
			+ "//tbody//td[normalize-space()='No data found']");

	private final By smsNoDataMessage = By.xpath("//h6[normalize-space()='SMS Communication']" + "/ancestor::div"
			+ "[contains(concat(' ',normalize-space(@class),' '),' card ')][1]"
			+ "//tbody//td[normalize-space()='No data found']");

	private final By ENTER_SR = By.xpath("//input[@placeholder='Enter SR Number (e.g. MUM-S00000002251)']");

	private final By communicationTableRows = By.xpath(
	        "//table//tbody/tr"
	);

	private String matchedPinPukCommunicationReference;

	/*
	 * ================== DropDown
	 * Locator================================================================
	 */
	private final By emailCategoryDropdown = By
			.xpath("//label[normalize-space()='Email Category:']" + "/following-sibling::select");

	private final By smsCategoryDropdown = By
			.xpath("//label[normalize-space()='SMS Category:']" + "/following-sibling::select");

	private final By smsTextCells = By.xpath("//h6[normalize-space()='SMS Communication']" + "/ancestor::div"
			+ "[contains(concat(' ',normalize-space(@class),' '),' card ')][1]" + "//tbody/tr/td[4]");

	/*
	 * =============================================================================
	 * Variables
	 * ============================================================================
	 */
	private String sentSmsMessage;

	/*
	 * =============================================================================
	 * Actions
	 * =============================================================================
	 *
	 */

	public void openCommunicationTab() {
		Action.moveToElement(Wait.waitForVisibility(communicationTab));

		click(communicationTab, "Communication Tab");

	}
	
	public void activityHisoryTab() {
		Action.moveToElement(Wait.waitForVisibility(activityHisoryTab));

		click(communicationTab, "Communication Tab");

	}

	public void selectCommunicationMode(String mode) {

		LoggerUtils.info("executing mode " + mode);

		switch (mode.toUpperCase()) {

		case "SMS":
			Action.moveToElement(Wait.waitForVisibility(smsTab));
			click(smsTab, "SMS Tab");
			break;

		case "EMAIL":
			Action.moveToElement(Wait.waitForVisibility(emailTab));
			click(emailTab, "Email Tab");
			break;

		case "WHATSAPP":
			Action.moveToElement(Wait.waitForVisibility(whatsappTab));
			click(whatsappTab, "Whatsapp Tab");
			break;

		case "SEND SMS":
			Action.moveToElement(Wait.waitForVisibility(sendSMSTab));
			click(sendSMSTab, "Send SMS");
			break;

		case "SEND EMAIL":
			Action.moveToElement (Wait.waitForVisibility(sendEmailTab));
			click(sendEmailTab, "Send Email");
			break;

		default:

			throw new UIException("Invalid Communication Mode : " + mode);
		}

		LoggerUtils.info("Selected Communication Mode : " + mode);
	}

	public boolean isAccessDenied() {

		return Wait.waitForInVisibility(accessDenied);
	}

	public boolean isCommunicationHistoryVisible(String mode) {

		switch (mode.toUpperCase()) {

		case "SMS":
			Action.moveToElement(Wait.waitForVisibility(smsCommunicationTable));
			return Wait.isElementPresent(smsCommunicationTable);

		case "EMAIL":
			Action.moveToElement(Wait.waitForVisibility(emailCommunicationTable));
			return Wait.isElementPresent(emailCommunicationTable);

		case "WHATSAPP":
			Action.moveToElement(Wait.waitForVisibility(whatsappCommunicationTable));
			return Wait.isElementPresent(whatsappCommunicationTable);

		case "SEND SMS":
			Action.moveToElement(Wait.waitForVisibility(sendSMSTab));
			return Wait.isElementPresent(sendSMSTab);

		default:
			return false;
		}
	}

	public void searchTemplate(String template) {

		Action.moveToElement(Wait.waitForVisibility(searchTemp));

		enterText(searchTemp, template, "template");

		By templateTdBy = By.xpath("//tr[td[normalize-space()='" + template + "']]//input[@type='radio']");

		Action.moveToElement(Wait.waitForVisibility(templateTdBy));
		click(templateTdBy, template + " template");
	}

	public void custopenPushSmsTemplate() {

		click(pushSmsButton, "Push SMS");

		Wait.waitForVisibility(pushSmsPopup);

		LoggerUtils.info("Send Push SMS popup opened successfully");
	}

	public void userEnterTemplateDetailsAndSendSms() {

		String srNumber = "MUM-S00000002251";

		enterText(srNumberInput, srNumber, "SR Number");

		click(sendSmsButton, "Send SMS");

		ValidationEngine.validatePopupAndClickButton(PUSH_SMS_SUCCESS_POPUP, SUCCESS_MESSAGE, OK_BUTTON,
				"Your Push SMS has been sent successfully !", "Push SMS Success");

	}

	public void sms_is_populated_insms_tab() {

		click(smsTab, "SMS Tab");

	}

	public boolean getFilteredCommData() {

		int count = Wait.waitForVisibilityOfList(ROW_ELEMENT_DATA).size();
		LoggerUtils.info("The number of data row after filter is " + count);
		return (count >= 0) ? true : false;

	}

	/*
	 * -----------------------------------------------------------------------------
	 * --------
	 *
	 * @CN-REG-003. Verify dynamic parameters are populated in template
	 * -----------------------------------------------------------------------------
	 * --------
	 */

	/**
	 * Validates that the dynamic parameter, placeholder, and input field are
	 * displayed.
	 */
	public boolean isDynamicParameterDisplayed(String parameterName, String placeholder) {

		By parameterField = By.xpath("//div[contains(@class,'push-sms-param-field')]" + "[.//span[normalize-space()='"
				+ parameterName + "']" + " and .//em[normalize-space()='" + placeholder + "']]");

		return Wait.isElementPresent(parameterField);
	}

	/**
	 * Validates that the template contains the configured placeholder.
	 */
	public boolean isPlaceholderPresentInTemplate(String placeholder) {

		String templateText = Wait.waitForVisibility(smsTemplate).getText().trim();

		LoggerUtils.info("SMS Template: " + templateText);

		return templateText.contains(placeholder);
	}

	/**
	 * Enters a value in the dynamic parameter identified by its name.
	 */
	public void enterDynamicParameter(String parameterName, String value) {

		By parameterInput = By.xpath("//div[contains(@class,'push-sms-param-field')]" + "[.//span[normalize-space()='"
				+ parameterName + "']]//input");

		enterText(parameterInput, value, parameterName + " Dynamic Parameter");

		LoggerUtils.info("Entered value in dynamic parameter " + parameterName + ": " + value);
	}

	/**
	 * Returns the populated SMS preview text.
	 */
	public String getSmsPreview() {

		String previewText = Wait.waitForVisibility(smsPreview).getText().trim();

		LoggerUtils.info("SMS Preview: " + previewText);

		return previewText;
	}

	public void submitPushSms() {

		sentSmsMessage = Wait.waitForVisibility(smsPreview).getText().trim();

		LoggerUtils.info("SMS message before submission: " + sentSmsMessage);

		click(sendSmsButton, "Send SMS");
	}

	public void validatePushSmsSuccess() {

		ValidationEngine.validatePopupAndClickButton(PUSH_SMS_SUCCESS_POPUP, SUCCESS_MESSAGE, OK_BUTTON,
				"Your Push SMS has been sent successfully !", "Push SMS Success");
	}

	/*
	 * =============================================================================
	 * ============== Verify communication search by Sender ID/Receipt
	 * ID/Subject/Email Text
	 * =============================================================================
	 * ==============
	 */
	public void searchEmailCommunication(String searchValue) {

		if (searchValue == null || searchValue.isBlank()) {
			throw new IllegalArgumentException("Search value cannot be null or blank");
		}

		WebElement searchBox = Wait.waitForClickability(emailSearch);

		searchBox.click();
		searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		searchBox.sendKeys(Keys.DELETE);
		searchBox.sendKeys(searchValue);

		LoggerUtils.info("Email Communication search value: " + searchValue);
	}

	public void searchSMSCommunication(String searchValue) {

		if (searchValue == null || searchValue.isBlank()) {
			throw new IllegalArgumentException("Search value cannot be null or blank");
		}

		enterText(smsSearch, searchValue, searchValue);

		LoggerUtils.info("Email Communication search value: " + searchValue);
	}

	public boolean validateEmailSearchResult(String field, String searchValue) {

		int columnIndex = getEmailColumnIndex(field);

		List<WebElement> rows = Wait.waitForVisibilityOfList(emailRows);

		if (rows == null || rows.isEmpty()) {
			LoggerUtils.error("No Email Communication records found after searching: " + searchValue);
			return false;
		}

		LoggerUtils.info("Number of rows displayed after searching [" + searchValue + "]: " + rows.size());

		String expectedValue = searchValue.trim().toLowerCase();

		long matchingRowCount = rows.stream().filter(row -> {

			List<WebElement> cells = row.findElements(By.tagName("td"));

			if (cells.size() < columnIndex) {
				return false;
			}

			WebElement requiredCell = cells.get(columnIndex - 1);

			String actualValue = requiredCell.getAttribute("title");

			if (actualValue == null || actualValue.isBlank()) {
				actualValue = requiredCell.getText();
			}

			LoggerUtils.info(field + " value after search: " + actualValue);

			return actualValue != null && actualValue.trim().toLowerCase().contains(expectedValue);
		}).count();

		// this is for negative case having row count zero, then no data found mess
		// should display
		if (matchingRowCount == 0) {

			Utils.scrollToCenter(DriverFactory.getDriver(), Wait.waitForPresence(emailNoDataMessage));

			boolean noDataDisplayed = Wait.isElementPresent(emailNoDataMessage);

			LoggerUtils.error("No Unifyd email records found. " + "'No data found' displayed: " + noDataDisplayed);

			return noDataDisplayed;
		}

		LoggerUtils.info("Matching rows for " + field + " using value [" + searchValue + "]: " + matchingRowCount);

		boolean result = matchingRowCount == rows.size();

		LoggerUtils.info("Email search validation result: " + result + " | Displayed rows: " + rows.size()
				+ " | Matching rows: " + matchingRowCount);

		return result;
	}

	private int getEmailColumnIndex(String field) {

		switch (field.trim().toUpperCase()) {

		case "SENDER ID":
			return 2;

		case "RECEIPT ID":
			return 3;

		case "SUBJECT":
			return 5;

		case "EMAIL TEXT":
			return 7;

		default:
			throw new IllegalArgumentException("Unsupported Email Communication field: " + field);
		}
	}

	/*
	 * =============================================================================
	 * =============== Verify Genesys Unify communication emails are available on
	 * CRM UI
	 * =============================================================================
	 * ===============
	 */

	public void selectEmailCategory(String category) {

		switch (category) {

		case "Unifyd Emails":
			Utils.waitAndSelectDropdownByText(emailCategoryDropdown, category);
			break;

		case "Billing SMS":
			Utils.waitAndSelectDropdownByText(smsCategoryDropdown, category);
			break;

		case "CRM SMS":
			Utils.waitAndSelectDropdownByText(smsCategoryDropdown, category);
			break;

		case "Alert SMS":
			Utils.waitAndSelectDropdownByText(smsCategoryDropdown, category);
			break;

		}

	}

	public boolean areUnifydEmailsDisplayed() {

		List<WebElement> rows = DriverFactory.getDriver().findElements(emailRows);

		int rowCount = rows.size();

		LoggerUtils.info("Number of Unifyd email records displayed: " + rowCount);

		if (rowCount == 0) {

			Utils.scrollToCenter(DriverFactory.getDriver(), Wait.waitForPresence(emailNoDataMessage));

			boolean noDataDisplayed = Wait.isElementPresent(emailNoDataMessage);

			LoggerUtils.error("No Unifyd email records found. " + "'No data found' displayed: " + noDataDisplayed);

			return noDataDisplayed;
		}

		return rows.stream().allMatch(WebElement::isDisplayed);
	}

	public boolean areSmsDisplayed() {
		return NotificationValidation.areRowDisplayed(smsRows, smsNoDataMessage);
	}


	public boolean isOtpMaskedInSmsView(
	        String originalOtp,
	        String maskedOtp) {

	    String expectedMaskedMessage =
	            "Your OTP is "
	                    + maskedOtp
	                    + " and is valid for 5 minutes for Login";

	    By maskedMessage = By.xpath(
	            "//h6[normalize-space()='SMS Communication']"
	                    + "/ancestor::div"
	                    + "[contains(concat(' ',normalize-space(@class),' '),' card ')][1]"
	                    + "//tbody/tr/td[4]"
	                    + "[contains(@title,'"
	                    + expectedMaskedMessage
	                    + "')]"
	    );

	    List<WebElement> matchingMessages =
	            DriverFactory.getDriver()
	                    .findElements(maskedMessage);

	    if (matchingMessages.isEmpty()) {
	        LoggerUtils.error(
	                "Expected masked OTP message was not found: "
	                        + expectedMaskedMessage
	        );
	        return false;
	    }

	    String actualMessage =
	            matchingMessages.get(0)
	                    .getAttribute("title");

	    LoggerUtils.info(
	            "Masked SMS found: " + actualMessage
	    );

	    return actualMessage.contains(maskedOtp)
	            && !actualMessage.contains(originalOtp);
	}

	public void EnterSRDetails() {
		enterText(ENTER_SR, "MUM-S00000002251", "enter SR");
	}

	//------------------------------------Add the PIN/PUK SMS validation method-------------------------
	public boolean isPinPukCommunicationSmsDisplayed(
	        String expectedReceiver) {

	    try {
	        LoggerUtils.info(
	                "Validating PIN/PUK communication SMS"
	                        + " | Expected receiver: "
	                        + expectedReceiver
	        );

	        if (expectedReceiver == null
	                || expectedReceiver.isBlank()) {

	            LoggerUtils.error(
	                    "Expected receiver number is unavailable"
	            );

	            return false;
	        }

	        String expectedMessageText =
	                "requested SIM PIN/PUK details have been shared";

	        WebDriverWait wait = new WebDriverWait(
	                DriverFactory.getDriver(),
	                Duration.ofSeconds(30)
	        );

	        WebElement matchingRow = wait.until(driver -> {

	            List<WebElement> rows =
	                    driver.findElements(
	                            communicationTableRows
	                    );

	            LoggerUtils.info(
	                    "Communication table rows found: "
	                            + rows.size()
	            );

	            for (WebElement row : rows) {

	                try {
	                    if (!row.isDisplayed()) {
	                        continue;
	                    }

	                    List<WebElement> cells =
	                            row.findElements(
	                                    By.tagName("td")
	                            );

	                    /*
	                     * Expected columns:
	                     *
	                     * 0 = Sender ID
	                     * 1 = Receiver
	                     * 2 = Date & Time
	                     * 3 = SMS Text
	                     * 4 = Order/SR Number
	                     */
	                    if (cells.size() < 5) {
	                        continue;
	                    }

	                    String senderId =
	                            readTableCellValue(
	                                    cells.get(0)
	                            );

	                    String receiver =
	                            readTableCellValue(
	                                    cells.get(1)
	                            );

	                    String smsText =
	                            readTableCellValue(
	                                    cells.get(3)
	                            );

	                    boolean senderMatches =
	                            senderId.equalsIgnoreCase(
	                                    "VM-ViCARE-S"
	                            );

	                    boolean receiverMatches =
	                            receiver.equals(
	                                    expectedReceiver
	                            );

	                    boolean messageMatches =
	                            normalizeCommunicationText(
	                                    smsText
	                            ).contains(
	                                    normalizeCommunicationText(
	                                            expectedMessageText
	                                    )
	                            );

	                    if (senderMatches
	                            && receiverMatches
	                            && messageMatches) {

	                        return row;
	                    }

	                } catch (
	                        StaleElementReferenceException e) {

	                    /*
	                     * Communication table may refresh.
	                     * Retry through WebDriverWait.
	                     */
	                    return null;

	                } catch (Exception ignored) {

	                    /*
	                     * Continue checking remaining rows.
	                     */
	                }
	            }

	            return null;
	        });

	        List<WebElement> matchedCells =
	                matchingRow.findElements(
	                        By.tagName("td")
	                );

	        String dateTime =
	                readTableCellValue(
	                        matchedCells.get(2)
	                );

	        String orderOrSrNumber =
	                readTableCellValue(
	                        matchedCells.get(4)
	                );

	        matchedPinPukCommunicationReference =
	                orderOrSrNumber;

	        boolean dateTimeAvailable =
	                dateTime != null
	                        && !dateTime.isBlank()
	                        && !dateTime.equals("-");

	        LoggerUtils.info(
	                "PIN/PUK communication SMS validation"
	                        + " | Sender ID matched: true"
	                        + " | Receiver matched: true"
	                        + " | SMS text matched: true"
	                        + " | Date and time available: "
	                        + dateTimeAvailable
	                        + " | Order/SR reference available: "
	                        + (orderOrSrNumber != null
	                        && !orderOrSrNumber.isBlank())
	        );

	        /*
	         * Do not print the complete SMS text or reference
	         * number in logs.
	         */
	        return matchingRow.isDisplayed()
	                && dateTimeAvailable;

	    } catch (Exception e) {

	        LoggerUtils.error(
	                "PIN/PUK communication SMS validation failed"
	                        + " | Exception: "
	                        + e.getClass().getSimpleName()
	                        + " | Reason: "
	                        + e.getMessage()
	        );

	        return false;
	    }
	}

	//------------------------Add the table-cell reader helper--------------------
	//--------------This helper reads the cell’s title first because your table stores the full values there. It then falls back to visible text.-------------
	private String readTableCellValue(
	        WebElement cell) {

	    String titleValue =
	            cell.getAttribute("title");

	    if (titleValue != null
	            && !titleValue.isBlank()
	            && !titleValue.equals("-")) {

	        return titleValue
	                .trim()
	                .replaceAll("\\s+", " ");
	    }

	    String visibleText =
	            cell.getText();

	    return visibleText == null
	            ? ""
	            : visibleText
	                    .trim()
	                    .replaceAll("\\s+", " ");
	}
	//-----------------------------------Add the text normalization helper---------------------------
	private String normalizeCommunicationText(
	        String value) {

	    return value == null
	            ? ""
	            : value.trim()
	                    .replaceAll("\\s+", " ")
	                    .toLowerCase();
	}
	//-----------------------------Validate the Order/SR reference separately-----------------------------------
	public void recordPinPukNegativeFlowStartTime() {

	    LocalDateTime startTime =
	            LocalDateTime.now()
	                    .minusSeconds(5);

	    PinPukCommunicationContext
	            .setNegativeFlowStartTime(
	                    startTime
	            );

	    LoggerUtils.info(
	            "PIN/PUK negative communication "
	                    + "validation start time recorded"
	                    + " | Timestamp available: "
	                    + PinPukCommunicationContext
	                            .hasNegativeFlowStartTime()
	    );
	}

	public boolean isPinPukCommunicationReferenceAvailable() {

	    try {
	        LoggerUtils.info(
	                "Validating PIN/PUK communication "
	                        + "Order/SR reference"
	        );

	        if (matchedPinPukCommunicationReference == null
	                || matchedPinPukCommunicationReference
	                .isBlank()) {

	            LoggerUtils.error(
	                    "PIN/PUK communication Order/SR "
	                            + "reference is unavailable"
	            );

	            return false;
	        }

	        boolean validFormat =
	                matchedPinPukCommunicationReference
	                        .matches(
	                                "[A-Za-z]{3,5}-?S\\d+"
	                        );

	        LoggerUtils.info(
	                "PIN/PUK communication reference validation"
	                        + " | Reference available: true"
	                        + " | Reference format valid: "
	                        + validFormat
	        );

	        return validFormat;

	    } catch (Exception e) {

	        LoggerUtils.error(
	                "PIN/PUK communication reference "
	                        + "validation failed: "
	                        + e.getMessage()
	        );

	        return false;
	    }
	}

	//------------------------------Function to validate error response from MSIDN Search-------------------
	private final By unauthorizedCustomerMessage = By.xpath(
	        "//div[contains(@class,'errorResp')]" +
	        "//div[normalize-space()='You are not authorized to search this customer']"
	);


	public boolean isUnauthorizedCustomerErrorDisplayed() {

	    try {
	        LoggerUtils.info(
	                "Validating unauthorized customer error message"
	        );

	        WebElement errorMessage =
	                Wait.waitForVisibility(
	                        unauthorizedCustomerMessage
	                );

	        String actualMessage =
	                errorMessage.getText()
	                        .trim()
	                        .replaceAll("\\s+", " ");

	        boolean displayed =
	                errorMessage.isDisplayed()
	                        && actualMessage.equalsIgnoreCase(
	                                "You are not authorized to search this customer"
	                        );

	        LoggerUtils.info(
	                "Unauthorized customer error validation"
	                        + " | Displayed: "
	                        + errorMessage.isDisplayed()
	                        + " | Expected message matched: "
	                        + displayed
	        );

	        return displayed;

	    } catch (Exception e) {

	        LoggerUtils.error(
	                "Unauthorized customer error was not displayed: "
	                        + e.getMessage()
	        );

	        return false;
	    }
	}
	public boolean isPinPukCommunicationSmsNotDisplayed(
	        String expectedReceiver) {

	    LoggerUtils.info(
	            "Validating that no new PIN/PUK communication SMS "
	                    + "is generated"
	                    + " | Expected receiver: "
	                    + expectedReceiver
	    );

	    if (expectedReceiver == null
	            || expectedReceiver.isBlank()) {

	        LoggerUtils.error(
	                "Expected receiver number is unavailable"
	        );

	        return false;
	    }

	    if (!PinPukCommunicationContext
	            .hasNegativeFlowStartTime()) {

	        LoggerUtils.error(
	                "PIN/PUK negative-flow start time "
	                        + "was not recorded for the "
	                        + "current scenario"
	        );

	        return false;
	    }

	    LocalDateTime negativeFlowStartTime =
	            PinPukCommunicationContext
	                    .getNegativeFlowStartTime();

	    WebDriverWait wait = new WebDriverWait(
	            DriverFactory.getDriver(),
	            Duration.ofSeconds(20)
	    );

	    /*
	     * For a negative asynchronous validation,
	     * keep checking during the observation window.
	     *
	     * Return false immediately if a matching new SMS appears.
	     * Pass only after the observation window expires.
	     */
	    try {
	        wait.until(driver -> {

	            List<WebElement> rows =
	                    driver.findElements(
	                            communicationTableRows
	                    );

	            for (WebElement row : rows) {

	                try {
	                    if (!row.isDisplayed()) {
	                        continue;
	                    }

	                    List<WebElement> cells =
	                            row.findElements(
	                                    By.tagName("td")
	                            );

	                    if (cells.size() < 5) {
	                        continue;
	                    }

	                    String receiver =
	                            readTableCellValue(
	                                    cells.get(1)
	                            );

	                    String dateTimeValue =
	                            readTableCellValue(
	                                    cells.get(2)
	                            );

	                    String smsText =
	                            readTableCellValue(
	                                    cells.get(3)
	                            );

	                    boolean receiverMatches =
	                            expectedReceiver.equals(
	                                    receiver
	                            );

	                    boolean pinPukTextMatches =
	                            normalizeCommunicationText(
	                                    smsText
	                            ).contains(
	                                    "requested sim pin/puk details "
	                                            + "have been shared"
	                            );

	                    boolean createdDuringCurrentFlow =
	                            isCommunicationCreatedAfter(
	                                    dateTimeValue,
	                                    negativeFlowStartTime
	                            );

	                    if (receiverMatches
	                            && pinPukTextMatches
	                            && createdDuringCurrentFlow) {

	                        LoggerUtils.error(
	                                "Unexpected PIN/PUK SMS was generated "
	                                        + "after failed authentication"
	                        );

	                        /*
	                         * Throw immediately because the negative
	                         * condition has been violated.
	                         */
	                        throw new UnexpectedPinPukSmsException();
	                    }

	                } catch (UnexpectedPinPukSmsException exception) {
	                    throw exception;

	                } catch (StaleElementReferenceException e) {
	                    return null;

	                } catch (Exception ignored) {
	                    // Continue checking other rows.
	                }
	            }

	            /*
	             * Returning null continues observation until timeout.
	             */
	            return null;
	        });

	    } catch (UnexpectedPinPukSmsException exception) {

	        return false;

	    } catch (org.openqa.selenium.TimeoutException expectedTimeout) {

	        LoggerUtils.info(
	                "No PIN/PUK communication SMS was generated "
	                        + "during the observation window"
	        );

	        return true;

	    } catch (Exception e) {

	        LoggerUtils.error(
	                "Negative PIN/PUK communication validation failed: "
	                        + e.getMessage()
	        );

	        return false;
	    }

	    return true;
	}

	private static final class UnexpectedPinPukSmsException
    extends RuntimeException {

		private static final long serialVersionUID = 1L;
	}
	//-----------------------------Parse Communication date/time----------------------------

	private boolean isCommunicationCreatedAfter(
	        String displayedDateTime,
	        LocalDateTime referenceTime) {

	    if (displayedDateTime == null
	            || displayedDateTime.isBlank()
	            || referenceTime == null) {

	        return false;
	    }

	    String normalizedDateTime =
	            displayedDateTime.trim();

	    /*
	     * Format from the title attribute:
	     * 2026-10-21T15:02:10.578037
	     */
	    try {
	        LocalDateTime communicationTime =
	                LocalDateTime.parse(
	                        normalizedDateTime,
	                        DateTimeFormatter.ISO_LOCAL_DATE_TIME
	                );

	        return !communicationTime.isBefore(
	                referenceTime.withNano(0)
	        );

	    } catch (DateTimeParseException ignored) {
	        // Try the visible UI format below.
	    }

	    /*
	     * Format displayed in the Communication table:
	     * 21-Oct-2026 15:02:10
	     */
	    try {
	        DateTimeFormatter uiFormatter =
	                DateTimeFormatter.ofPattern(
	                        "dd-MMM-yyyy HH:mm:ss",
	                        Locale.ENGLISH
	                );

	        LocalDateTime communicationTime =
	                LocalDateTime.parse(
	                        normalizedDateTime,
	                        uiFormatter
	                );

	        return !communicationTime.isBefore(
	                referenceTime.withNano(0)
	        );

	    } catch (DateTimeParseException ignored) {

	        return false;
	    }
	}


}

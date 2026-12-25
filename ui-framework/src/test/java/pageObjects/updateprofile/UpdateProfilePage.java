package pageObjects.updateprofile;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import base.BasePage;
import base.DriverFactory;
import core.Action;
import core.Assertion;
import core.LoggerUtils;
import core.Wait;
import core.exceptions.UIException;
import io.cucumber.java.en.Then;
import utils.Constants.NavActionType;
import utils.FileUploadUtils;
import utils.ScenarioContext;
import utils.Utils;

public class UpdateProfilePage extends BasePage {

	/*
	 * ========================================================================
	 * Locators
	 * ========================================================================
	 */

	/*
	 * Top navigation Customer tab. If your application has a stable ID, replace
	 * this XPath with that ID.
	 */
	private final By customerTab = By
			.xpath("//*[self::a or self::button or self::span]" + "[normalize-space()='Customer']");

	/*
	 * Customer360 subscriber number. The locator supports the customer banner
	 * visible in your screenshot.
	 */
	private final By customerSubscriberNumber = By.xpath(
			"//*[contains(@class,'customer') " + "or contains(@class,'profile')]" + "//*[normalize-space()='%s']");

	/*
	 * Global action search displayed beside the External Link dropdown.
	 *
	 * Recommended improvement: Ask the development team to add:
	 * data-testid='customer-action-search'
	 */
	private final By customerActionSearch = By
			.xpath("//div[contains(@class,'topbar-search')]//input[@id='searchNumber']");

	/*
	 * Alternative search locator. Used when External Link is implemented as a
	 * custom component and is not an ancestor of the search input.
	 */
	private final By fallbackActionSearch = By
			.xpath("(//*[normalize-space()='External Link']" + "/following::input[@type='text'][1])");

	/*
	 * Update Profile screen validation. It supports common heading implementations.
	 */
	private final By updateProfileHeading = By.xpath(
			"//div[contains(@class,'topbar-search')]//button[contains(@class,'crm-search-suggestion-item') and normalize-space()='Update Profile']");

	private final By queryHeader = By.xpath("//*[normalize-space()='What is your Query?']");

	private final By nameChange = By.xpath("//*[normalize-space()='Name Change']");

	private final By pwdUpdate = By.xpath("//*[normalize-space()='PWD Update']");

	private final By addressChange = By.xpath("//*[normalize-space()='Address Change']");

	private final By nameRectification = By.xpath("//*[normalize-space()='Name Rectification']");

	private final By updateContactProfile = By.xpath("//*[normalize-space()='Update Contact Profile']");

	private By poiExpiryDate = By.xpath("//label[contains(.,'POI Expiry Date')]/following::input[@type='date'][1]");

	By poiIssueDate = By.xpath("//label[contains(.,'POI Date Of Issue')]/following::input[@type='date'][1]");

	private By nameChangeForm = By.xpath("//h2[contains(text(),'Name Change')]");
	private By firstNameField = By.id("firstName");
	private By submitButton = By.xpath("//button[contains(text(),'Submit')]");
	private By successMessage = By.xpath("//*[contains(text(),'SR created successfully')]");

	private By verificationPopup = By.xpath("//div[contains(text(),'Verify Customer')]");

	private By allYesRadioButtons = By.xpath(
			"//div[contains(@class,'simex-question-row')]//input[@type='radio']/following-sibling::span[text()='Yes']/preceding-sibling::input");

	private By nameChangePage = By.xpath("//div[contains(@class,'type-card')]//*[normalize-space()='Name Change']");

	private By firstName = By.xpath("//label[contains(text(),'First Name')]/following::input[@type='text'][1]");
	
	private By middleName = By.xpath("//label[contains(text(),'Middle Name')]/following::input[@type='text'][1]");

	private By poiType = By.xpath("//label[contains(text(),'POI Type')]/following::select[1]");

	private By poiNumber = By.xpath("//label[contains(text(),'POI Number')]/following::input[@type='text'][1]");

	private By poiPlaceOfIssue = By
			.xpath("//label[contains(text(),'POI Place of Issue')]/following::input[@type='text'][1]");

	private By poiApprovalAuthority = By
			.xpath("//label[contains(text(),'POI Approval Authority')]/following::input[@type='text'][1]");

	private By successToast = By.xpath("//*[contains(text(),'SR') or contains(text(),'success')]");

	private By uploadFile = By.xpath("//input[contains(@id,'attach-docs-file')]");
	
	private By selectPOIType = By.xpath("//select[contains(@id,'attach-docs-file')]");

	private By duplicateDraftRequestMessage = By
			.xpath("//p[contains(text(),'Cannot raise a request as a Draft is in process')]");
	
	private By duplicateRequestMessage = By
			.xpath("//p[contains(text(),'Cannot raise a request as request under process for Name Change')]");

	private By duplicateRequestOkButton = By.xpath("//button[normalize-space()='OK']");

	private By inactiveCustomerValidationMsg = By.xpath(
			"//div[contains(@class,'validation-section')]//ul/li");
	
	private By uploadValidationMessage =
	        By.xpath("//div[contains(@class,'attach-docs-alert--error')]");

	private By removeButton =
	        By.xpath("//button[normalize-space()='Remove']");
	
	private By UploadButton =
	        By.xpath("//button[normalize-space()='Upload']");
	
	private By uploadDisabledMessage =
	        By.xpath("//p[contains(@class,'attach-docs-text')]");

	private By uploadFileControl =
	        By.xpath("//input[contains(@class,'attach-docs-file-input')]");
	
	private By assignToButton =
	        By.xpath("//button[contains(@class,'qc-assign-btn')]");

	private By assignDropdown =
	        By.xpath("//div[contains(@class,'assign-hover-dropdown__header')]");

	private By selfAssignOption =
	        By.xpath("//ul[contains(@class,'assign-hover-dropdown__menu')]//li[normalize-space()='Self Assign']");
	
    private By remarksTextArea = By.xpath("//textarea[contains(@class,'remarks_textarea')]");
    
   private By doneButton = By.xpath("//button[contains(@type,'submit') and normalize-space()='Done']");
   
   private By assignedTab =
	        By.xpath("//button[normalize-space()='ASSIGNED' or normalize-space()='Assigned']");


   private By outcomeDropdown =
	        By.xpath("//div[@class='qc-panel']//select");

	private By remarksField =
	        By.xpath("//textarea[contains(@class,'qc-textarea')]");
	
	private By outcomeSuccessMessage =
	        By.xpath("//p[contains(@class,'_bodyMsgText')]");

	private By outcomeSuccessSR =
	        By.xpath("//div[contains(text(),'SR Number:')]");

	private By outcomeSuccessOkButton =
	        By.xpath("//button[normalize-space()='OK']");
	
	private By reasonDropdown =
	        By.xpath("//select[contains(@class,'selectDiv')]");

	private By remarks =
	        By.xpath("//textarea[contains(@class,'remarks_textarea')]");

	private By srCancellationSuccessMessage =
	        By.xpath("//p[normalize-space()='SR cancellation is successful']");

	private By srCancellationOkButton =
	        By.xpath("//div[contains(@class,'_buttonWrapper')]//button[normalize-space()='OK']");
	

	

	/*
	 * ========================================================================
	 * Subscriber actions
	 * ========================================================================
	 */

	/**
	 * Searches the subscriber and opens Customer360.
	 *
	 * This reuses your existing navigation utility instead of duplicating
	 * subscriber-search logic in every user story.
	 */
	public void searchSubscriber(String subscriberNumber) {

		validateText(subscriberNumber, "Subscriber number");

		LoggerUtils.info("Searching subscriber: " + subscriberNumber);

		Utils.navAction(NavActionType.SEARCH, subscriberNumber);

		LoggerUtils.info("Subscriber search completed: " + subscriberNumber);
	}

	/**
	 * Validates that Customer360 is displayed for the requested subscriber.
	 */
	public boolean isCustomer360Displayed(String subscriberNumber) {

		validateText(subscriberNumber, "Subscriber number");

		By subscriberLocator = By.xpath("//*[normalize-space()='" + subscriberNumber + "']");

		WebElement subscriber = Wait.waitForVisibility(subscriberLocator);

		boolean displayed = subscriber != null && subscriber.isDisplayed();

		LoggerUtils.info("Customer360 validation for subscriber " + subscriberNumber + ": " + displayed);

		return displayed;
	}

	/*
	 * ========================================================================
	 * Reusable customer-action methods
	 * ========================================================================
	 */

	/**
	 * Searches any action from the top Customer action search.
	 *
	 * Examples: searchCustomerAction("Update Profile");
	 * searchCustomerAction("Profile Update");
	 */
	public void searchCustomerAction(String actionName) {

		validateText(actionName, "Customer action");

		WebElement searchBox = getCustomerActionSearchBox();

		Action.moveToElement(searchBox);

		searchBox.click();
		searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		searchBox.sendKeys(Keys.DELETE);
		searchBox.sendKeys(actionName);

		By actionSuggestion = getActionSuggestionLocator(actionName);

		WebElement suggestion = Wait.waitForVisibility(actionSuggestion);

		if (suggestion == null || !suggestion.isDisplayed()) {

			throw new UIException("Customer action suggestion is not displayed: " + actionName);
		}

		LoggerUtils.info("Customer action suggestion displayed: " + actionName);
	}

	/**
	 * Selects an action from the search suggestions.
	 *
	 * This method can be reused for other customer actions.
	 */
	public void selectCustomerAction(String actionName) {

		validateText(actionName, "Customer action");

		By actionSuggestion = getActionSuggestionLocator(actionName);

		WebElement suggestion = Wait.waitForClickability(actionSuggestion);

		Action.moveToElement(suggestion);

		click(actionSuggestion, actionName + " action");

		LoggerUtils.info("Selected customer action: " + actionName);
	}

	/**
	 * Convenience method to search and select an action in one call.
	 */
	public void openCustomerAction(String actionName) {

		searchCustomerAction(actionName);
		selectCustomerAction(actionName);
	}

	/*
	 * ========================================================================
	 * Update Profile validation
	 * ========================================================================
	 */

	public void isUpdateProfileScreenDisplayed() {

		WebDriver driver = DriverFactory.getDriver();
		Assert.assertTrue(driver.findElement(By.xpath("//div[normalize-space()='What is your Query?']")).isDisplayed(),
				"'What is your Query?' screen is not displayed");

		Assert.assertTrue(driver.findElement(By.xpath("//div[normalize-space()='Name Change']")).isDisplayed());

		Assert.assertTrue(driver.findElement(By.xpath("//div[normalize-space()='PWD Update']")).isDisplayed());

		Assert.assertTrue(driver.findElement(By.xpath("//div[normalize-space()='Address Change']")).isDisplayed());

		Assert.assertTrue(driver.findElement(By.xpath("//div[normalize-space()='Name Rectification']")).isDisplayed());

		Assert.assertTrue(
				driver.findElement(By.xpath("//*[normalize-space()='Update Contact Profile']")).isDisplayed());
	}

	/*
	 * ========================================================================
	 * Private helper methods
	 * ========================================================================
	 */

	private WebElement getCustomerActionSearchBox() {

		if (Wait.isElementPresent(customerActionSearch)) {
			return Wait.waitForClickability(customerActionSearch);
		}

		if (Wait.isElementPresent(fallbackActionSearch)) {
			return Wait.waitForClickability(fallbackActionSearch);
		}

		throw new UIException("Customer action search box was not found");
	}

	private By getActionSuggestionLocator(String actionName) {

		return By.xpath(
				"//div[contains(@class,'topbar-search')]//button[contains(@class,'crm-search-suggestion-item') and normalize-space()='"
						+ actionName + "']");
	}

	private void validateText(String value, String fieldName) {

		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException(fieldName + " cannot be null or blank");
		}
	}

	/*
	 * 
	 * this function is used to click on profile update menu option
	 */
	public void selectQuery(String query) {
		By option = By.xpath("//*[normalize-space()='" + query + "']");

		click(option, query);
	}

	/*
	 * 
	 */
	public void verifyCustomerVerificationPopupDisplayed() {

		LoggerUtils.info("Verifying Customer Verification Popup");

		Assertion.assertTrue(Wait.waitForVisibility(verificationPopup).isDisplayed(),
				"Customer Verification Popup is not displayed");

		LoggerUtils.info("Customer Verification Popup displayed successfully");
	}

	public void selectMandatoryThreeAnswers() {
		
		try {
			By verifyCustBy = By.xpath("//div[contains(text(),'Verify Customer')]");
			
			Wait.waitForVisibility(verifyCustBy);
			
			
			LoggerUtils.info("Selecting any 3 verification questions");

			
			List<WebElement> yesOptions = DriverFactory.getDriver()
					.findElements(By.xpath("//input[@type='radio' and @name]"));

			int selected = 0;

			Set<String> handledQuestions = new HashSet<>();

			for (WebElement option : yesOptions) {

				String questionName = option.getAttribute("name");

				if (!handledQuestions.contains(questionName)) {

					((JavascriptExecutor) DriverFactory.getDriver()).executeScript("arguments[0].click();", option);

					handledQuestions.add(questionName);

					selected++;

					LoggerUtils.info("Selected YES for question : " + questionName);
				}

				if (selected == 3) {
					break;
				}
			}

			LoggerUtils.info("Total YES selected : " + selected);
		} catch (Exception e) {
			LoggerUtils.info("Customer Verification page not displayed");
			
		}
		


	}

	public void verifyNameChangeFormDisplayed() {

		Assertion.assertTrue(Wait.waitForVisibility(nameChangePage).isDisplayed(), "Name Change form is not displayed");

		LoggerUtils.info("Name Change form displayed successfully");
	}

	public void updateFirstName(String firstNameValue) {

		WebElement txtFirstName = Wait.waitForVisibility(firstName);
		
		WebElement txtMiddleName = Wait.waitForVisibility(middleName);
		
		
		txtMiddleName.clear();
		LoggerUtils.info("Clear Middle Name");

		txtFirstName.sendKeys(Keys.CONTROL + "a");
		txtFirstName.sendKeys(Keys.DELETE);
		txtFirstName.sendKeys(firstNameValue);

		LoggerUtils.info("Updated first name to : " + firstNameValue);
	}

	public void fillMandatoryPOIDetails() {

		Utils.waitAndSelectDropdownByText(poiType, "AADHAR_CARD");

		enterText(poiNumber, "123456789012", "POI Number");

		Action.selectNativeDate(poiIssueDate, LocalDate.now().minusYears(1), "POI Date Of Issue");

		Action.selectNativeDate(poiExpiryDate, LocalDate.now().plusYears(10), "POI Expiry Date");

		enterText(poiPlaceOfIssue, "Mumbai", "POI Place Of Issue");

		enterText(poiApprovalAuthority, "UIDAI", "POI Approval Authority");

		LoggerUtils.info("Mandatory POI details populated successfully");
	}

	public void submitNameChangeRequest() {

		fillMandatoryPOIDetails();

		Utils.clickSaveOrSubmit("submit");

		LoggerUtils.info("Name Change request submitted");
	}

	public void uploadPdf(String fileName) {
		Action.scrollByPixels(0, 50);

		Utils.waitAndSelectDropdownByText (selectPOIType, "POI");
		FileUploadUtils.uploadDocument(uploadFile, fileName, "POI Document");
		


	}

	public void verifyDuplicateDraftRequestMessage() {

		String actualMessage = Wait.waitForVisibility(duplicateDraftRequestMessage).getText().trim();

		Assert.assertTrue(
				actualMessage.matches(
						"Cannot raise a request as a Draft is in process for Name Change\\. Draft Sr No\\.#\\d+"),
				"Invalid duplicate draft message : " + actualMessage);

		LoggerUtils.info("Duplicate draft message validated : " + actualMessage);
	}
	
	public String getDuplicateRequestSrNo() {
	    String message = Wait.waitForVisibility(duplicateRequestMessage)
	            .getText()
	            .trim();

	    Matcher matcher = Pattern.compile("Sr No\\.#([A-Z]+\\d+)").matcher(message);

	   String srString =  matcher.find() ? matcher.group(1) : null;
	   LoggerUtils.info("the sr no is: " + srString );
	   
	   return srString;
	}
	
	public void verifyDuplicateRequestMessage() {
	    String actualMessage = Wait.waitForVisibility(duplicateRequestMessage)
	            .getText()
	            .trim();

	    Assert.assertTrue(
	            actualMessage.matches(
	                    "Cannot raise a request as request under process for Name Change\\. Sr No\\.#[A-Z0-9]+"),
	            "Invalid duplicate request message : " + actualMessage);

	    LoggerUtils.info("Duplicate request message validated : " + actualMessage);
	    
	    Wait.hardWait(1000);
	    
	    ScenarioContext.setSR(getDuplicateRequestSrNo());
	    clickDuplicateDraftOk();
	}
	
	

	public void clickDuplicateDraftOk() {

		click(duplicateRequestOkButton, "Duplicate Draft OK Button");

		LoggerUtils.info("Clicked OK on duplicate draft popup");
	}

	public void verifyOnlyActiveCustomerValidationMessage() {

		Action.scrollByPixels(0, 50);

		WebElement ele = Wait.waitForPresence(inactiveCustomerValidationMsg);
		String actualMessage = ele.getText().trim();

		Assertion.assertTrue(actualMessage.contains("Only active customers are allowed to raise this SR"),
				"Expected validation message was not displayed. Actual: " + actualMessage);

		LoggerUtils.info("Validation message verified: " + actualMessage);
	}
	
	
	/*
	 * click on remove uploaded file button
	 */
	public void removeUploadedDocument() {

	    click(removeButton, "Remove Uploaded Document");

	    LoggerUtils.info(
	            "Uploaded document removed successfully");
	}
	
	public void uploadedDocument() {

	    click(UploadButton, "Upload document");
		Action.scrollByPixels(0, 100);


	    
	}
	
	/*
	 * upload limit maximum limit reached
	 */
	
	public void verifyUploadLimitReached() {

	    String actualMessage =
	            Wait.waitForVisibility(uploadDisabledMessage)
	                    .getText()
	                    .trim();

	    Assertion.assertTrue(
	            actualMessage.contains("limit reached"),
	            "Upload limit reached message not displayed");

	    WebElement fileInput =
	            DriverFactory.getDriver()
	                    .findElement(uploadFileControl);

	    String disabled =
	            fileInput.getAttribute("disabled");

	    Assertion.assertTrue(
	            disabled != null,
	            "Upload input should be disabled");

	    LoggerUtils.info(
	            "Upload disabled due to limit reached verified");
	}
	

	
	/*
	 * validate corrupted message
	 */
	public void verifyFileRemovedSuccessfully() {

	    Assertion.assertFalse(
	            Wait.isElementPresent(removeButton),
	            "Uploaded file was not removed");

	    LoggerUtils.info(
	            "Upload removed successfully");
	}
	
	public void verifyRestrictedCharacterValidation() {

	    String actualMessage =
	            Wait.waitForVisibility(uploadValidationMessage)
	                    .getText()
	                    .trim();

	    Assertion.assertTrue(
	            actualMessage.contains(
	                    "contains restricted special characters"),
	            "Restricted special character validation message not displayed. Actual: "
	                    + actualMessage);

	    LoggerUtils.info(
	            "Restricted special character validation verified : "
	                    + actualMessage);
	}
	
	public void verifyUploadValidationMessage(String expectedMessage) {

	    String actualMessage =
	            Wait.waitForVisibility(uploadValidationMessage)
	                    .getText()
	                    .trim();

//	    Assertion.assertEquals(
//	            actualMessage.toLowerCase(),
//	            expectedMessage.toLowerCase(),
//	            "Upload validation message mismatch");
	    
	    
	    boolean res = actualMessage.toLowerCase().contains(expectedMessage.toLowerCase());
	    
	    Assertion.assertTrue(res, "Upload validation message mismatch");

	    LoggerUtils.info(
	            "Upload validation verified. Expected: "
	                    + expectedMessage
	                    + " | Actual: "
	                    + actualMessage);
	}

	public void isSubmitBtnEnabled() {
		Assertion.assertTrue(Wait.waitForClickability(submitButton).isEnabled(), "submit button disabled: failed to upload");
	}
	
	/*
	 * select the sr to self assign
	 */
	public void selectSR(String srNumber) {

	    By checkbox = By.xpath(
	            "//a[normalize-space()='" + srNumber + "']" +
	            "/ancestor::tr//input[@type='checkbox']/following-sibling::label");

	    click(checkbox, "SR Checkbox");

	    LoggerUtils.info(
	            "Selected SR : " + srNumber);
	}
	
	/*
	 * Self assign the SR
	 */
	public void selfAssignSR(String srNumber) {

	    selectSR(srNumber);

	    Wait.waitForClickability(assignToButton)
	            .click();

	    Wait.waitForVisibility(assignDropdown)
	            .click();

	    Wait.waitForClickability(selfAssignOption)
	            .click();

	    Action.clickAnyWhere(DriverFactory.getDriver(),100 , 100);
	    
	    enterText(remarksTextArea, "ok", "self assign remark");
	    
	    click(doneButton, "done");
	    
	    LoggerUtils.info(
	            "SR self assigned successfully : "
	                    + srNumber);
	    
	   
	}
	
	/*
	 * go to the given queue
	 */
//	public void goToQueue(String queue) {
//	    By queueBy = By.xpath("//td[contains(@class,'clickable-cell') and normalize-space()='" + queue + "']");
//
//	    Wait.waitForVisibility(queueBy).click();
//
//	    LoggerUtils.info("Clicked queue: " + queue);
//	}
	
	public void goToQueue(String queue) {

	    By queueBy = By.xpath(
	        "//div[contains(@id,'QUEUE_LANDING_LIST')]//td[@title='" + queue + "']");

	    Wait.waitForVisibility(queueBy).click();

	    LoggerUtils.info("Clicked queue: " + queue);
	}
	
	
	/*
	 * Validate success message
	 */
	public void validateSelfAssignedSuccessMessage(String expectedSrNo) {

	    By successMsg = By.xpath("//p[contains(@class,'_bodyMsgText')]");

	    String actualMessage = Wait.waitForVisibility(successMsg)
	            .getText()
	            .trim();

	    String expectedMessage =
	            "Sr-Number " + expectedSrNo + " is self-assigned successfully";

	    Assert.assertEquals(
	            actualMessage,
	            expectedMessage,
	            "Self-assignment success message mismatch");

	    LoggerUtils.info("Self-assignment success message validated: " + actualMessage);

	    // Click OK
	    By okButton = By.xpath("//button[normalize-space()='OK']");
	    Wait.waitForVisibility(okButton).click();
	}
	
	
	public void clickOnAssignedtab() {
		click(assignedTab, "Assigned Tab");
	}
	
	
	
	public void verifySrPresentInAssignedQueue(String srNo) {

	    // Click Assigned tab if required
	    if (Wait.isElementPresent(assignedTab)) {
	        click(assignedTab, "Assigned Tab");
	    }

	    By srLocator = By.xpath(
	            "//table//tr//td[contains(normalize-space(),'" + srNo + "')]");

	    WebElement srElement = Wait.waitForVisibility(srLocator);

	    Assert.assertTrue(
	            srElement.isDisplayed(),
	            "SR Number not found in Assigned queue : " + srNo);

	    LoggerUtils.info(
	            "SR Number verified in Assigned queue : " + srNo);
	}

	
	
	public void expandSR(String srNo) {

	    By expandButton = By.xpath(
	            "//tr[@id='srCntRow_" + srNo + "']" +
	            "//div[@id='sr_plus_" + srNo + "']");

	    click(expandButton, "Expand SR");

	    LoggerUtils.info("Expanded SR : " + srNo);
	}
	
	
	public void approveRejectSR(String srNo, String action) {

	    expandSR(srNo);

	    Utils.waitAndSelectDropdownByText(
	            outcomeDropdown,
	            action);

	    enterText(
	            remarksField,
	            "ok",
	            "Remarks");
	    
	    
	    WebElement element = Wait.waitForPresence(submitButton);
	    Utils.scrollToCenter(DriverFactory.getDriver() ,element);
	    
	    click(
	            submitButton,
	            "Submit");

	    LoggerUtils.info(
	            "SR approved successfully : " + srNo);
	}
	
	
	
	
	
	public void validateOutcomeSubmittedSuccessfully(String expectedSrNo) {

	    Assert.assertTrue(
	            Wait.waitForVisibility(outcomeSuccessMessage)
	                    .getText()
	                    .contains("Outcome submitted successfully"),
	            "Outcome success message not displayed");

	    Assert.assertTrue(
	            Wait.waitForVisibility(outcomeSuccessSR)
	                    .getText()
	                    .contains(expectedSrNo),
	            "Expected SR Number not displayed");

	    click(outcomeSuccessOkButton, "OK");

	    LoggerUtils.info(
	            "Outcome submission validated successfully");
	}

	public void cancelSR(String sr) {
		selectSR(sr);
		cancelTheSR();
		cancelSRWithAgentInitiatedReason();
	}
	
	public void cancelTheSR() {

	    By threeDotMenu = By.xpath("//span[@class='qc-more__icon']");
	    By cancelSR = By.xpath("//span[normalize-space()='Cancel SR']");

	    Wait.waitForVisibility(threeDotMenu).click();
	    LoggerUtils.info("Clicked 3-dot menu");

	    Wait.waitForVisibility(cancelSR).click();
	    LoggerUtils.info("Selected Cancel SR");
	}
	
	public void cancelSRWithAgentInitiatedReason() {

	    // Open dropdown
	    By reasonDropdown = By.xpath("//select[contains(@class,'selectDiv')]");
	    Wait.waitForVisibility(reasonDropdown);

	    Select select = new Select(DriverFactory.getDriver().findElement(reasonDropdown));
	    select.selectByVisibleText("SR Cancelled-Agent Initiated");

	    // Enter remarks
	    By remarks = By.xpath("//textarea[contains(@class,'remarks_textarea')]");
	    Wait.waitForVisibility(remarks).sendKeys("OK");

	    // Click Done
	    By doneButton = By.xpath("//button[@id='srSubmitbtn' and normalize-space()='Done']");
	    Wait.waitForVisibility(doneButton).click();

	    LoggerUtils.info("Selected reason 'SR Cancelled-Agent Initiated' and submitted cancellation.");
	}
	
	
	public void verifySRCancellationSuccessful() {

	    String actualMessage =
	            Wait.waitForVisibility(srCancellationSuccessMessage)
	                    .getText()
	                    .trim();

	    Assertion.assertEquals(
	            actualMessage,
	            "SR cancellation is successful",
	            "SR cancellation success message mismatch");

	    LoggerUtils.info(
	            "SR cancellation validated successfully : "
	                    + actualMessage);

	    click(
	            srCancellationOkButton,
	            "SR Cancellation OK Button");

	    LoggerUtils.info(
	            "Clicked OK on SR cancellation success popup");
	}
	
	
	
	
	
	
	

	

}

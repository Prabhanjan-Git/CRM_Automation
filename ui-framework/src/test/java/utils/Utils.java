package utils;

import java.io.File;
import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import base.DriverFactory;
import core.LoggerUtils;
import core.Wait;
import io.cucumber.java.Scenario;
import model.Result;
import pageObjects.agentonboarding.LoginPage;
import report.ModuleSummary;
import utils.Constants.NavActionType;
import core.Action;

public class Utils {

    /*
     * click on hidden button
     *
     */
    public static void clickHiddenView(By btn, String name) {

    	WebDriver driver = DriverFactory.getDriver();

    	try {
    		LoggerUtils.info("Clicking " + name + " button");

    		// ✅ Step 1: Wait for element presence (not clickability)
    		WebElement element = Wait.waitForVisibility(btn);

    		// ✅ Step 2: Scroll to center (VERY IMPORTANT for tabs)
    		scrollToCenter(driver, element);

    		// ✅ Step 3: Small wait to stabilize UI (React paint cycle)
    		Thread.sleep(300);

    		// ✅ Step 4: Try normal click first
    		try {
    			element.click();
    			LoggerUtils.info(name + " clicked using normal click");

    		} catch (Exception e) {

    			LoggerUtils.info(name + " normal click failed, trying JS click");

    			// ✅ Step 5: Fallback JS click (handles overlay issues)
    			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

    			LoggerUtils.info(name + " clicked using JS click");
    		}

    	} catch (Exception e) {
    		LoggerUtils.error("Failed to click " + name + " button: " + e.getMessage());
    		throw new RuntimeException("Unable to click " + name + " button", e);
    	}
    }

    public static List<String> getItemsDetails(By item) {

    	try {
    		LoggerUtils.info("Waiting for listitems  to be displayed");
    		List<WebElement> elements = Wait.waitForVisibilityOfList(item);

    		return elements.stream().map(WebElement::getText).map(String::trim).filter(text -> !text.isEmpty())
    				.toList();
    	} catch (Exception e) {
    		LoggerUtils.error("no listitems displayed");
    		return null;
    	}

    }

    // this function is used for selecting from myProfile drop down
    public static void selectFromMyProfile(By menu, By submenu) {
    	// click on menu item
    	Action.click(menu, menu.toString());

    	// click on submenu item
    	Action.click(submenu, submenu.toString());

    }

//	==============================================================================================================
    // this function is used for selection of Menu and submenu from admin
    // eg. Admin -> Bulk -> Bulk Lead Generation
//	===============================================================================================================
    public static void selectMenuSubmenu(By menu, By submenu) {
    	// click on menu item
    	Action.click(menu, menu.toString());

    	// click on submenu item
    	Action.click(submenu, submenu.toString());

    }

//	=============================Popup/Modal Actions=======================================================================

    public static boolean isModalDisplayed(By modal) {
    	try {
    		LoggerUtils.info("Loading popup details");
    		return Wait.waitForVisibility(modal).isDisplayed();
    	} catch (Exception e) {
    		LoggerUtils.error(" is not visble: " + e.getMessage());
    		return false;
    	}
    }

    public static void closeModal(By closeBtn) {
    	try {
    		LoggerUtils.info("Closing the popup");
    		Wait.waitForClickability(closeBtn).click();

    	} catch (Exception e) {
    		LoggerUtils.error("failed to close the popup: " + e.getMessage());

    	}
    }

//	=======================================================================================================
//										Select dropdown
//	=========================================================================================================
    /*
     * Params 1. dropDownLocator eg. element: <select name="requestHeader.circleId"
     *
     * class=""><option value="">Select Circle</option></select> Locator ->
     * By.name("requestHeader.circleId")
     *
     * 2. expectedOptionText: Option to select
     */

    public static void waitAndSelectDropdownByText(By dropdownLocator, String expectedOptionText) {
    	WebDriver driver = DriverFactory.getDriver();
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    	try {
    		// Step 1: Ensure dropdown exists (React may recreate it)

    		WebElement ele = wait.until(ExpectedConditions.presenceOfElementLocated(dropdownLocator));
    		scrollToCenter(driver, ele);

    		Wait.waitForClickability(dropdownLocator).click();

    		// Step 2: Wait until BACKEND-driven option appears
    		wait.until(d -> {
    			WebElement dropdown = d.findElement(dropdownLocator);
    			Select select = new Select(dropdown);

    			return select.getOptions().stream()
    					.anyMatch(o -> o.getText().trim().equalsIgnoreCase(expectedOptionText.trim()));
    		});

    		// Step 3: Re-locate dropdown AFTER Redis/DB response
    		Select freshSelect = new Select(driver.findElement(dropdownLocator));

    		// Step 4: Select the option
    		freshSelect.getOptions().stream()
    				.filter(o -> o.getText().trim().equalsIgnoreCase(expectedOptionText.trim())).findFirst()
    				.orElseThrow(
    						() -> new RuntimeException("Option not found after Redis/DB load: " + expectedOptionText))
    				.click();

    	} catch (Exception e) {
    		throw new RuntimeException(
    				"Failed to select dropdown option '" + expectedOptionText + "' (Redis/DB backed React dropdown)",
    				e);
    	}
    }

    /*
     * =============================================================================
     * Drop down for input
     * =============================================================================
     */
    public static void selectFromInputDropdown(By inputLocator, String expectedOptionText) {
    	WebDriver driver = DriverFactory.getDriver();
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    	try {
    		// Step 1: Click input to open dropdown
    		WebElement input = wait.until(ExpectedConditions.elementToBeClickable(inputLocator));
    		input.click();

    		// Step 2: Wait for suggestions to appear
    		By optionsLocator = By.xpath("//ul[contains(@class,'suggestions')]//li");
    		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));

    		// Step 3: Select matching option
    		List<WebElement> options = driver.findElements(optionsLocator);

    		boolean found = false;
    		for (WebElement option : options) {
    			if (option.getText().trim().equalsIgnoreCase(expectedOptionText.trim())) {
    				option.click();
    				found = true;
    				break;
    			}
    		}

    		if (!found) {
    			throw new RuntimeException("Option not found: " + expectedOptionText);
    		}

    	} catch (Exception e) {
    		throw new RuntimeException(
    				"Failed to select dropdown option '" + expectedOptionText + "' from custom dropdown", e);
    	}
    }

//=======================================Contains Table data=======================================

    public static boolean isTableNotEmpty(By table) {
    	Wait.waitForPresence(table);
    	Integer size = DriverFactory.getDriver().findElements(table).size();
    	LoggerUtils.info("the size of list is " + size.toString());
    	return size > 0;
    }

//======================================Page selection=============================================
    public static void clickPageSelection(String type) {

    	// All page links including ‹ ›
    	By allPageLinks = By.cssSelector("ul.wrkflw-pagination li.page-item a.page-link");

    	try {
    		LoggerUtils.info("Fetching pagination elements");

    		// ✅ Wait and fetch list
    		List<WebElement> allLinks = Wait.waitForVisibilityOfList(allPageLinks);

    		// ✅ Filter only numeric pages (ignore ‹ ›)
    		List<WebElement> numericPages = allLinks.stream().filter(el -> el.getText().matches("\\d+")).toList();

    		if (numericPages.isEmpty()) {
    			throw new RuntimeException("No numeric pagination pages found");
    		}

    		WebElement target;

    		if (type.equalsIgnoreCase("first")) {
    			target = numericPages.get(0);
    			LoggerUtils.info("Clicking FIRST page: " + target.getText());

    		} else if (type.equalsIgnoreCase("last")) {
    			target = numericPages.get(numericPages.size() - 1);
    			LoggerUtils.info("Clicking LAST page: " + target.getText());

    		} else {
    			throw new IllegalArgumentException("Invalid value: use 'first' or 'last'");
    		}

    		// ✅ Click safely
    		Wait.waitForClickability(By.xpath("//a[normalize-space()='" + target.getText() + "']")).click();

    	} catch (Exception e) {
    		LoggerUtils.error("Failed to click " + type + " pagination");
    		throw new RuntimeException("Pagination click failed", e);
    	}
    }

//	==================================================react drop down====================================================
    /*
     * input:- By orderTypeInput = By.id("srTypeColAB") ref to input value:- String
     * orderType = "Services" value to select
     */
    public static void selectFromReactDropdown(By input, String value) {

    	LoggerUtils.info("Selecting: " + value);

    	WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(20));

    	WebElement field = Wait.waitForVisibility(input);

    	field.click();
    	field.clear();
    	field.sendKeys(value);

    	// wait until options appear with text (React safe)
    	wait.until(driver -> driver.findElements(By.xpath("//ul[contains(@class,'wrapUpSearchUl')]//li")).size() > 0
    			&& driver.findElements(By.xpath("//ul[contains(@class,'wrapUpSearchUl')]//li")).stream()
    					.anyMatch(el -> !el.getText().trim().isEmpty()));

    	// re-fetch options
    	List<WebElement> options = DriverFactory.getDriver()
    			.findElements(By.xpath("//ul[contains(@class,'wrapUpSearchUl')]//li"));

    	for (WebElement option : options) {
    		if (option.getText().trim().equalsIgnoreCase(value)) {
    			wait.until(ExpectedConditions.elementToBeClickable(option)).click();
    			LoggerUtils.info("Selected: " + value);
    			return;
    		}
    	}

    	throw new RuntimeException("Option not found: " + value);
    }

//====================================Click Radio Button Approve/Reject    ========================

    public static void selectActionForFile(String fileName, String action) {
    	String xpath = "//tr[td[contains(text(),'" + fileName + "')]]" + "//label[normalize-space()='" + action
    			+ "']/input";

    	WebElement radioBtn = Wait.waitForClickability(By.xpath(xpath));

    	radioBtn.click();
    }

    public static void clickSaveBtn(String fileName) {
    	String xpath = "//tr[td[contains(text(),'" + fileName + "')]]" + "//button[text()='Save']";

    	WebElement radioBtn = Wait.waitForClickability(By.xpath(xpath));

    	radioBtn.click();
    }

//===================================sucess===============================================
    public static boolean isSuccessMessageDisplayed() {

    	String text = Wait.waitForVisibility(By.xpath("//div[@class='errorResp']/div[1]")).getText().trim()
    			.toLowerCase();

    	return text.contains("success");
    }

    /*
     * ========================= validate
     * message======================================================================
     * == locator: msg: message to validate success, progress or failure
     */

    public static boolean validateMessage(By locator, String msg) {
    	String text = Wait.waitForVisibility(locator).getText().trim().toLowerCase();

    	LoggerUtils.info(text);
    	return text.contains(msg.toLowerCase());
    }

    /*
     * this function will find id from the end of the success/error message
     */

    public static String getIdFromMsg(By locator) {

    	String input = Wait.waitForVisibility(locator).getText();
    	Pattern pattern = Pattern.compile("\\d+$");
    	Matcher matcher = pattern.matcher(input);

    	if (matcher.find()) {
    		String id = matcher.group();
    		LoggerUtils.info("Extracted ID: " + id);
    		return id;
    	} else {
    		LoggerUtils.error("ID not found");
    		return "";
    	}

    }

    /*
     * this function is used for validating the success result of action performed
     * for 1. sr 2. order / draft order
     *
     * it will return true or false status along with the uid generated for this
     * action
     */

    public static Result checkResult(String type) {

    	Pattern srPattern = Pattern.compile("([A-Z]{3}-S\\d+)", Pattern.CASE_INSENSITIVE);
    	Pattern orderPattern = Pattern.compile("Order Number:\\s*([A-Z]{3}-O\\d+)", Pattern.CASE_INSENSITIVE);
    	Pattern draftPattern = Pattern.compile("Draft Order Number:\\s*(\\d+)", Pattern.CASE_INSENSITIVE);

    	Result result = new Result();
    	Matcher matcher = null;

    	switch (type.toLowerCase()) {

    	case "sr":

    		String srResultText = waitForSrResultText(srPattern);

    		LoggerUtils.info("SR result text captured: " + srResultText);

    		matcher = srPattern.matcher(srResultText);

    		boolean isSrCreated = srResultText.toLowerCase().contains(Constants.SR_CREATED_MSG.toLowerCase())
    				|| matcher.find();

    		result.setStatus(isSrCreated);

    		matcher = srPattern.matcher(srResultText);

    		break;

    	case "duplicate":

    		String duplicateText = DriverFactory.getDriver().findElement(By.tagName("body")).getText();

    		boolean isDuplicate = duplicateText.toLowerCase().contains(Constants.DUPLICATE_MSG.toLowerCase());

    		result.setStatus(isDuplicate);

    		LoggerUtils.info(Constants.DUPLICATE_MSG);

    		break;

    	case "order":
    		LoggerUtils.info("Order result validation not implemented yet");
    		break;

    	case "draft":
    		LoggerUtils.info("Draft result validation not implemented yet");
    		break;

    	default:
    		throw new IllegalArgumentException("Invalid type: " + type);
    	}

    	if (matcher != null && matcher.find()) {
    		result.setValue(matcher.group(1));
    		LoggerUtils.info("uid generated is " + result.getValue());
    	} else {
    		LoggerUtils.info("No id found");
    		result.setValue(null);
    	}

    	return result;
    }

    private static String waitForSrResultText(Pattern srPattern) {

    	WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(30));

    	return wait.until(driver -> {

    		String bodyText = driver.findElement(By.tagName("body")).getText();

    		boolean hasSrNumber = srPattern.matcher(bodyText).find();

    		boolean hasCreatedMessage = bodyText.toLowerCase().contains(Constants.SR_CREATED_MSG.toLowerCase());

    		if (hasSrNumber || hasCreatedMessage) {
    			return bodyText;
    		}

    		return null;
    	});
    }

    public static void confirmOrCancel(String action) {

    	By submitBtn = By.xpath("//button[text()='Submit']");
    	By confirmBtn = By.xpath("//button[text()='Confirm']");
    	By cancelBtn = By.xpath("//button[text()='Cancel']");
    	// Previous locator:
    	// By okBtn = By.xpath("//button[normalize-space()='Ok']");

    	By okBtn = By.xpath(
    			"//button[translate(normalize-space(.), 'abcdefghijklmnopqrstuvwxyz', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ')='OK']");

    	switch (action.toLowerCase()) {
    	case "confirm":
    		Action.click(confirmBtn, action);
    		break;

    	case "ok":
    		Action.click(okBtn, action);
    		break;

    	case "cancel":
    		Action.click(cancelBtn, action);
    		break;

    	case "submit":
    		Action.click(submitBtn, action);
    		break;

    	default:
    		LoggerUtils.error("no action found for " + action);
    	}
    }

    public static void loginToCRMPortal(String user, String password, String answer, String browser, String mode,
    		String url) {

    	DriverFactory.setDriver(browser, mode);

    	LoginPage loginPage = new LoginPage();

    	DriverFactory.getDriver().get(url);

    	Action.selectRadioByValue("userType", "NonVIL");

    	loginPage.login(user, password);
    	loginPage.clickLogin();

    	if (!loginPage.isSecurityQuestionPageDisplayed()) {
    		throw new RuntimeException(
    				"Security question page was not displayed " + "after submitting login credentials");
    	}

    	loginPage.enterSecurityAnswer(answer);
    	loginPage.clickSubmit();

    	if (!loginPage.isCrmHomePageDisplayed()) {
    		throw new RuntimeException("CRM home page was not displayed " + "after submitting the security answer");
    	}
    }

    public static void loginToCRMPortalWithCredentials(String user, String password, String answer) {

    	LoginPage loginPage = new LoginPage();

    	Action.selectRadioByValue("userType", "NonVIL");

    	loginPage.login(user, password);
    	loginPage.clickLogin();

    	if (!loginPage.isSecurityQuestionPageDisplayed()) {
    		throw new RuntimeException(
    				"Security question page was not displayed " + "after submitting login credentials");
    	}

    	loginPage.enterSecurityAnswer(answer);

    	loginPage.clickSubmit();

    }

    /*
     * this function is used for navigating on nav bar and perform actions params:
     * String action, String value
     *
     * @param action type of action need to perform(navigating, search or my
     * profile)
     *
     * @param value value to search or naviation tab (agent, admin, queue, lead,
     * FastTrack)
     */
    public static void navAction(NavActionType action, String value) {

    	By agentBy = By.xpath("//div[contains(@class,'d-lg-flex')]//a[@data-rr-ui-event-key='Agent']");
    	By queueBy = By.xpath("//div[contains(@class,'d-lg-flex')]//a[@data-rr-ui-event-key='Queue']");
    	By adminBy = By.xpath("//div[contains(@class,'d-lg-flex')]//a[@data-rr-ui-event-key='Admin']");
    	By leadBy = By.xpath("//div[contains(@class,'d-lg-flex')]//a[@data-rr-ui-event-key='Lead']");
    	By customer = By.xpath("//div[contains(@class,'d-lg-flex')]//a[@data-rr-ui-event-key='Customer']");
    	By fasttrackBy = By.xpath("//div[contains(@class,'d-lg-flex')]//a[@data-rr-ui-event-key='FastTrack']");

    	switch (action) {

    	case NAVIGATION:

    		if (value.equalsIgnoreCase("agent"))
    			Action.click(agentBy, "Agent Navigation");

    		else if (value.equalsIgnoreCase("queue"))
    			Action.click(queueBy, "Queue Navigation");

    		else if (value.equalsIgnoreCase("admin"))
    			Action.click(adminBy, "Admin Navigation");

    		else if (value.equalsIgnoreCase("lead"))
    			Action.click(leadBy, "Lead Navigation");

    		else if (value.equalsIgnoreCase("fasttrack"))
    			Action.click(fasttrackBy, "FastTrack Navigation");

    		else if (value.equalsIgnoreCase("customer"))
    			Action.click(customer, "Customer");

    		else
    			LoggerUtils.error("Unknown navigation menu : " + value);

    		break;

    	case SEARCH:

    		By searchNumberBy = By.xpath("//div[contains(@class,'topbar-search')]//input[@id='searchNumber']");

    		Action.sendKey(value, searchNumberBy, "Search Input");
    		break;

    	case PROFILE:

    		By clickBy = By.xpath("//div[contains(@class,'user-menu-wrapper')]//button");

    		Action.click(clickBy, "Profile Menu");
    		break;

    	default:
    		LoggerUtils.error("No action found for : " + action);
    	}
    }

    /*
     * =============================================================================
     * use this function to scroll the element to the center of the screen
     *
     * @param driver Webdriver
     *
     * @param element By of element need to locate at the center
     * =============================================================================
     */

    public static void scrollToCenter(WebDriver driver, WebElement element) {

    	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center',inline:'center'});",
    			element);

    }

    public static boolean clickOkIfDisplayed() {

    	By okBtn = By.xpath("//button[translate(normalize-space(.), " + "'abcdefghijklmnopqrstuvwxyz', "
    			+ "'ABCDEFGHIJKLMNOPQRSTUVWXYZ')='OK']");

    	try {

    		WebDriverWait shortWait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(3));

    		WebElement okButton = shortWait.until(ExpectedConditions.elementToBeClickable(okBtn));

    		LoggerUtils.info("OK button is displayed. Clicking it.");

    		okButton.click();

    		LoggerUtils.info("OK button clicked successfully.");

    		return true;

    	} catch (Exception e) {

    		LoggerUtils.info("OK button is not displayed. Skipping OK click.");

    		return false;
    	}
    }

    public static void selectNativeDateRange(By fromLocator, By toLocator, int fromDays, int toDays) {

    	LocalDate today = LocalDate.now();

    	LocalDate fromDate = today.plusDays(fromDays);

    	LocalDate toDate = today.plusDays(toDays);

    	if (fromDate.isAfter(toDate)) {
    		throw new IllegalArgumentException("Valid From cannot be after Valid To");
    	}

    	Action.selectNativeDate(fromLocator, fromDate, "Valid From");

    	Action.selectNativeDate(toLocator, toDate, "Valid To");

    	LoggerUtils.info("Notification validity selected: " + fromDate + " to " + toDate);
    }

    public static String getTestDataFilePath(String fileName) {

    	File file = new File(System.getProperty("user.dir") + File.separator + "src" + File.separator + "test"
    			+ File.separator + "resources" + File.separator + "testdata" + File.separator + fileName);

    	if (!file.exists() || !file.isFile()) {

    		throw new RuntimeException("Test data file does not exist: " + file.getAbsolutePath());
    	}

    	return file.getAbsolutePath();
    }

    public static void approveAndSaveAllTemplates(String templateId) {

    	List<WebElement> rows = DriverFactory.getDriver()
    			.findElements(By.xpath("//tbody/tr[td[3]//button[normalize-space()='" + templateId + "']]"));

    	int count = rows.size();

    	for (int i = 1; i <= count; i++) {

    		By approveRadio = By.xpath("(//tbody/tr[td[3]//button[normalize-space()='" + templateId + "']])[" + i + "]"
    				+ "//label[normalize-space()='Approve']/input");

    		By saveButton = By.xpath("(//tbody/tr[td[3]//button[normalize-space()='" + templateId + "']])[" + i + "]"
    				+ "//button[normalize-space()='Save']");

    		Action.click(approveRadio, "Approve");
    		LoggerUtils.info("Approve template with id " + templateId);
    		Action.click(saveButton, "Save Btn");
    		LoggerUtils.info("Save template with id " + templateId);

    	}
    }

    public static void clickSaveOrSubmit(String button) {

    	By saveButton = By.xpath("//button[normalize-space()='Save']");
    	By submitButton = By.xpath("//button[normalize-space()='Submit']");

    	switch (button.toLowerCase()) {
    	case "submit":
    		Action.click(submitButton, button);
    		break;

    	case "save":
    		Action.click(saveButton, button);
    		break;

    	default:
    		LoggerUtils.error("Select a valid button");
    		break;
    	}
    }


    /*
     *
     */
    public static void captureModule(Scenario scenario) {


    	LoggerUtils.info("********** INSIDE Get source Tag Name **************");

        scenario.getSourceTagNames()
                .stream()
                .filter(tag ->
                        tag.equalsIgnoreCase(
                                "@AgentOnboarding")
                        ||
                        tag.equalsIgnoreCase(
                                "@SR")
                        ||
                        tag.equalsIgnoreCase(
                                "@UpdateProfile")
                        ||
                        tag.equalsIgnoreCase(
                                "@PinPuk")
                        ||
                        tag.equalsIgnoreCase(
                                "@CustomerCommunication"))
                .findFirst()
                .ifPresent(
                        tag -> ModuleSummary
                                .increment(
                                        tag.replace("@", "")));
    }
}

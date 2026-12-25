package pageObjects;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import base.InteractionSessionContext;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.openqa.selenium.StaleElementReferenceException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.AgentSessionContext;

import base.BasePage;
import base.DriverFactory;
import base.UserManager;
import core.Action;
import core.LoggerUtils;
import core.Wait;
import utils.Utils;

public class Customer360Page extends BasePage {

	private WebDriverWait wait;

//	==================================================================================================================
//											Locator
//	========================================================================================================

	private final By loggedInAgentName = By
			.xpath("//div[normalize-space()='Agent ID']/following-sibling::div[contains(@class,'arc-value')]/div[1]");

	private final By loggedInAgentEmail = By.xpath(
			"//div[normalize-space()='Agent ID']/following-sibling::div[contains(@class,'arc-value')]//div[contains(@class,'arc-sub-value')]");

	private By customer360Header = By.xpath("//h1[contains(text(),'Customer 360')]");
	private By clickOnSerchCustomer = By
			.xpath("//div[@class='mx-2 top-nav-bar-search-mobile d-lg-none']//span[@title='Search']//*[name()='svg']");
	private final By navigateToCustomer360 = By.xpath("");
	private By customerProfile = By.xpath("//div[@aria-controls='panel-customer_profile' and @aria-selected='true']");
	private By circleName = By.xpath("//div[text()='Cricle Name']/following-sibling::div");
	private By fullName = By.xpath("//div[text()='Full Name']/following-sibling::div");
	private By quickLink = By.xpath("//*[@id='quickLinksSelect']");

//	-------------------------------------------Tab Locators-------------------------------------------
	private By tokenTabs = By.xpath("//div[@id='token']");
	private By getNewToken = By.xpath("//button[text()='Get New Token']");
	private By msisdn = By.xpath("//label[text()='MSISDN']/following-sibling::p");
	private By sRTable = By.xpath("//table[contains(@class,'custom-cmn-table')]");
	private By srTableBody = By.xpath("//table[contains(@class,'preference-table')]//tbody/tr");
	private By irTableBody = By.xpath("//table[contains(@class,'preference-table')]//tbody/tr");

	/*
	 * -----------------------------------------------------------------------------
	 * ---------------------------------- Widget Locators
	 * -----------------------------------------------------------------------------
	 * ----------------------------------
	 */
	private By serviceRequest = By.xpath("//span[normalize-space()='Service Request']");
	private By interactionHistory = By.xpath("//span[normalize-space()='Interaction']");
	private By customerProfileTab = By.xpath("//span[normalize-space()='Customer Profile']");
	private By contactDetailsTab = By.xpath("//span[normalize-space()='Contact Details']");
	private By addressDetailsTab = By.xpath("//span[normalize-space()='Address Details']");
	private By billingDetailsTab = By.xpath("//span[normalize-space()='Billing Details']");
	private By billingHistoryTab = By.xpath("//span[normalize-space()='Billing History']");
	private By interactionHistoryTab = By.xpath("//span[normalize-space()='Interaction History']");
	private By installedAssetTab = By.xpath("//span[normalize-space()='Installed Asset']");
	private By serviceRequestTab = By.xpath("//span[normalize-space()='Service Request']");
	private By communicationTab = By.xpath("//span[normalize-space()='Communication']");
	private By activityHistoryTab = By.xpath("//span[normalize-space()='Activity History']");
	private By accountHierarchyTab = By.xpath("//span[normalize-space()='Account Hierarchy']");
	private By waiverTab = By.xpath("//span[normalize-space()='Waiver']");
	private By orderTab = By.xpath("//span[normalize-space()='Order']");
	private By networkTab = By.xpath("//span[normalize-space()='Network']");
	private By guidedJourneyTab = By.xpath("//span[normalize-space()='Guided Journey']");

	// =====================================================================================================================
//  Interaction Tab Locators
//=====================================================================================================================

	private final By interactionTab = By.xpath("//div[@title='Interaction' and @aria-controls='panel-interaction']");
	
	private final By activeInteractionTab = By
			.xpath("//div[@title='Interaction' and @aria-controls='panel-interaction' and @aria-selected='true']");

	private final String interactionTableXpath = "(//div[@id='panel-interaction']//table["
			+ "contains(@class,'preference-table')" + " and .//th[contains(normalize-space(.),'Interaction ID')]"
			+ " and .//th[contains(normalize-space(.),'User ID')]"
			+ " and .//th[contains(normalize-space(.),'Start Date and Time')]" + "])[1]";

	private final By interactionTable = By.xpath(interactionTableXpath);

	private final By interactionRows = By.xpath(interactionTableXpath + "//tbody/tr[td]");

	private final By interactionNoRecords = By
			.xpath("//div[@id='panel-interaction']//*[contains(normalize-space(),'No records found')]");

	private final By interactionLoader = By.xpath("//div[@id='panel-interaction']//*[contains(@class,'spinner')"
			+ " or contains(@class,'loader')" + " or @role='progressbar']");

	private final By latestInteractionRow = By.xpath("(" + interactionTableXpath + "//tbody/tr[td])[1]");

	private final By latestInteractionId = By.xpath("(" + interactionTableXpath + "//tbody/tr[td])[1]/td[2]");

	private final By latestAgentName = By.xpath("(" + interactionTableXpath + "//tbody/tr[td])[1]/td[3]");

	private final By latestAgentUsername = By.xpath("(" + interactionTableXpath + "//tbody/tr[td])[1]/td[4]");

	private final By latestDivision = By.xpath("(" + interactionTableXpath + "//tbody/tr[td])[1]/td[5]");

	private final By latestPosition = By.xpath("(" + interactionTableXpath + "//tbody/tr[td])[1]/td[6]");

	private final By latestStartDateTime = By.xpath("(" + interactionTableXpath + "//tbody/tr[td])[1]/td[7]");

	private final By latestEndDateTime = By.xpath("(" + interactionTableXpath + "//tbody/tr[td])[1]/td[8]");

	private final By latestDuration = By.xpath("(" + interactionTableXpath + "//tbody/tr[td])[1]/td[9]");

	private final By latestMedia = By.xpath("(" + interactionTableXpath + "//tbody/tr[td])[1]/td[10]");

	private final By latestSubMedia = By.xpath("(" + interactionTableXpath + "//tbody/tr[td])[1]/td[11]");

	private final By latestWrapUpStatus = By.xpath("(" + interactionTableXpath + "//tbody/tr[td])[1]/td[12]");

	private final By latestCustomerMood = By.xpath("(" + interactionTableXpath + "//tbody/tr[td])[1]/td[13]");

	private final By interactionTableHeaders = By.xpath(interactionTableXpath + "//thead//th");

	// Token Locators

	private final By getNewTokenButton = By.xpath("//button[normalize-space()='Get New Token']");

	private final By tokenCard = By
			.xpath("//div[contains(@class,'crm-card') and .//label[normalize-space()='Token Number']]");

	private final By tokenNumber = By.xpath(
			"//div[contains(@class,'crm-card')]//label[normalize-space()='Token Number']/following-sibling::p[1]");

	private final By tokenDateTime = By.xpath(
			"//div[contains(@class,'crm-card')]//label[normalize-space()='Date & Time']/following-sibling::p[1]");

	private final By tokenMsisdn = By
			.xpath("//div[contains(@class,'crm-card')]//label[normalize-space()='MSISDN']/following-sibling::p[1]");

	private final By tokenPurpose = By
			.xpath("//div[contains(@class,'crm-card')]//label[normalize-space()='Purpose']/following-sibling::p[1]");
	
	private final By latestInteractionIdCell = By.xpath(
	        "(" + interactionTableXpath + "//tbody/tr[td])[1]/td[1]"
	);
	
	private final By customerSearchInput = By.xpath(
	        "//div[contains(@class,'topbar-search')]//input[@id='searchNumber']"
	);
	
//	===============================================================================================================
//											Actions
//  ===============================================================================================================

	public boolean isCustomer360PageDisplayed() {
		return Wait.waitForVisibility(customer360Header).isDisplayed();
	}
	
	public boolean isHomePageDisplayed() {
	    try {
	        LoggerUtils.info("Validating redirection to Home page");

	        boolean displayed = Wait.waitForVisibility(customerSearchInput)
	                .isDisplayed();

	        LoggerUtils.info("Home page displayed status: " + displayed);

	        return displayed;

	    } catch (Exception e) {
	        LoggerUtils.error(
	                "Home page was not displayed after ending interaction: "
	                        + e.getMessage()
	        );

	        return false;
	    }
	}


	public boolean isCustomer360Displayed() {
		try {
			LoggerUtils.info("Verifying customer 360 details are displayed");
			return isUserDetailsVisible();
		} catch (Exception e) {
			LoggerUtils.error("Customer details not displayed: " + e.getMessage());
			return false;
		}
	}

	/*
	 * =============================================================================
	 * ================================== Quick Link
	 * =============================================================================
	 * ==================================
	 */

	public void openTokenManagement() {
		Utils.waitAndSelectDropdownByText(quickLink, "Token Management");
	}

	/*
	 * =============================================================================
	 * ================================== Verify customer communication history
	 * =============================================================================
	 * ==================================
	 */
	public void openCustCommunicationSection() {
		click(communicationTab, "Communication");
	}

	public void navigateToCommunicationSMSSection() {

	}

//    -------------------------------------------------Widget Actions-----------------------------------------------------

	public boolean isUserDetailsVisible() {
		return Wait.waitForVisibility(fullName).isDisplayed();
	}

	public boolean isWidgetDisplayed() {
		return isCustomerProfileTabVisible() && isContactDetailsTabVisible() && isAddressDetailsTabVisible()
				&& isInteractionHistoryTabVisible() && isServiceRequestTabVisible();
	}

	/*
	 * =============================================================================
	 * ==================================== helper functions for IsWidgetDisplayed()
	 * =============================================================================
	 * ========================================
	 */
	public boolean isCustomerProfileTabVisible() {
		return Wait.waitForVisibility(customerProfileTab).isDisplayed();
	}

	public boolean isContactDetailsTabVisible() {
		return Wait.waitForVisibility(contactDetailsTab).isDisplayed();
	}

	public boolean isAddressDetailsTabVisible() {
		return Wait.waitForVisibility(addressDetailsTab).isDisplayed();
	}

	public boolean isBillingDetailsTabVisible() {
		return Wait.waitForVisibility(billingDetailsTab).isDisplayed();
	}

	public boolean isBillingHistoryTabVisible() {
		return Wait.waitForVisibility(billingHistoryTab).isDisplayed();
	}

	public boolean isInteractionHistoryTabVisible() {
		return Wait.waitForVisibility(interactionHistoryTab).isDisplayed();
	}

	public boolean isInstalledAssetTabVisible() {
		return Wait.waitForVisibility(installedAssetTab).isDisplayed();
	}

	public boolean isServiceRequestTabVisible() {
		return Wait.waitForVisibility(serviceRequestTab).isDisplayed();
	}

	public boolean isCommunicationTabVisible() {
		return Wait.waitForVisibility(communicationTab).isDisplayed();
	}

	public boolean isActivityHistoryTabVisible() {
		return Wait.waitForVisibility(activityHistoryTab).isDisplayed();
	}

	public boolean isAccountHierarchyTabVisible() {
		return Wait.waitForVisibility(accountHierarchyTab).isDisplayed();
	}

	public boolean isWaiverTabVisible() {
		return Wait.waitForVisibility(waiverTab).isDisplayed();
	}

	public boolean isOrderTabVisible() {
		return Wait.waitForVisibility(orderTab).isDisplayed();
	}

	public boolean isNetworkTabVisible() {
		return Wait.waitForVisibility(networkTab).isDisplayed();
	}

	public boolean isGuidedJourneyTabVisible() {
		return Wait.waitForVisibility(guidedJourneyTab).isDisplayed();
	}

	/*
	 * =============================================================================
	 *                                  Tab Actions
	 * =============================================================================

	 */

	public void clickServiceRequest() {
		click(serviceRequest, "Service Request Tab");
	}

	public void clickInteractionHistory() {
		click(interactionHistory, "Interaction History Tab");
	}

	public void clickOrder() {
		Utils.clickHiddenView(orderTab, "Order");
	}

	public void verifySRDetails() {
		Utils.getItemsDetails(serviceRequest);
	}

	public boolean isIRDisplayed() {
		return Utils.isTableNotEmpty(irTableBody);
	}

	public boolean isSRDisplayed() {
		return Utils.isTableNotEmpty(srTableBody);
	}

	// =====================================================================================================================
//  Interaction Tab Actions
//=====================================================================================================================

	public void openInteractionTab() {
		LoggerUtils.info("Opening Interaction tab");

		WebElement interactionTabElement = Wait.waitForClickability(interactionTab);

		interactionTabElement.click();

		LoggerUtils.info("Clicked Interaction tab");

		Wait.waitForVisibility(activeInteractionTab);

		LoggerUtils.info("Interaction tab is active");
	}

	public boolean isInteractionTableDisplayed() {
		try {
			LoggerUtils.info("Validating Interaction table with User ID column");

			WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(30));

			WebElement table = wait.until(ExpectedConditions.visibilityOfElementLocated(interactionTable));

			LoggerUtils.info("Interaction table displayed successfully");

			return table.isDisplayed();

		} catch (Exception e) {
			LoggerUtils.error("Interaction table is not displayed: " + e.getMessage());

			return false;
		}
	}

	public int getInteractionRowCount() {
	    try {
	        LoggerUtils.info("Waiting for stable Interaction rows");

	        WebDriverWait wait = new WebDriverWait(
	                DriverFactory.getDriver(),
	                Duration.ofSeconds(20)
	        );

	        Integer rowCount = wait.ignoring(
	                org.openqa.selenium.StaleElementReferenceException.class
	        ).until(driver -> {

	            List<WebElement> rows = driver.findElements(interactionRows);

	            long visibleRowCount = rows.stream()
	                    .filter(row -> {
	                        try {
	                            return row.isDisplayed();
	                        } catch (org.openqa.selenium.StaleElementReferenceException e) {
	                            return false;
	                        }
	                    })
	                    .count();

	            if (visibleRowCount > 0) {
	                return (int) visibleRowCount;
	            }

	            return null;
	        });

	        LoggerUtils.info("Interaction row count: " + rowCount);

	        return rowCount;

	    } catch (Exception e) {
	        LoggerUtils.error(
	                "Unable to fetch stable Interaction row count: "
	                        + e.getMessage()
	        );
	        return 0;
	    }
	}

	public boolean isLatestInteractionRecordDisplayed() {
	    try {
	        LoggerUtils.info("Waiting for latest stable Interaction record");

	        WebDriverWait wait = new WebDriverWait(
	                DriverFactory.getDriver(),
	                Duration.ofSeconds(30)
	        );

	        WebElement latestRow = wait
	                .ignoring(org.openqa.selenium.StaleElementReferenceException.class)
	                .until(ExpectedConditions.refreshed(
	                        ExpectedConditions.visibilityOfElementLocated(
	                                latestInteractionRow
	                        )
	                ));

	        if (!latestRow.isDisplayed()) {
	            return false;
	        }

	        boolean dataLoaded = waitForLatestInteractionDataToLoad();

	        LoggerUtils.info(
	                "Latest Interaction record data-loaded status: " + dataLoaded
	        );

	        return dataLoaded;

	    } catch (Exception e) {
	        LoggerUtils.error(
	                "Latest Interaction record is not displayed: "
	                        + e.getMessage()
	        );
	        return false;
	    }
	}

	public String getLatestInteractionId() {
		return getLatestInteractionValueByColumn("Interaction ID");
	}

	public String getLatestUserId() {
		return getLatestInteractionValueByColumn("User ID");
	}

	public String getLatestAgentName() {
		return getLatestInteractionValueByColumn("Agent Name");
	}

	public String getLatestAgentUsername() {
		return getLatestInteractionValueByColumn("Agent Username");
	}

	public String getLatestDivision() {
		return getLatestInteractionValueByColumn("Division");
	}

	public String getLatestPosition() {
		return getLatestInteractionValueByColumn("Position");
	}

	public String getLatestStartDateTime() {
		return getLatestInteractionValueByColumn("Start Date and Time");
	}

	public String getLatestEndDateTime() {
		return getLatestInteractionValueByColumn("End Date and Time");
	}

	public String getLatestDuration() {
		return getLatestInteractionValueByColumn("Duration");
	}

	public String getLatestMedia() {
		return getLatestInteractionValueByColumn("Media");
	}

	public String getLatestSubMedia() {
		return getLatestInteractionValueByColumn("Sub Media");
	}

	public String getLatestWrapUpStatus() {
		return getLatestInteractionValueByColumn("Wrap Up Status");
	}

	public String getLatestCustomerMood() {
		return getLatestInteractionValueByColumn("Customer Mood");
	}

	public boolean isLatestInteractionIdGenerated() {
	    String interactionId = getLatestInteractionId();

	    LoggerUtils.info("Latest Interaction ID: " + interactionId);

	    return interactionId != null
	            && !interactionId.isBlank()
	            && !interactionId.equals("-")
	            && !interactionId.equalsIgnoreCase("Loading...")
	            && interactionId.matches("\\d+");
	}

	public boolean isLatestAgentNameDisplayed() {
		String agentName = getLatestAgentName();

		LoggerUtils.info("Latest Agent Name: " + agentName);

		return agentName != null && !agentName.isBlank() && !agentName.equals("-");
	}

	public boolean isLatestAgentUsernameDisplayed() {
		String agentUsername = getLatestAgentUsername();

		LoggerUtils.info("Latest Agent Username: " + agentUsername);

		return agentUsername != null && !agentUsername.isBlank() && !agentUsername.equals("-");
	}

	public boolean isLatestStartDateTimeDisplayed() {
		String startDateTime = getLatestStartDateTime();

		LoggerUtils.info("Latest Start Date and Time: " + startDateTime);

		return startDateTime != null && !startDateTime.isBlank() && !startDateTime.equals("-");
	}

	public boolean isLatestMediaDisplayed() {
		String media = getLatestMedia();

		LoggerUtils.info("Latest Media: " + media);

		return media != null && !media.isBlank() && !media.equals("-");
	}

	public boolean isLatestInteractionBasicDetailsValid() {

	    if (!waitForLatestInteractionDataToLoad()) {
	        LoggerUtils.error(
	                "Interaction details validation stopped because data is still loading"
	        );
	        return false;
	    }

	    return isLatestInteractionIdGenerated()
	            && isLatestUserIdDisplayed()
	            && isLatestAgentNameDisplayed()
	            && isLatestStartDateTimeDisplayed()
	            && isLatestMediaDisplayed();
	}

	public boolean isLatestInteractionCreatedToday() {
		try {
			String startDateTime = getLatestStartDateTime();

			LoggerUtils.info("Validating latest interaction date: " + startDateTime);

			String today = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH));

			return startDateTime.contains(today);

		} catch (Exception e) {
			LoggerUtils.error("Latest interaction date validation failed: " + e.getMessage());
			return false;
		}
	}

	public boolean isLatestInteractionCreatedWithinMinutes(long minutes) {
		try {
			String startDateTime = getLatestStartDateTime();

			LoggerUtils.info("Validating latest interaction time: " + startDateTime);

			LocalDateTime interactionTime;

			if (startDateTime.contains("T")) {
				// Handles format like: 2026-08-12T17:29:03.896199
				interactionTime = LocalDateTime.parse(startDateTime);
			} else {
				// Handles format like: 12-Aug-2026 17:29:03
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss", Locale.ENGLISH);

				interactionTime = LocalDateTime.parse(startDateTime, formatter);
			}

			LocalDateTime now = LocalDateTime.now();

			long difference = Math.abs(Duration.between(interactionTime, now).toMinutes());

			LoggerUtils.info("Interaction time difference in minutes: " + difference);

			return difference <= minutes;

		} catch (Exception e) {
			LoggerUtils.error("Latest interaction time validation failed: " + e.getMessage());
			return false;
		}
	}

	public String getLoggedInAgentName() {
		return Wait.waitForVisibility(loggedInAgentName).getText().trim();
	}

	public String getLoggedInAgentEmail() {
		return Wait.waitForVisibility(loggedInAgentEmail).getText().trim();
	}

	public boolean validateLatestInteractionAgentNameWithLoggedInAgent() {
	    try {
	        String expectedAgentName =
	                AgentSessionContext.getLoggedInAgentName();

	        String actualAgentName =
	                getLatestAgentName();

	        LoggerUtils.info(
	                "Validating latest interaction Agent Name"
	                        + " | Expected: " + expectedAgentName
	                        + " | Actual: " + actualAgentName
	        );

	        if (!isValidAgentName(expectedAgentName)) {
	            LoggerUtils.error(
	                    "Expected logged-in Agent Name is invalid: "
	                            + expectedAgentName
	            );
	            return false;
	        }

	        if (!isValidAgentName(actualAgentName)) {
	            LoggerUtils.error(
	                    "Actual Interaction Agent Name is invalid: "
	                            + actualAgentName
	            );
	            return false;
	        }

	        boolean matches =
	                normalizeAgentName(expectedAgentName)
	                        .equals(normalizeAgentName(actualAgentName));

	        LoggerUtils.info("Agent Name match result: " + matches);

	        return matches;

	    } catch (Exception e) {
	        LoggerUtils.error(
	                "Agent Name validation failed: " + e.getMessage()
	        );
	        return false;
	    }
	}
	
	private boolean isValidAgentName(String name) {
	    return name != null
	            && !name.isBlank()
	            && !name.equals("-")
	            && !name.equalsIgnoreCase("NA")
	            && !name.equalsIgnoreCase("N/A");
	}
	
	private String normalizeAgentName(String name) {
	    return name == null
	            ? ""
	            : name.trim()
	                  .replaceAll("\\s+", " ")
	                  .toLowerCase(Locale.ENGLISH);
	}


	private int getInteractionColumnIndex(String columnName) {

	    List<WebElement> headers = DriverFactory.getDriver()
	            .findElements(interactionTableHeaders);

	    for (int i = 0; i < headers.size(); i++) {
	        try {
	            String headerText = headers.get(i)
	                    .getText()
	                    .trim();

	            LoggerUtils.info(
	                    "Header index "
	                            + (i + 1)
	                            + " : "
	                            + headerText
	            );

	            if (headerText.equalsIgnoreCase(columnName)) {
	                return i + 1;
	            }

	        } catch (StaleElementReferenceException e) {
	            throw e;
	        }
	    }

	    throw new RuntimeException(
	            "Column not found in Interaction table: "
	                    + columnName
	    );
	}

	private String getLatestInteractionValueByColumn(
	        String columnName) {

	    try {
	        WebDriverWait wait = new WebDriverWait(
	                DriverFactory.getDriver(),
	                Duration.ofSeconds(20)
	        );

	        return wait
	                .ignoring(StaleElementReferenceException.class)
	                .until(driver -> {

	                    int columnIndex =
	                            getInteractionColumnIndex(columnName);

	                    By cellLocator = By.xpath(
	                            "(" + interactionTableXpath
	                                    + "//tbody/tr[td])[1]/td["
	                                    + columnIndex
	                                    + "]"
	                    );

	                    WebElement cell =
	                            driver.findElement(cellLocator);

	                    if (!cell.isDisplayed()) {
	                        return null;
	                    }

	                    String title = cell.getAttribute("title");

	                    String value;

	                    if (title != null
	                            && !title.trim().isEmpty()
	                            && !title.equals("-")) {

	                        value = title.trim();

	                    } else {
	                        value = cell.getText().trim();
	                    }

	                    return value.isEmpty() ? null : value;
	                });

	    } catch (Exception e) {
	        throw new RuntimeException(
	                "Unable to read latest Interaction value for column: "
	                        + columnName,
	                e
	        );
	    }
	}

	public void logLatestInteractionRowValues() {

		List<WebElement> cells = DriverFactory.getDriver()
				.findElements(By.xpath("(" + interactionTableXpath + "//tbody/tr[td])[1]/td"));

		LoggerUtils.info("Latest interaction row cell count: " + cells.size());

		for (int i = 0; i < cells.size(); i++) {
			String title = cells.get(i).getAttribute("title");
			String text = cells.get(i).getText();

			LoggerUtils.info("Cell " + (i + 1) + " | text=" + text + " | title=" + title);
		}
	}

	public boolean validateLatestInteractionAgentUsernameWithLoggedInUser() {
		try {
			String expectedUsername = UserManager.getCurrentUsername();
			String actualUsername = getLatestAgentUsername();

			LoggerUtils
					.info("Validating Agent Username | Expected: " + expectedUsername + " | Actual: " + actualUsername);

			return expectedUsername != null && actualUsername != null
					&& actualUsername.equalsIgnoreCase(expectedUsername);

		} catch (Exception e) {
			LoggerUtils.error("Agent username validation failed: " + e.getMessage());
			return false;
		}
	}

	public void clickGetNewToken() {
		LoggerUtils.info("Clicking Get New Token button");

		Wait.waitForClickability(getNewTokenButton).click();

		LoggerUtils.info("Get New Token button clicked");

		Wait.waitForVisibility(tokenCard);
	}

	public boolean isTokenNumberVisible() {
		try {
			LoggerUtils.info("Validating token number is visible");

			Wait.waitForVisibility(tokenCard);

			String tokenText = Wait.waitForVisibility(tokenNumber).getText().trim();

			LoggerUtils.info("Token number displayed: " + tokenText);

			return tokenText != null && !tokenText.isBlank() && tokenText.matches("\\d+");

		} catch (Exception e) {
			LoggerUtils.error("Token number is not visible: " + e.getMessage());
			return false;
		}
	}

	private void logInteractionPanelDetails() {
		try {
			List<WebElement> panels = DriverFactory.getDriver().findElements(By.id("panel-interaction"));

			LoggerUtils.info("Interaction panel count: " + panels.size());

			if (!panels.isEmpty()) {
				String panelText = panels.get(0).getText().trim();

				LoggerUtils.info("Interaction panel displayed: " + panels.get(0).isDisplayed());

				LoggerUtils.info("Interaction panel text: " + panelText);
			}

			int tableCount = DriverFactory.getDriver().findElements(By.xpath("//div[@id='panel-interaction']//table"))
					.size();

			LoggerUtils.info("Tables found inside Interaction panel: " + tableCount);

			int headerCount = DriverFactory.getDriver().findElements(By.xpath("//div[@id='panel-interaction']//th"))
					.size();

			LoggerUtils.info("Headers found inside Interaction panel: " + headerCount);

		} catch (Exception e) {
			LoggerUtils.error("Unable to log Interaction panel details: " + e.getMessage());
		}
	}

	public boolean isLatestUserIdDisplayed() {
		String userId = getLatestUserId();

		LoggerUtils.info("Latest Interaction User ID: " + userId);

		return userId != null && !userId.isBlank() && !userId.equals("-");
	}
	
	public String captureLoggedInAgentName() {

	    LoggerUtils.info("Waiting for valid logged-in Agent Name");

	    WebDriverWait wait = new WebDriverWait(
	            DriverFactory.getDriver(),
	            Duration.ofSeconds(30)
	    );

	    String agentName = wait.until(driver -> {
	        try {
	            WebElement element = driver.findElement(loggedInAgentName);

	            if (!element.isDisplayed()) {
	                return null;
	            }

	            String value = element.getText().trim();

	            LoggerUtils.info("Current Agent Name value: " + value);

	            if (value.isBlank()
	                    || value.equals("-")
	                    || value.equalsIgnoreCase("NA")
	                    || value.equalsIgnoreCase("N/A")) {
	                return null;
	            }

	            return value;

	        } catch (Exception e) {
	            return null;
	        }
	    });

	    AgentSessionContext.setLoggedInAgentName(agentName);

	    LoggerUtils.info(
	            "Valid logged-in Agent Name captured and stored: " + agentName
	    );

	    return agentName;
	}
	
	
	private boolean waitForLatestInteractionDataToLoad() {
	    try {
	        LoggerUtils.info("Waiting for latest Interaction data to finish loading");

	        WebDriverWait wait = new WebDriverWait(
	                DriverFactory.getDriver(),
	                Duration.ofSeconds(30)
	        );

	        Boolean loaded = wait
	                .ignoring(org.openqa.selenium.StaleElementReferenceException.class)
	                .until(driver -> {

	                    List<WebElement> cells =
	                            driver.findElements(latestInteractionIdCell);

	                    if (cells.isEmpty()) {
	                        LoggerUtils.info("Latest Interaction ID cell is not available yet");
	                        return null;
	                    }

	                    WebElement cell = cells.get(0);

	                    String title = cell.getAttribute("title");
	                    String text = cell.getText().trim();

	                    String value =
	                            title != null && !title.isBlank() && !title.equals("-")
	                                    ? title.trim()
	                                    : text;

	                    LoggerUtils.info(
	                            "Current latest Interaction ID value: " + value
	                    );

	                    if (value.isBlank()
	                            || value.equals("-")
	                            || value.equalsIgnoreCase("Loading...")
	                            || value.equalsIgnoreCase("Loading")) {

	                        return null;
	                    }

	                    return value.matches("\\d+") ? true : null;
	                });

	        LoggerUtils.info("Latest Interaction data loaded successfully");

	        return Boolean.TRUE.equals(loaded);

	    } catch (Exception e) {
	        LoggerUtils.error(
	                "Latest Interaction data did not finish loading: "
	                        + e.getMessage()
	        );
	        return false;
	    }
	}
	
	public String captureLatestInteractionId() {

	    LoggerUtils.info("Capturing latest Interaction ID");

	    if (!waitForLatestInteractionDataToLoad()) {
	        throw new RuntimeException(
	                "Interaction data did not finish loading"
	        );
	    }

	    String interactionId = getLatestInteractionId();

	    if (interactionId == null
	            || interactionId.isBlank()
	            || !interactionId.matches("\\d+")) {

	        throw new RuntimeException(
	                "Latest Interaction ID is invalid: " + interactionId
	        );
	    }

	    InteractionSessionContext.setInteractionId(interactionId);

	    LoggerUtils.info(
	            "Latest Interaction ID captured and stored: "
	                    + interactionId
	    );

	    return interactionId;
	}
	
	public boolean isCapturedInteractionEnded() {

	    try {
	        String capturedInteractionId =
	                InteractionSessionContext.getInteractionId();

	        if (capturedInteractionId == null
	                || capturedInteractionId.isBlank()) {

	            LoggerUtils.error(
	                    "Captured Interaction ID is not available"
	            );

	            return false;
	        }

	        LoggerUtils.info(
	                "Validating closure of captured Interaction ID: "
	                        + capturedInteractionId
	        );

	        Wait.waitForVisibility(activeInteractionTab);
	        Wait.waitForVisibility(interactionTable);

	        int interactionIdColumn =
	                getInteractionColumnIndex("Interaction ID");

	        int endDateColumn =
	                getInteractionColumnIndex("End Date and Time");

	        LoggerUtils.info(
	                "Interaction ID column index: " + interactionIdColumn
	        );

	        LoggerUtils.info(
	                "End Date and Time column index: " + endDateColumn
	        );

	        By capturedInteractionRow = By.xpath(
	                "(" + interactionTableXpath
	                        + "//tbody/tr[td["
	                        + interactionIdColumn
	                        + "][@title='"
	                        + capturedInteractionId
	                        + "' or normalize-space(.)='"
	                        + capturedInteractionId
	                        + "']])[1]"
	        );

	        WebDriverWait explicitWait = new WebDriverWait(
	                DriverFactory.getDriver(),
	                Duration.ofSeconds(30)
	        );

	        String endDateTime = explicitWait
	                .ignoring(StaleElementReferenceException.class)
	                .until(driver -> {

	                    List<WebElement> matchingRows =
	                            driver.findElements(capturedInteractionRow);

	                    if (matchingRows.isEmpty()) {

	                        LoggerUtils.info(
	                                "Captured Interaction row is not available yet: "
	                                        + capturedInteractionId
	                        );

	                        return null;
	                    }

	                    WebElement matchingRow = matchingRows.get(0);

	                    WebElement endDateCell = matchingRow.findElement(
	                            By.xpath("./td[" + endDateColumn + "]")
	                    );

	                    String titleValue =
	                            endDateCell.getAttribute("title");

	                    String visibleText =
	                            endDateCell.getText().trim();

	                    String endDateValue;

	                    if (titleValue != null
	                            && !titleValue.isBlank()
	                            && !titleValue.equals("-")) {

	                        endDateValue = titleValue.trim();

	                    } else {

	                        endDateValue = visibleText;
	                    }

	                    LoggerUtils.info(
	                            "Current End Date and Time for Interaction "
	                                    + capturedInteractionId
	                                    + ": "
	                                    + endDateValue
	                    );

	                    if (endDateValue == null
	                            || endDateValue.isBlank()
	                            || endDateValue.equals("-")
	                            || endDateValue.equalsIgnoreCase("Loading")
	                            || endDateValue.equalsIgnoreCase("Loading...")) {

	                        return null;
	                    }

	                    return endDateValue;
	                });

	        LoggerUtils.info(
	                "Captured interaction ended successfully"
	                        + " | Interaction ID: "
	                        + capturedInteractionId
	                        + " | End Date and Time: "
	                        + endDateTime
	        );

	        return endDateTime != null
	                && !endDateTime.isBlank()
	                && !endDateTime.equals("-");

	    } catch (Exception e) {

	        LoggerUtils.error(
	                "Failed to validate interaction closure: "
	                        + e.getMessage()
	        );

	        return false;
	    }
	}
	
	

}

package pageObjects;

import java.time.Duration;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.DriverFactory;
import core.Action;
import core.LoggerUtils;
import core.Wait;
import io.cucumber.java.an.Y;
import utils.Constants;
import utils.Utils;

public class OMObjects {

	/*
	 * =============================================================================
	 * ====================================== Locators
	 * =============================================================================
	 * ======================================
	 */

	By orderTableData = By.xpath("//table[contains(@class,'preference-table')]//tbody//tr\r\n");
	// Table
	By orderRows = By.xpath("//table[contains(@class,'preference-table')]//tbody//tr[1]");
	By checkboxes = By.xpath("//table[contains(@class,'preference-table')]//tbody//tr//input[@type='checkbox']");

	// Buttons
	By cancelButton = By.xpath("//button[text()='Cancel']");

	// Cancel Modal
//	By cancelModal = By.xpath("//div[contains(@class,'cancel-modal-box')]");
//	By remarkField = By.xpath("//textarea[contains(@class,'form-control')]");
//	By cancelSubmitBtn = By.xpath("//button[contains(@class,'cancel-btn-primary')]");

	By cancelModal = By.xpath("//div[@class='modal-content']//div[text()='Cancel Order']");
	By remarkField = By.xpath("//div[contains(@class,'modal-content')]//textarea");
	By cancelSubmitBtn = By.xpath("//div[contains(@class,'modal-content')]//button[text()='Submit']");

	// Confirm Modal
	By confirmCancelModal = By.xpath("//div[text()='Confirm Cancellation']");
	By yesBtn = By.xpath("//button[text()='Yes']");

	// Result Modal
	By resultMessage = By.xpath("//p[contains(@class,'otherErrorMessage')]");
	By okBtn = By.xpath("//button[contains(@class,'okButton')]");
	By draftOrderCreationStatusBy = By.xpath("//div[contains(@class, 'verSrSuccess')][1]");
	By draftOrderCreatedId = By.xpath("//div[contains(@class, 'verSrSuccess')][2]");

//	------------------------------------------------Add Order ----------------------------------------------------------

	// Inputs
	By orderTypeInput = By.id("srTypeColAB");
	By subTypeInput = By.id("srSubTypeColAB");
	By subSubTypeInput = By.id("dffFieldAB");

	// Dropdown options
	By dropdownOptions = By.xpath("//ul[contains(@class,'wrapUpSearchUl')]//li");

	// Buttons
	By saveBtn = By.id("manualSrCreationButton");
	By submitBtn = By.xpath("//button[text()='Submit']");
	By confirmBtn = By.xpath("//button[text()='Confirm']");

	By addOrderBtnBy = By.xpath("//button[text()='Add Order']");

	By createOrdMsg = By.xpath("//div[contains(@class,'verSrSuccess')][1]");

	By newSimNumber = By.xpath("//label[normalize-space()='New SIM Number']/following::input[1]");
	By charges = By.xpath("//label[normalize-space()='Charges']/following::input[1]");
	By reason = By.xpath("//label[normalize-space()='Reason']/following::select[1]");

	/*
	 * =============================================================================
	 * Actions
	 * =============================================================================
	 */

	public boolean isOrderDisplayed() {
		return Utils.isTableNotEmpty(orderTableData);
	}

	/*
	 * --------------------------- 18. Verify that user able to create the order
	 * from CRM portal(Screen) -------------------
	 */
	public void clickOnAddOrder() {
		Action.click(addOrderBtnBy, "Add Order");
	}

	public void createOrderRequest() {

		LoggerUtils.info("Starting Order Creation Flow");

		String orderType = "Order Line Item";
		String subType = "Order Line Item";
		String subSubType = "Order Line Item";

		// ✅ Step 1: Select Type
		Utils.selectFromReactDropdown(orderTypeInput, orderType);

		// ✅ Step 2: Select SubType (wait for dependency)
		Utils.selectFromReactDropdown(subTypeInput, subType);

		// ✅ Step 3: Select Sub-SubType
		Utils.selectFromReactDropdown(subSubTypeInput, subSubType);
	}

	public void clickSave() {
		Action.click(saveBtn, "save");
	}

	public void clickSubmit() {

		Action.click(submitBtn, "submit");
	}

	public void clickConfirm() {
		Action.click(confirmBtn, "confirm");
	}

	public boolean validateSuccessMessage() {
		return Utils.validateMessage(createOrdMsg, Constants.ORDER_CREATED_MSG);
	}

	/*
	 * ----------------20.
	 * 
	 */

	public void createDuplicateOrderRequest() {

		LoggerUtils.info("Starting Order Creation Flow");

		String orderType = "Services";
		String subType = "SIM";
		String subSubType = "SIMEX";

		// ✅ Step 1: Select Type
		Utils.selectFromReactDropdown(orderTypeInput, orderType);

		// ✅ Step 2: Select SubType (wait for dependency)
		Utils.selectFromReactDropdown(subTypeInput, subType);

		// ✅ Step 3: Select Sub-SubType
		Utils.selectFromReactDropdown(subSubTypeInput, subSubType);

		// ✅ Step 4: Enter New Sim number
		Wait.waitForVisibility(newSimNumber).clear();
		Wait.waitForVisibility(newSimNumber).sendKeys("1234567876543212345");

		// ✅ Step 5: select reason
		Utils.waitAndSelectDropdownByText(reason, "SIM Lost");

		// ✅ Step 6: Enter cost
		Wait.waitForVisibility(newSimNumber).clear();
		Wait.waitForVisibility(charges).sendKeys("123");
	}

	/*
	 * ----------------21. Verify that user able to cancel the
	 * order----------------------------------------
	 */

	public boolean handleResultPopup() {

		LoggerUtils.info("Handling result popup");

		WebElement msgElement = Wait.waitForVisibility(resultMessage);

		String message = msgElement.getText().trim().toLowerCase();

		LoggerUtils.info("Result Message: " + message);

		return message.contains("cancelled successfully");

		// Click OK
//        WaitUtils.waitForClickability(okBtn).click();
	}

	public void confirmCancellation() {

		LoggerUtils.info("Confirming cancellation");

//        WaitUtils.waitForVisibility(confirmCancelModal);

		Wait.waitForClickability(yesBtn).click();
	}

//	public void handleCancelModal(String remark) {
//
//		LoggerUtils.info("Handling Cancel Modal");
//
//		WaitUtils.waitForVisibility(cancelModal);
//
//		WebElement remarkInput = WaitUtils.waitForVisibility(remarkField);
//		remarkInput.click();
//		remarkInput.clear();
//		remarkInput.sendKeys(remark);
//
//		WaitUtils.waitForClickability(cancelSubmitBtn).click();
//	}

	public void handleCancelModal(String remark) {

		LoggerUtils.info("Handling Cancel Modal");

		// ✅ Step 1: Wait for modal
		Wait.waitForVisibility(cancelModal);

		// ✅ Step 2: Enter remark
		WebElement remarkInput = Wait.waitForVisibility(remarkField);

		remarkInput.clear();
		remarkInput.sendKeys(remark);

		LoggerUtils.info("Entered remark: " + remark);

		// ✅ Step 3: WAIT until button becomes ENABLED
//	    wait.until(driver ->
//	            driver.findElement(cancelSubmitBtn).isEnabled()
//	    );

		// ✅ Step 4: Click submit
		Wait.waitForClickability(cancelSubmitBtn).click();

		LoggerUtils.info("Clicked Submit");
	}

	public void clickCancelButton() {

		LoggerUtils.info("Clicking Cancel button");

		Wait.waitForClickability(cancelButton).click();
	}

	public void selectFirstOrder() {

	    LoggerUtils.info("Waiting for order table to load");

	    WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(20));

	    By rows = By.xpath("//table[contains(@class,'preference-table')]//tbody//tr");

	    wait.until(driver -> driver.findElements(rows).size() > 0);

	    List<WebElement> allRows = DriverFactory.getDriver().findElements(rows);

	    WebElement firstCheckbox = allRows.get(0)
	            .findElement(By.xpath(".//input[@type='checkbox']"));

	    // ✅ React-safe click
	    JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getDriver();
	    js.executeScript("arguments[0].click();", firstCheckbox);

	    LoggerUtils.info("Order selected (JS click)");

	    // ✅ Wait for cancel button enabled
	    By cancelBtn = By.xpath("//button[normalize-space()='Cancel']");

	    wait.until(ExpectedConditions.elementToBeClickable(cancelBtn));

	    LoggerUtils.info("Cancel button enabled");
	}
	
//	public void selectFirstOrder() {
//
//		LoggerUtils.info("Waiting for order table to load");
//
//		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(20));
//
//		By rows = By.xpath("//table[contains(@class,'preference-table')]//tbody//tr");
//
//		// ✅ Step 1: Wait until rows are present (NOT visibility)
//		wait.until(driver -> driver.findElements(rows).size() > 0);
//
//		LoggerUtils.info("Order rows loaded");
//
//		// ✅ Step 2: Get rows
//		List<WebElement> allRows = DriverFactory.getDriver().findElements(rows);
//
//		if (allRows.isEmpty()) {
//			throw new RuntimeException("No orders found in table");
//		}
//
//		// ✅ Step 3: Click checkbox of FIRST row
//		WebElement firstCheckbox = allRows.get(0).findElement(By.xpath(".//input[@type='checkbox']"));
//
//		wait.until(ExpectedConditions.elementToBeClickable(firstCheckbox)).click();
//
//		LoggerUtils.info("Order selected");
//
//		// ✅ Step 4: Wait until Cancel button becomes ENABLED
//		By cancelBtn = By.xpath("//button[contains(@class,'cancel-btn')]");
//
//		wait.until(driver -> driver.findElement(cancelBtn).isEnabled());
//
//		LoggerUtils.info("Cancel button is enabled");
//	}

//    ===========================================24. save draft order==================================================
	public boolean isDraftOrderCreated() {

		return Utils.validateMessage(draftOrderCreationStatusBy, Constants.DRAFT_ORD_SUCCESS_MSG);
	}

	public String getDraftOrderId() {
		return Utils.getIdFromMsg(draftOrderCreatedId);
	}

}

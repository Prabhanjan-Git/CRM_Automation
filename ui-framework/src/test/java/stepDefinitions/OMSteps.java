package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AdminObject;
import pageObjects.OMObjects;
import utils.Constants;
import utils.FileUploadUtils;
import utils.Utils;

public class OMSteps {

	AdminObject admin = new AdminObject();
	OMObjects om = new OMObjects();
	
	
	String draftOrdId = "";
	
	
	
	/*
	 * ==================================Actions=====================================================================
	 */

	@And("User navigates to OM module")
	public void user_navigates_to_om_module() {
		admin.clickOMModule();
	}

	@Then("Orders are displayed")
	public void is_order_displayed() {
		Assert.assertTrue(om.isOrderDisplayed());
	}

	/*
	 * ---------------------------------------------Verify that user able to cancel the order------------------------------
	 */

	@When("User selects any order")
	public void user_selects_any_order() {
		om.selectFirstOrder();
	}

	@When("User clicks on cancel button")
	public void user_clicks_on_cancel_button() {
		om.clickCancelButton();
	}

	@When("User enters remark and submits")
	public void user_enters_remark_and_submits() {
		om.handleCancelModal("na");
	}

	@When("User confirms cancellation")
	public void user_confirms_cancellation() {
		om.confirmCancellation();
	}

	@Then("User should see cancellation result")
	public void user_should_see_cancellation_result() {
		Assert.assertTrue(om.handleResultPopup());
	}
	
	
//	------------------------- 18. Verify that user able to create the order from CRM portal(Screen)------------------------------------------------------------
	@Then("User fills order details")
	public void user_fills_order_details_and_submits() {

	    om.createOrderRequest();
	}
	
	
	@And("User clicks on Add Order")
	public void click_on_add_order() {
		om.clickOnAddOrder();
	}
	
	
	@When("User fills duplicate order details")
	public void user_fills_duplicate_order_details() {
		om.createDuplicateOrderRequest();
	}
	
	
	@And("User Submit Order")
	public void user_submit_order() {
		om.clickSubmit();
	}
	
	
	
	@And("User Confirm Order")
	public void user_confirm_order() {
		om.clickConfirm();
	}
	
	@Then("Order is created")
	public void is_order_created() {
		Assert.assertTrue(om.validateSuccessMessage());
	}

	
	
	
//	---------------------- (19) Verify that user able to create the order via bulk upload -------------------------------
	@And("User navigate to Bulk Order Creation")
	public void user_navigate_to_bulk_order_creation() {
//		Utils.selectMenuSubmenu(admin.bulkCategory, admin.bulkOrderCreation);
	}
	
	@When("User Upload BOC file")
	public void user_upload_file() {
		FileUploadUtils.uploadXlsxWithTimestamp(admin.fileUploadInput, Constants.BULK_ORDER_CREATION_FILE);

	}
	
	
	
	// --------------------- (20) Verify that user restrict the duplicate order creation ----------------------------
	@Then("Duplicate Order is created")
	public void is_order_duplicate_created() {
		Utils.checkResult("duplicate");
	}
	
	
//	========================================== 24. save order as draft===================================================
	
	@And("User Save Order")
	public void user_save_order() {
		om.clickSave();
	}
	
	
	@Then("Order is Saved as Draft")
	public void is_draft_order_created() {
		boolean result = om.isDraftOrderCreated();
		Assert.assertTrue(result);
		if(result == true ) {
			draftOrdId = om.getDraftOrderId();
		}
	}

}

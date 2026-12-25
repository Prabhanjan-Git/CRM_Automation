package stepDefinitions;

import java.security.PublicKey;
import java.util.Map;
import java.util.HashMap;
import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.testng.Assert;

import core.Wait;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pageObjects.AdminObject;
import pageObjects.AlertMessagObject;
import pageObjects.agentonboarding.HomePage;
import utils.Constants;
import utils.ExcelUtils;
import utils.FileUploadUtils;
import utils.Utils;

public class ScrollerSteps {

	String fileName;

	AdminObject admin = new AdminObject();
	HomePage homePage = new HomePage();
	AlertMessagObject alert = new AlertMessagObject();

	@And("User navigates to Scroller Message Configuration")
	public void user_navigates_scroller_configuration() throws InterruptedException {
//		admin.clickOnScrollerConfiguration();
		Thread.sleep(2000);
	}

	@Then("User uploads Scroller file")
	public void user_uploads_scroller_file() {
		fileName = FileUploadUtils.uploadXlsxWithTimestamp(admin.fileUploadInput, Constants.SCROLLER_MESSAGE_FILE);

	}

	@And("User go to checker view and checks file")
	public void user_checks_file() throws InterruptedException {
		admin.clickOkButton();
		Thread.sleep(2000);
		admin.clickBackButton();
		admin.clickBackButton();
//		admin.clickOnScrollerMakerView()
	}

	@Then("Check uploaded file")
	public void check_uploaded_file() {

		boolean file = Wait.waitForVisibility(By.xpath("//td[contains(text(),'" + fileName + "')]")).isDisplayed();
		Assert.assertTrue(file);
	}

	@And("User navigates to Checker view")
	public void user_navigates_checker_view() {
		admin.clickBackButton();
		admin.clickBackButton();
		admin.navigateToAlertMessageChecker();
	}
	
	

	@Then("User search for uploaded file")
	public void user_search_uploaded_file() {
		Utils.clickPageSelection("last");
		boolean file = Wait.waitForVisibility(By.xpath("//td[contains(text(),'" + fileName + "')]")).isDisplayed();
		Assert.assertTrue(file);
	}

	@And("User approves uploaded file")
	public void user_approves_uploaded_file() {
		Utils.selectActionForFile(fileName, "Approve");
	}

	@Then("User saves and success pop-up displays")
	public void user_saves_and_success_popup() {
		Utils.clickSaveBtn(fileName);
		alert.isFileUploaded();
//		alert.isModalDisplayed();
		admin.clickOkButton();
	}

	@And("User navigates to Scroller view")
	public void user_navigatesscroller_view() {
		admin.clickBackButton();
		admin.clickBackButton();
//		admin.clickOnScrollerView();

	}

	@Then("User verifies message displayed")
	public void user_verifies_message_displayed() throws InterruptedException {

	    Map<String, String> data =
	        ExcelUtils.getTestData(Constants.SCROLLER_DATA, "Scroller_Sheet", 0, 1);
	    Thread.sleep(2000);
	    for (String value : data.values()) {
	        admin.search(value);
	    }
	}
}

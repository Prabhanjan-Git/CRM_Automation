package pageObjects;

import java.security.PublicKey;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import core.LoggerUtils;
import core.Wait;
import utils.Utils;

public class LeadPage {

	private WebDriver driver;
	private WebDriverWait wait;

//    public LeadPage() {
//        this.driver = DriverFactory.getDriver();
//        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//    }

	/*
	 * ======================= Locators =======================
	 */
	
	
	

	private By circleDropdown = By.name("commonData.circleId");

	private By serviceNameInput = By.name("commonData.serviceName");

	private By segmentDropdown = By.name("segment");

	private By productTypeDropdown = By.name("leads.0.productType");

	private By leadTypeDropdown = By.name("leads.0.leadType");

	private By customerTypeDropdown = By.name("leads.0.customerType");

	private By shortCodeInput = By.name("leads.0.shortCode");
	
	private By personalDetailsDropdown = By.xpath("//span[normalize-space()='Personal Details']");
	
	private final By firstNameInput =
            By.name("leads.0.contact.firstName");
 
    private final By middleNameInput =
            By.name("leads.0.contact.middleName");
 
    private final By lastNameInput =
            By.name("leads.0.contact.lastName");
 
    private final By mobileNumberInput =
            By.name("leads.0.msisdn");
 
    private final By alternateContactInput =
            By.name("leads.0.contact.alternateContactNumber");
 
    private final By emailInput =
            By.name("leads.0.contact.emailId");
    
    private final By addressDetails = By.xpath("//span[normalize-space()='Address Details']");
    
    private final By addressLine1 =   By.name("leads.0.address.addressLine1");
    
    private final By stateSelect =    By.xpath("//select[@name='leads.0.address.state']");
    
    private final By citySelect = By.xpath("//label[contains(.,'City')]/following::select[1]");
    
    private final By pinCode = By.xpath("//input[@name='leads.0.address.pinCode']");
    
    private final By selectCountry = By.xpath("//select[@name='leads.0.address.country']");
    
    private final By otherDetailsDropdown = By.xpath("//span[normalize-space()='Other Details']");
    
    private final By enterDescription = By.name("requestBody.leads.0.description");
    
    private final By customerPrefCallBy = By.cssSelector("select[name='leads.0.preferredTimesToCall']");
 
    /* =========================
       Footer buttons
       ========================= */
    private final By submitButton =
            By.cssSelector("button.submit-lead-btn");
 
    private final By cancelButton =
            By.cssSelector("button.cancel-lead-btn");

	/*
	 * ======================= Actions =======================
	 */

	public void selectCircleByText(String circleName) {
		Utils.waitAndSelectDropdownByText(circleDropdown, circleName);
	}

	public String getServiceName() {
		return Wait.waitForVisibility(serviceNameInput).getAttribute("value");
	}

	public void selectSegment(String segment) {
		Utils.waitAndSelectDropdownByText(segmentDropdown, segment);
	}

	public void selectProductType(String productType) {
		Utils.waitAndSelectDropdownByText(productTypeDropdown, productType);
	}

	public void selectLeadType(String leadType) {
		Utils.waitAndSelectDropdownByText(leadTypeDropdown, leadType);
	}

	public void selectCustomerType(String customerType) {
		Utils.waitAndSelectDropdownByText(customerTypeDropdown, customerType);
	}

	public void enterShortCode(String shortCode) {
		WebElement sc = Wait.waitForVisibility(shortCodeInput);
		sc.clear();
		sc.sendKeys(shortCode);
	}
	
	public void clickOnPersonalDetailsDropDown() {
		Wait.waitForClickability(personalDetailsDropdown).click();;
	}

	public void enterFirstName(String firstname) {
		WebElement sc = Wait.waitForVisibility(firstNameInput);
		sc.clear();
		sc.sendKeys(firstname);	
	}
	
	public void enterMiddleName(String middlename) {
		WebElement sc = Wait.waitForVisibility(middleNameInput);
		sc.clear();
		sc.sendKeys(middlename);	
	}
	
	public void enterLastName(String lastname) {
		WebElement sc = Wait.waitForVisibility(lastNameInput);
		sc.clear();
		sc.sendKeys(lastname);	
	}
	
	public void enterMobileNumber(String mobileNumber) {
		WebElement sc = Wait.waitForVisibility(mobileNumberInput);
		sc.clear();
		sc.sendKeys(mobileNumber);	
	}

	public void enterContactNumber(String contactnumber) {
		WebElement sc = Wait.waitForVisibility(alternateContactInput);
		sc.clear();
		sc.sendKeys(contactnumber);	
	}
	
	public void enterEmail(String email) {
		WebElement sc = Wait.waitForVisibility(emailInput);
		sc.clear();
		sc.sendKeys(email);	
	}
	
	public void clickAddressDetails() {
		Wait.waitForClickability(addressDetails).click();
	}
	
	public void enterAddress(String address) {
		WebElement sc = Wait.waitForVisibility(addressLine1);
		sc.clear();
		sc.sendKeys(address);
	}
	
	public void selectState(String state) {
		Utils.waitAndSelectDropdownByText(stateSelect,state);
	}
	
	public void selectCity(String city) {
		Utils.waitAndSelectDropdownByText(citySelect, city);
	}
	
	public void enterPinCode(String pincode) {
		WebElement sc = Wait.waitForVisibility(pinCode);
		sc.click();
		sc.sendKeys(pincode);
	}
	
	public void selectCountry(String country) {
		Utils.waitAndSelectDropdownByText(selectCountry, country);
	}
	
	public void clickOtherDetailsDropdown() {
		Wait.waitForClickability(otherDetailsDropdown).click();
	}
	
	public void enterDescription(String description) {
		WebElement sc = Wait.waitForVisibility(enterDescription);
		sc.click();
		sc.sendKeys(description);
	}
	
	public void selectCustomerPrefTime(String time) {
		Utils.waitAndSelectDropdownByText(customerPrefCallBy, time);
	}
	
	public void clickSubmit() {
		Wait.waitForClickability(submitButton).click();
	}
	
	
	/*
	 * ======================= High-level action =======================
	 */

	public void fillCreateLeadForm(String circle, String segment, String productType, String leadType,
		String customerType, String shortCode) {
		selectCircleByText(circle);
		selectSegment(segment);
		selectProductType(productType);
		selectLeadType(leadType);
		selectCustomerType(customerType);
		enterShortCode(shortCode);
	}
	
	public void fillPersonalDetailsForm(String firstname,String middlename,String lastname,String mobileNumber,String contactnumber,String email) {
		clickOnPersonalDetailsDropDown();
		enterFirstName(firstname);
		enterMiddleName(middlename);
		enterLastName(lastname);
		enterMobileNumber(mobileNumber);
		enterContactNumber(contactnumber);
		enterEmail(email);
	}
	
	public void fillAddressDetails(String address,String state,String city,String pincode,String country) {
		clickAddressDetails();
		enterAddress(address);
		selectState(state);
		selectCity(city);
		enterPinCode(pincode);
		selectCountry(country);
		
	}
	
	public void fillOtherDetails(String time) {
		clickOtherDetailsDropdown();
		//enterDescription(description);
		selectCustomerPrefTime(time);
	}
	
	
//-----------------------------------POPUP----------------------------------------------------
	public Boolean verifyLeadCreationSuccess() {
		 
	    By successPopup = By.cssSelector("div.errorResp");
	    By successMessage = By.cssSelector("div.errorResp div div");
	    By okButton = By.cssSelector("button.customAlertOkBtn");
	 
	    try {
	        LoggerUtils.info("Waiting for Lead Creation success popup");
	 
	        // ✅ Wait for popup visibility (React-safe)
	        WebElement popup = Wait.waitForVisibility(successPopup);
	 
	        // ✅ Read success text
	        String message = Wait
	                .waitForVisibility(successMessage)
	                .getText()
	                .trim();
	 
	        LoggerUtils.info("Success message displayed: " + message);
	 
	        // ✅ Validate success condition (partial text check)
	        if (!message.contains("Lead Created Successfully.")) {
	            LoggerUtils.error("Unexpected success message: " + message);
	            throw new RuntimeException("Lead creation success message not displayed");
	        }
	 
	        // ✅ Extract Lead ID if needed
	        String leadId = "";
	        if (message.contains("Lead ID:")) {
	            leadId = message.split("Lead ID:")[1].trim();
	            LoggerUtils.info("Lead created with ID: " + leadId);
	        }
	 
	        // ✅ Click OK button
	        LoggerUtils.info("Clicking OK button on success popup");
	        Wait.waitForClickability(okButton).click();
	 
	        return !leadId.isEmpty();
	 
	    } catch (Exception e) {
	        LoggerUtils.error("Failed to verify Lead creation success popup");
	        throw new RuntimeException("Lead creation verification failed", e);
	    }

	}
}

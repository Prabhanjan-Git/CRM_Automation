package pageObjects;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import base.CustomerMoodContext;
import base.DriverFactory;
import base.InteractionSessionContext;
import core.LoggerUtils;
import core.Wait;
import db.NotificationVerifier;
import model.SmsNotificationAudit;
import utils.ConfigReader;
import utils.FileUploadUtils;
import utils.Utils;

public class SRObject extends BasePage{

	// ----------------------------------------SR Locators---------------------------------

	private By quickLinksDropdown = By.id("quickLinksSelect");

	//Obsolete Xpath//private By addSRButton = By.xpath("(//button[@id='addSrId'])[2]");
	private By addSRButton = By.xpath("//button[normalize-space()='Add SR']");

	private By srType = By.id("srTypeColAB");

	private By srSubType = By.id("srSubTypeColAB");

	private By srSubSubType = By.id("dffFieldAB");

	//private By srPayment = By.id("field2");

	private By dropdownOptions = By.xpath("//ul[contains(@class,'wrapUpSearchUl')]//li");

	private By submitBtn = By.id("manualSrCreationButton");

	private By srSuccessModal = By.id("SrSuccessModal");

	private By srSuccessMessages = By.xpath(
	        "//div[@id='SrSuccessModal']//div[contains(@class,'verSrSuccess')]"
	);

	private By srNumberMessage = By.xpath(
	        "//div[@id='SrSuccessModal']//div[contains(@class,'verSrSuccess') and contains(normalize-space(),'SR #')]"
	);

	private By okButton = By.xpath(
	        "//div[@id='SrSuccessModal']//button[contains(@class,'okButton') and normalize-space()='Ok']"
	);

	private By srHistoryCard = By.xpath(
	        "//div[contains(@id,'SR_HISTORY')]"
	);

	private By srHistorySearchBox = By.xpath(
	        "//div[contains(@id,'SR_HISTORY')]//input[@placeholder='Search...']"
	);

	private By srViewModal = By.id("srViewModal");

	private By srViewSrNumber = By.xpath(
	        "//div[@id='srViewModal']//span[contains(@class,'srv5-main-srno')]"
	);

	private By srCreateActivityRow = By.xpath(
	        "//div[@id='srHistFromSrView']//tbody/tr[td[2][normalize-space()='SR CREATE']]"
	);

	private By srCreateEvent = By.xpath(
	        "//div[@id='srHistFromSrView']//tbody/tr[td[2][normalize-space()='SR CREATE']]/td[2]"
	);

	private By srCreateEventDetails = By.xpath(
	        "//div[@id='srHistFromSrView']//tbody/tr[td[2][normalize-space()='SR CREATE']]/td[3]"
	);

	private By srCreateActionedBy = By.xpath(
	        "//div[@id='srHistFromSrView']//tbody/tr[td[2][normalize-space()='SR CREATE']]/td[4]"
	);

	private By srCreateActionedOn = By.xpath(
	        "//div[@id='srHistFromSrView']//tbody/tr[td[2][normalize-space()='SR CREATE']]/td[5]"
	);

	private By srActivityLogSection = By.id("srHistFromSrView");

    // Added to store created SR number for future validation/use
    private String createdSrNumber;
    private SmsNotificationAudit latestSmsNotificationAudit;
    private LocalDate oldVisaExpiryDate;
    private LocalDate newVisaExpiryDate;

    private String selectedExpatDocumentType;
    private String selectedNewVisaType;

    private final By srDetailsInteractionId = By.xpath(
            "//div[@id='srViewModal']" +
            "//div[contains(@class,'srv5-field')]" +
            "[.//div[contains(@class,'srv5-field-label')" +
            " and translate(normalize-space(.)," +
            "'abcdefghijklmnopqrstuvwxyz'," +
            "'ABCDEFGHIJKLMNOPQRSTUVWXYZ')='INTERACTION ID']]" +
            "//div[contains(@class,'srv5-field-value')][1]" +
            " | " +
            "//div[@id='srViewModal']" +
            "//div[contains(@class,'interactionId')]" +
            "[.//div[translate(normalize-space(.)," +
            "'abcdefghijklmnopqrstuvwxyz'," +
            "'ABCDEFGHIJKLMNOPQRSTUVWXYZ')='INTERACTION ID']]" +
            "//div[contains(@class,'srDrillDownValue')][1]"
    );


    private final By interactionSubmitButton = By.xpath(
            "//button[contains(@class,'nextCallButton') and normalize-space()='Submit']"
    );

    private final By endInteractionConfirmationModal = By.xpath(
            "//div[contains(@class,'modal-content')" +
            " and .//*[contains(normalize-space(),'Are you sure you want to end this interaction')]]"
    );

    private final By endInteractionYesButton = By.xpath(
            "//div[contains(@class,'modal-content')" +
            " and .//*[contains(normalize-space(),'Are you sure you want to end this interaction')]]" +
            "//button[@id='yesBtnId' and normalize-space()='Yes']"
    );

    private final By mandatoryTaggingErrorMessage = By.xpath(
            "//*[contains(normalize-space(.)," +
            "'Please Tag atleast one Enquiry / Request / Complaint to End Conversation')]"
    );

    private final By mandatoryTaggingErrorModal = By.xpath(
            "//div[contains(@class,'modal-content')" +
            " and .//*[contains(normalize-space(.)," +
            "'Please Tag atleast one Enquiry / Request / Complaint to End Conversation')]]"
    );

    private final By mandatoryTaggingErrorOkButton = By.xpath(
            "//div[contains(@class,'modal-content')" +
            " and .//*[contains(normalize-space(.)," +
            "'Please Tag atleast one Enquiry / Request / Complaint to End Conversation')]]" +
            "//button[normalize-space()='OK' or normalize-space()='Ok']"
    );

    private final By srDetailsBackButton = By.xpath(
            "//div[@id='srViewModal']//button[.//span[normalize-space()='Back']]"
    );

    private final By happyMood = By.xpath(
            "//*[@id='L_04' and contains(@class,'customer_mood')" +
            " and @data-bs-content='Happy']"
    );

    private final By delightedMood = By.xpath(
            "//*[@id='G_05' and contains(@class,'customer_mood')" +
            " and @data-bs-content='Delighted']"
    );

    private final By selectedMoodElement = By.xpath(
            "//*[contains(@class,'customer_mood')" +
            " and (contains(@class,'selected')" +
            " or @aria-selected='true'" +
            " or @data-selected='true')]"
    );

    private final By srDetailsCustomerMood = By.xpath(
            "//div[@id='srViewModal']" +
            "//div[contains(@class,'srDrillDownLabel')" +
            " and normalize-space()='Mood of Customer']" +
            "/following-sibling::div[contains(@class,'srDrillDownValue')][1]"
    );

    private final By srTypeInput =
            By.id("srTypeColAB");

    private final By srSubTypeInput =
            By.id("srSubTypeColAB");

    private final By srSubSubTypeInput =
            By.id("dffFieldAB");

    private final By typeOfEnquiryDropdown =
            By.id("field2");

    private final By callingContactNumberInput =
            By.id("field3");

    private final By addSrModalBody = By.xpath(
            "//div[contains(@class,'service_req')" +
            " and contains(@class,'modal-body')]"
    );

    private final By serviceRequestTab = By.xpath(
            "//div[@title='Service Request'" +
            " and @aria-controls='panel-serviceReqeust']"
    );

    private final By activeServiceRequestTab = By.xpath(
            "//div[@title='Service Request'" +
            " and @aria-controls='panel-serviceReqeust'" +
            " and @aria-selected='true']"
    );

    private final By serviceRequestPanel = By.id(
            "panel-serviceReqeust"
    );

    private final By serviceRequestSearchBox = By.xpath(
            "//div[@id='panel-serviceReqeust']" +
            "//input[@placeholder='Search...']"
    );

    private final By srPaymentInput = By.xpath(
            "//input[@id='field2'" +
            " and @placeholder='Payment'" +
            " and @type='text']"
    );

    private final By customerSearchInput = By.xpath(
            "//div[contains(@class,'topbar-search')]" +
            "//input[@id='searchNumber']"
    );

    private final By visaExtensionSearchSuggestion = By.xpath(
            "//div[contains(@class,'crm-search-suggestions')]" +
            "//button[@type='button'" +
            " and contains(@class,'crm-search-suggestion-item')" +
            " and normalize-space()='VISA Extension']"
    );

    private final By guidedQueryPopover = By.xpath(
            "//div[contains(@class,'guided-popover')]" +
            "[.//div[contains(@class,'guided-popover-header')" +
            " and normalize-space()='What is your Query?']]"
    );

    private final By visaExtensionJourneyCard = By.xpath(
            "//div[contains(@class,'guided-popover')]" +
            "[.//div[contains(@class,'guided-popover-header')" +
            " and normalize-space()='What is your Query?']]" +
            "//button[@type='button'" +
            " and contains(@class,'guided-journey-card')]" +
            "[.//div[contains(@class,'journey-title')" +
            " and normalize-space()='VISA Extension']]" +
            "[.//div[contains(@class,'journey-desc')" +
            " and normalize-space()='Extend visa expiry date']]"
    );

    //-------------------------------------------Authentication Model-------------
    private final By visaAuthenticationModal = By.xpath(
            "//div[contains(@class,'modal-content')]" +
            "[.//div[contains(@class,'modal-title')" +
            " and normalize-space()='Verify Customer For Visa Extension']]"
    );

    private final By visaAuthenticationQuestionRows = By.xpath(
            "//div[contains(@class,'modal-content')]" +
            "[.//div[normalize-space()='Verify Customer For Visa Extension']]" +
            "//div[contains(@class,'simex-question-row')]"
    );

    private final By visaUnansweredYesOptions = By.xpath(
            "//div[contains(@class,'modal-content')]" +
            "[.//div[normalize-space()='Verify Customer For Visa Extension']]" +
            "//div[contains(@class,'simex-question-row')]" +
            "[not(.//div[contains(@class,'simex-question-number')" +
            " and contains(@class,'completed')])]" +
            "//label[.//input[@type='radio']" +
            " and .//span[normalize-space()='Yes']]"
    );
    //-------------------------------------------Visa Form-----------------------------------
    private final By visaExtensionForm = By.xpath(
            "//*[contains(@class,'form-field')]" +
            "[.//label[contains(normalize-space(.),'Expat Doc Type')]]" +
            "/ancestor::*[contains(@class,'modal-body')" +
            " or contains(@class,'form-grid')][1]"
    );
    private final By expatDocumentTypeDropdown = By.xpath(
            "//div[contains(@class,'form-field')]" +
            "[.//label[contains(normalize-space(.),'Expat Doc Type')]]" +
            "//select[not(@disabled)]"
    );

    private final By newVisaTypeDropdown = By.xpath(
            "//div[contains(@class,'form-field')]" +
            "[.//label[contains(normalize-space(.),'New VISA Type')]]" +
            "//select[not(@disabled)]"
    );

    private final By oldVisaExpiryDateText = By.xpath(
            "//div[contains(@class,'form-field')]" +
            "[.//label[normalize-space()='Old VISA Expiry Date']]" +
            "//div[contains(@class,'custom-date-input-display')]" +
            "//span"
    );

    private final By newVisaExpiryDateInput = By.xpath(
            "//div[contains(@class,'form-field')]" +
            "[.//label[contains(normalize-space(.),'New VISA Expiry Date')]]" +
            "//input[@type='date' and not(@disabled)]"
    );

    private final By newVisaExpiryDateText = By.xpath(
            "//div[contains(@class,'form-field')]" +
            "[.//label[contains(normalize-space(.),'New VISA Expiry Date')]]" +
            "//div[contains(@class,'custom-date-input-display')]" +
            "//span"
    );

    private final By newVisaNumberInput = By.xpath(
            "//div[contains(@class,'form-field')]" +
            "[.//label[contains(normalize-space(.),'New VISA Number')]]" +
            "//input[@type='number' and not(@disabled)]"
    );
    //---------------------passport input----------------
    private final By passportUploadInput =
            By.id("passportUpload");
    //------------------------------VISA File HTML---------------

    //-------------------------------Form Buttons-----------------------
    private final By visaContinueButton = By.xpath(
            "//button[contains(@class,'gj-submit-btn')" +
            " and normalize-space()='Continue']"
    );

    private final By visaSubmitButton = By.xpath(
            "//div[contains(@class,'sr-confirmation-form-grid')]" +
            "/following::div[contains(@class,'form-footer')][1]" +
            "//button[contains(@class,'gj-submit-btn')" +
            " and normalize-space()='Submit']"
    );
    //------------------------------------------Confirmation form---------------
    private final By visaConfirmationGrid = By.xpath(
            "//div[contains(@class,'sr-confirmation-form-grid')]"
    );
    //-------------------------------------Success popup-------------------------
    private final By visaSuccessMessage = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "//p[contains(@class,'bodyMsgText')" +
            " and normalize-space()='SR Submitted Successfully']"
    );

    private final By visaSuccessSrNumber = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[normalize-space()='SR Submitted Successfully']]" +
            "//*[contains(@class,'infoLine')" +
            " and contains(normalize-space(.),'SR #')]"
    );

    private final By visaSuccessOkButton = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[normalize-space()='SR Submitted Successfully']]" +
            "//button[@type='button'" +
            " and normalize-space()='OK']"
    );
    //---------------------------------------Service Request & Orders tab-------------------------
    private final By serviceRequestAndOrdersTab = By.xpath(
            "//div[@title='Service Request & Orders'" +
            " and @aria-controls='panel-srAndOrders']"
    );

    private final By activeServiceRequestAndOrdersTab = By.xpath(
            "//div[@title='Service Request & Orders'" +
            " and @aria-controls='panel-srAndOrders'" +
            " and @aria-selected='true']"
    );

    private final By serviceRequestAndOrdersPanel =
            By.id("panel-srAndOrders");
    //----------------------------------SR Details---------------------
    private final By visaSrTypeDetails =
            visaSrDetailValue("Type");

    private final By visaSrSubTypeDetails =
            visaSrDetailValue("Sub-Type");

    private final By visaSrSubSubTypeDetails =
            visaSrDetailValue("Sub-SubType");

    private final By visaSrExpatDocTypeDetails =
            visaSrDetailValue("Expat Doc Type");

    private final By visaSrOldExpiryDetails =
            visaSrDetailValue("Old VISA Expiry Date");

    private final By visaSrNewExpiryDetails =
            visaSrDetailValue("New VISA Expiry Date");

    private final By visaSrNewVisaTypeDetails =
            visaSrDetailValue("New VISA Type");

    private By visaSrDetailValue(String label) {

        return By.xpath(
                "//div[@id='srViewModal']" +
                "//div[contains(@class,'srv5-attr-item')]" +
                "[.//div[contains(@class,'srDrillDownLabel')" +
                " and normalize-space()='" + label + "']]" +
                "//div[contains(@class,'srDrillDownValue')][1]"
        );
    }
    //--------------------------------File upload locators of VISA----------------
    private final By visaDocumentUploadInput =
            By.id("visaUpload");

    private final By passportDocumentUploadInput =
            By.id("passportUpload");

    //-------------------------------------
    private final By customerSearchInputs = By.xpath(
            "//input[@id='searchNumber'" +
            " and contains(@class,'crm-search-input')" +
            " and not(@disabled)]"
    );
    private final By customerSearchClearButton = By.xpath(
            "//div[contains(@class,'crm-search-control')]" +
            "//span[@role='button'" +
            " and @aria-label='Clear search'" +
            " and contains(@class,'crm-search-clear-icon')]"
    );
    //-----------------------------
    private final By confirmationExpatDocType = By.xpath(
            "//div[contains(@class,'sr-confirmation-form-grid')]" +
            "//div[contains(@class,'form-field')]" +
            "[.//label[contains(normalize-space(.),'Expat Doc Type')]]" +
            "//select"
    );

    private final By confirmationOldVisaExpiryDate = By.xpath(
            "//div[contains(@class,'sr-confirmation-form-grid')]" +
            "//div[contains(@class,'form-field')]" +
            "[.//label[normalize-space()='Old VISA Expiry Date']]" +
            "//div[contains(@class,'custom-date-input-display')]" +
            "/span[normalize-space() and not(contains(@class,'text-danger'))]"
    );

    private final By confirmationNewVisaExpiryDate = By.xpath(
            "//div[contains(@class,'sr-confirmation-form-grid')]" +
            "//div[contains(@class,'form-field')]" +
            "[.//label[contains(normalize-space(.),'New VISA Expiry Date')]]" +
            "//div[contains(@class,'custom-date-input-display')]" +
            "/span[normalize-space() and not(contains(@class,'text-danger'))]"
    );

    private final By confirmationNewVisaType = By.xpath(
            "//div[contains(@class,'sr-confirmation-form-grid')]" +
            "//div[contains(@class,'form-field')]" +
            "[.//label[contains(normalize-space(.),'New VISA Type')]]" +
            "//select"
    );
    //----------------------------------Some More SR Locators---------------------------
    private final By addSrModal = By.xpath(
            "//div[contains(@class,'service_req')" +
            " and contains(@class,'modal-body')]"
    );

    private final By srSubSubTypeMandatoryError = By.xpath(
            "//input[@id='dffFieldAB']" +
            "/following-sibling::span" +
            "[contains(@class,'errorMsg')" +
            " and normalize-space()]"
    );

    private final By visibleSrMandatoryErrors = By.xpath(
            "//div[contains(@class,'service_req')]" +
            "//span[contains(@class,'errorMsg')" +
            " and normalize-space()]"
    );
    private final By addSrSubmitButton = By.xpath(
            "//div[contains(@class,'service_req')]" +
            "/following::button[normalize-space()='Submit'" +
            " and (contains(@class,'selfHelpDone')" +
            " or @id='manualSrCreationButton')][1]"
    );

    private boolean srSubmissionBlockedByDisabledButton;

    //--------------------------------------SR verification locators----------------------------------------------
    private final By srDetailsStatus = By.xpath(
            "//div[@id='srViewModal']" +
            "//div[contains(@class,'sr-status-src')]" +
            "//div[.//div[contains(@class,'srDrillDownLabel')" +
            " and normalize-space()='Status']]" +
            "//div[contains(@class,'srDrillDownValue')][1]"
    );

    private final By srDetailsSource = By.xpath(
            "//div[@id='srViewModal']" +
            "//div[contains(@class,'sr-status-src')]" +
            "//div[.//div[contains(@class,'srDrillDownLabel')" +
            " and normalize-space()='Source']]" +
            "//div[contains(@class,'srDrillDownValue')][1]"
    );

    private final By srDetailsType = getSrDetailValueLocator(
            "Type"
    );

    private final By srDetailsSubType = getSrDetailValueLocator(
            "Sub-Type"
    );

    private final By srDetailsSubSubType = getSrDetailValueLocator(
            "Sub-SubType"
    );

    private final By srDetailsIsManual = getSrDetailValueLocator(
            "Is Manual"
    );

    private By getSrDetailValueLocator(
            String label) {

        return By.xpath(
                "//div[@id='srViewModal']" +
                "//div[contains(@class,'srv5-attr-item')]" +
                "[.//div[contains(@class,'srDrillDownLabel')" +
                " and normalize-space()='" + label + "']]" +
                "//div[contains(@class,'srDrillDownValue')][1]"
        );
    }

    private By createdSrRow() {

        if (createdSrNumber == null
                || createdSrNumber.isBlank()) {

            throw new IllegalStateException(
                    "Created SR number is not available"
            );
        }

        return By.xpath(
                "//div[contains(@id,'SR_HISTORY')]" +
                "//tr[.//td[contains(@class,'clickable-cell')" +
                " and (@title='" + createdSrNumber + "'" +
                " or normalize-space()='" + createdSrNumber + "')]]"
        );
    }
    private By createdSrClosureTypeCell(
            String expectedClosureType) {

        return By.xpath(
                "//div[contains(@id,'SR_HISTORY')]" +
                "//tr[.//td[contains(@class,'clickable-cell')" +
                " and (@title='" + createdSrNumber + "'" +
                " or normalize-space()='" + createdSrNumber + "')]]" +
                "//td[@title='" + expectedClosureType + "'" +
                " or normalize-space()='" + expectedClosureType + "']"
        );
    }


    private final By visaSuccessPopup = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[contains(@class,'bodyMsgText')" +
            " and normalize-space()='SR Submitted Successfully']]"
    );

    //-----------------------------------Auto SR Locators---------------------------------------------------------------------------
    private final By createPinPukEnquirySrButton = By.xpath(
            "//div[contains(@class,'sim-details-action-row')]" +
            "//button[@type='button'" +
            " and contains(@class,'create-enquiry-sr-button')" +
            " and normalize-space()='Create Enquiry SR']"
    );
    //----------------Enquiry modal-----------------
    private final By pinPukEnquiryModal = By.xpath(
            "//div[contains(@class,'guided-network-modal')]" +
            "[.//span[contains(@class,'page-title')" +
            " and contains(normalize-space(.),'ENQUIRY')]]" +
            "[.//div[contains(@class,'enquiry-modal')]]"
    );
    //----------------------Generic classification-value locator------------------------
    private By pinPukEnquiryClassificationValue(
            String label) {

        return By.xpath(
                "//div[contains(@class,'guided-network-modal')]" +
                "//div[contains(@class,'info-grid')]" +
                "/div[.//div[contains(@class,'label')" +
                " and normalize-space()='" + label + "']]" +
                "//div[contains(@class,'value')][1]"
        );
    }
    //-----------------------------Type of Enquiry dropdown-------------------------
    private final By pinPukEnquiryTypeDropdown = By.xpath(
            "//div[contains(@class,'guided-network-modal')]" +
            "//div[contains(@class,'form-field')]" +
            "[.//label[contains(normalize-space(.),'Type of Enquiry')]]" +
            "//select"
    );
    //-----------------------------Calling contact number--------------------------
    private final By pinPukCallingContactNumber = By.xpath(
            "//div[contains(@class,'guided-network-modal')]" +
            "//div[contains(@class,'form-field')]" +
            "[.//label[contains(normalize-space(.),'Calling_Contact Number')]]" +
            "//input[@type='number']"
    );
    //---------------------------------Submit button-------------------------------
    private final By pinPukEnquirySubmitButton = By.xpath(
            "//div[contains(@class,'guided-network-modal')]" +
            "//div[contains(@class,'form-footer')]" +
            "//button[contains(@class,'gj-submit-btn')" +
            " and normalize-space()='Submit']"
    );
    //----------------------------------Success popup---------------------------------
    private final By pinPukEnquirySuccessPopup = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[contains(@class,'bodyMsgText')" +
            " and normalize-space()='Enquiry Submitted Successfully']]"
    );
    //-----------------------------------SR number in success popup----------------------------
    private final By pinPukEnquirySrNumber = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[normalize-space()='Enquiry Submitted Successfully']]" +
            "//*[contains(@class,'infoLine')" +
            " and contains(normalize-space(.),'SR #')]"
    );
    //------------------------------Success popup OK button-----------------
    private final By pinPukEnquirySuccessOkButton = By.xpath(
            "//div[contains(@class,'confirmationModalBody')]" +
            "[.//p[normalize-space()='Enquiry Submitted Successfully']]" +
            "//button[@type='button' and normalize-space()='OK']"
    );


    //------------------------------------------------------------------------------------------------------------
    /*
     * ==========================================Actions===========================================================
     */


    public void openCallWrapUpFromQuickLinks() {
        LoggerUtils.info("Selecting Call Wrap up from Quick Links dropdown");

        WebElement dropdown = Wait.waitForVisibility(quickLinksDropdown);

        Select select = new Select(dropdown);

        select.selectByVisibleText("Call Wrap up");

        LoggerUtils.info("Call Wrap up selected successfully");

        Wait.waitForVisibility(addSRButton);
    }


    public void clickAddSRButton() {
        click(addSRButton, "SR");
    }

    /*
     * Previous default method:
     *
     * public void userEntersSRDetails() {
     *
     *     LoggerUtils.info("Starting SR creation");
     *
     *     setValueIfRequired(srType, "Channel Assistance");
     *
     *     setValueIfRequired(srSubType, "Digital");
     *
     *     setValueIfRequired(srSubSubType, "Mobile Vi App");
     *
     * }
     */

    public void userEntersSRDetails() {

        LoggerUtils.info("Starting SR creation with Enterprise Request");

        userEntersSRDetails(
                "Enterprise",
                "Request",
                "En Sb"
        );
    }

    /*
     * =====================================================================================================================================================
     *
     * =====================================================================================================================================================
     */

    public void userEntersSRDetails(
            String type,
            String subType,
            String subSubType) {

        LoggerUtils.info(
                "Setting SR Type: " + type
        );

        setValueIfRequired(
                srType,
                type
        );

        LoggerUtils.info(
                "Setting SR Sub Type: " + subType
        );

        setValueIfRequired(
                srSubType,
                subType
        );

        if (subSubType == null
                || subSubType.trim().isEmpty()) {

            LoggerUtils.info(
                    "SR Sub-Sub-Type was not provided. "
                            + "Skipping dynamic fields."
            );

            return;
        }

        LoggerUtils.info(
                "Setting SR Sub Sub Type: "
                        + subSubType
        );

        setValueIfRequired(
                srSubSubType,
                subSubType
        );

        /*
         * Payment is a dynamic field. It is entered only
         * when an editable input with placeholder Payment
         * appears for the selected SR classification.
         */
        enterPaymentIfApplicable(
                type,
                subType,
                subSubType
        );
    }
	private WebElement waitForPaymentFieldIfApplicable() {

	    LoggerUtils.info(
	            "Checking whether Payment field is applicable"
	    );

	    try {
	        WebDriverWait shortWait = new WebDriverWait(
	                DriverFactory.getDriver(),
	                Duration.ofSeconds(5)
	        );

	        return shortWait
	                .ignoring(StaleElementReferenceException.class)
	                .until(driver -> {

	                    List<WebElement> paymentFields =
	                            driver.findElements(
	                                    srPaymentInput
	                            );

	                    for (WebElement paymentField
	                            : paymentFields) {

	                        try {
	                            if (paymentField.isDisplayed()
	                                    && paymentField.isEnabled()) {

	                                LoggerUtils.info(
	                                        "Editable Payment field displayed"
	                                );

	                                return paymentField;
	                            }

	                        } catch (
	                                StaleElementReferenceException e) {

	                            return null;
	                        }
	                    }

	                    return null;
	                });

	    } catch (Exception e) {

	        LoggerUtils.info(
	                "Payment field is not applicable "
	                        + "for the selected SR classification"
	        );

	        return null;
	    }
	}

	public boolean isElementPresent(By locator) {

	    try {

	        WebElement element = Wait.waitForVisibility(locator, 3);

	        return element != null && element.isDisplayed();

	    } catch (Exception e) {

	        LoggerUtils.info(
	                "Optional element is not present: " + locator
	        );

	        return false;
	    }
	}

    public void userSubmitDetails() {

        // Previous code:
        // Utils.confirmOrCancel("submit");

        LoggerUtils.info("Submitting SR details");
        Utils.confirmOrCancel("submit");
    }

//    public void userConfirmSR() {
//
//        // Previous code:
//        // Utils.confirmOrCancel("ok");
//
//        LoggerUtils.info("Confirming SR creation");
//        Utils.confirmOrCancel("ok");
//    }

    public void userConfirmSR() {

        LoggerUtils.info("Waiting for SR success modal");

        Wait.waitForVisibility(srSuccessModal);

        LoggerUtils.info("Capturing SR number from success modal");

        String srText = Wait.waitForVisibility(srNumberMessage)
                .getText()
                .trim();

        LoggerUtils.info("SR success text: " + srText);

        createdSrNumber = extractSrNumber(srText);

        LoggerUtils.info("Captured SR Number: " + createdSrNumber);

        LoggerUtils.info("Clicking Ok on SR success modal");

        Wait.waitForClickability(okButton).click();
    }

    public void setValueIfRequired(By locator, String value) {

        WebElement field = Wait.waitForVisibility(locator);

        String currentValue = field.getAttribute("value");

        // If already correct, skip
        if (currentValue != null && currentValue.equalsIgnoreCase(value)) {
            LoggerUtils.info(value + " already selected. Skipping.");
            return;
        }

        LoggerUtils.info("Setting value: " + value);

        field.click();
        field.clear();
        field.sendKeys(value);

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        // Check if dropdown appears, React behavior
        try {

            wait.until(driver ->
                    driver.findElements(dropdownOptions).size() > 0
                            && driver.findElements(dropdownOptions)
                            .stream()
                            .anyMatch(e -> !e.getText().trim().isEmpty())
            );

            // Select from dropdown
            for (WebElement option : DriverFactory.getDriver().findElements(dropdownOptions)) {

                if (option.getText().trim().equalsIgnoreCase(value)) {

                    wait.until(ExpectedConditions.elementToBeClickable(option)).click();

                    LoggerUtils.info("Selected from dropdown: " + value);

                    return;
                }
            }

            // Added to log if expected dropdown option is not found
            throw new RuntimeException("Dropdown option not found: " + value);

        } catch (Exception e) {

            // Previous code:
            // LoggerUtils.info("No dropdown available, assuming direct input works");

            LoggerUtils.info("No dropdown option selected. Assuming direct input works for: " + value);
        }
    }

//    public boolean isSRCreated() {
//
//        // Previous code:
//        // return Utils.checkResult("sr").getStatus();
//
//        Result result = Utils.checkResult("sr");
//
//        createdSrNumber = result.getValue();
//
//        LoggerUtils.info("SR Creation Status: " + result.getStatus());
//        LoggerUtils.info("Created SR Number: " + createdSrNumber);
//
//        return result.getStatus();
//    }

    public boolean isSRCreated() {

        LoggerUtils.info("Validating captured SR number");

        if (createdSrNumber != null && !createdSrNumber.trim().isEmpty()) {
            LoggerUtils.info("SR created successfully. SR Number: " + createdSrNumber);
            return true;
        }

        LoggerUtils.error("SR number was not captured from success modal");
        return false;
    }


    public String getCreatedSrNumber() {
        return createdSrNumber;
    }


    private String extractSrNumber(String text) {

        if (text == null || text.isBlank()) {

            LoggerUtils.error(
                    "Cannot extract SR number because source text is blank"
            );

            return null;
        }

        /*
         * Supports both formats:
         *
         * GUJ-S00000051923
         * GUJS00000051923
         */
        Pattern srPattern = Pattern.compile(
                "\\b[A-Z]{3}-?S\\d+\\b",
                Pattern.CASE_INSENSITIVE
        );

        Matcher matcher =
                srPattern.matcher(text);

        if (matcher.find()) {

            String srNumber =
                    matcher.group()
                            .trim()
                            .toUpperCase();

            LoggerUtils.info(
                    "SR number extracted successfully"
                            + " | SR number available: true"
            );

            return srNumber;
        }

        LoggerUtils.error(
                "SR number could not be extracted "
                        + "from the success popup"
        );

        return null;
    }

    private By createdSrNumberCell() {

        if (createdSrNumber == null || createdSrNumber.trim().isEmpty()) {
            throw new RuntimeException("Created SR number is not available");
        }

        return By.xpath(
                "//div[contains(@id,'SR_HISTORY')]//td[contains(@class,'clickable-cell') " +
                "and (@title='" + createdSrNumber + "' or normalize-space()='" + createdSrNumber + "')]"
        );
    }

    public void openSrHistoryFromQuickLinks() {

        LoggerUtils.info("Opening SR History from Quick Links");

        WebElement dropdown = Wait.waitForVisibility(quickLinksDropdown);

        Select select = new Select(dropdown);

        select.selectByVisibleText("SR History");

        LoggerUtils.info("SR History selected successfully");

        Wait.waitForVisibility(srHistoryCard);
    }

    public boolean isCreatedSrDisplayedInHistory() {

        try {
            LoggerUtils.info("Validating created SR in SR History: " + createdSrNumber);

            Wait.waitForVisibility(srHistoryCard);

            try {
                return Wait.waitForVisibility(createdSrNumberCell()).isDisplayed();
            } catch (Exception e) {
                LoggerUtils.info("Created SR not directly visible. Searching SR number in history table.");

                WebElement searchBox = Wait.waitForVisibility(srHistorySearchBox);

                searchBox.click();
                searchBox.clear();
                searchBox.sendKeys(createdSrNumber);

                return Wait.waitForVisibility(createdSrNumberCell()).isDisplayed();
            }

        } catch (Exception e) {
            LoggerUtils.error("Created SR not found in SR History: " + e.getMessage());
            return false;
        }
    }

//    public void openCreatedSrDetails() {
//
//        LoggerUtils.info("Opening created SR details: " + createdSrNumber);
//
//        Wait.waitForClickability(createdSrNumberCell()).click();
//
//        Wait.waitForVisibility(srViewModal);
//
//        String openedSrNumber = Wait.waitForVisibility(srViewSrNumber)
//                .getText()
//                .trim();
//
//        LoggerUtils.info("Opened SR details for: " + openedSrNumber);
//    }

    public void openCreatedSrDetails() {

        LoggerUtils.info("Opening created SR details: " + createdSrNumber);

        WebElement srCell = Wait.waitForVisibility(createdSrNumberCell());

        ((JavascriptExecutor) DriverFactory.getDriver())
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", srCell);

        ((JavascriptExecutor) DriverFactory.getDriver())
                .executeScript("arguments[0].click();", srCell);

        Wait.waitForVisibility(srViewModal);

        String openedSrNumber = Wait.waitForVisibility(srViewSrNumber)
                .getText()
                .trim();

        LoggerUtils.info("Opened SR details for: " + openedSrNumber);
    }

    public boolean isSrCreateActivityLogDisplayed() {

        try {
            LoggerUtils.info("Validating SR CREATE activity log");

            Wait.waitForVisibility(srViewModal);

            scrollToSrActivityLogSection();

            Wait.waitForVisibility(srCreateActivityRow);

            String event = Wait.waitForVisibility(srCreateEvent)
                    .getText()
                    .trim();

            String eventDetails = Wait.waitForVisibility(srCreateEventDetails)
                    .getText()
                    .trim();

            String actionedBy = Wait.waitForVisibility(srCreateActionedBy)
                    .getText()
                    .trim();

            String actionedOn = Wait.waitForVisibility(srCreateActionedOn)
                    .getText()
                    .trim();

            LoggerUtils.info("SR Activity Event: " + event);
            LoggerUtils.info("SR Activity Event Details: " + eventDetails);
            LoggerUtils.info("SR Activity Actioned By: " + actionedBy);
            LoggerUtils.info("SR Activity Actioned On: " + actionedOn);

            return !event.isBlank()
                    && !eventDetails.isBlank()
                    && !actionedBy.isBlank()
                    && !actionedOn.isBlank();

        } catch (Exception e) {
            LoggerUtils.error("SR CREATE activity log validation failed: " + e.getMessage());
            return false;
        }
    }


    private void scrollToSrActivityLogSection() {

        LoggerUtils.info("Scrolling to SR Activity Log section");

        WebElement activityLogSection = Wait.waitForVisibility(srActivityLogSection);

        ((JavascriptExecutor) DriverFactory.getDriver())
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", activityLogSection);

        LoggerUtils.info("Scrolled to SR Activity Log section");
    }

    public boolean validateSrInteractionIdWithCapturedInteractionId() {

        try {
            LoggerUtils.info(
                    "Validating SR Interaction ID against captured Interaction ID"
            );

            String expectedInteractionId =
                    InteractionSessionContext.getInteractionId();

            if (expectedInteractionId == null
                    || expectedInteractionId.isBlank()) {

                LoggerUtils.error(
                        "Expected Interaction ID is not available in context"
                );

                return false;
            }

            expectedInteractionId =
                    expectedInteractionId
                            .trim()
                            .replaceAll("\\s+", "");

            Wait.waitForVisibility(srViewModal);

            WebElement interactionIdElement =
                    Wait.waitForVisibility(
                            srDetailsInteractionId
                    );

            String actualInteractionId =
                    interactionIdElement
                            .getText()
                            .trim()
                            .replaceAll("\\s+", "");

            LoggerUtils.info(
                    "Interaction ID comparison"
                            + " | Expected: "
                            + expectedInteractionId
                            + " | Actual: "
                            + actualInteractionId
            );

            if (actualInteractionId.isBlank()) {

                LoggerUtils.error(
                        "SR details Interaction ID is blank"
                );

                return false;
            }

            if (!actualInteractionId.matches("\\d+")) {

                LoggerUtils.error(
                        "SR details Interaction ID is not numeric: "
                                + actualInteractionId
                );

                return false;
            }

            boolean matches =
                    expectedInteractionId.equals(
                            actualInteractionId
                    );

            LoggerUtils.info(
                    "Interaction ID match result: "
                            + matches
            );

            if (!matches) {

                LoggerUtils.error(
                        "SR Interaction ID mismatch"
                                + " | Expected: "
                                + expectedInteractionId
                                + " | Actual: "
                                + actualInteractionId
                );
            }

            return matches;

        } catch (Exception e) {

            LoggerUtils.error(
                    "SR Interaction ID validation failed"
                            + " | Exception: "
                            + e.getClass().getSimpleName()
                            + " | Reason: "
                            + e.getMessage()
            );

            return false;
        }
    }

    public void attemptInteractionSubmissionWithoutMandatoryTagging() {

        LoggerUtils.info(
                "Attempting to submit interaction without mandatory tagging"
        );

        WebElement submitButton =
                Wait.waitForClickability(interactionSubmitButton);

        scrollElementIntoView(submitButton);

        submitButton.click();

        Wait.waitForVisibility(endInteractionConfirmationModal);

        LoggerUtils.info(
                "End Interaction confirmation popup is displayed"
        );
    }

    public void confirmEndingInteraction() {

        LoggerUtils.info(
                "Confirming interaction submission by clicking Yes"
        );

        Wait.waitForVisibility(endInteractionConfirmationModal);

        WebElement yesButton =
                Wait.waitForClickability(endInteractionYesButton);

        yesButton.click();

        LoggerUtils.info(
                "Clicked Yes on End Interaction confirmation popup"
        );
    }
    public boolean validateMandatoryTaggingErrorAndClosePopup() {

        try {
            LoggerUtils.info(
                    "Validating mandatory tagging error message"
            );

            WebElement errorModal =
                    Wait.waitForVisibility(mandatoryTaggingErrorModal);

            WebElement errorMessage =
                    Wait.waitForVisibility(mandatoryTaggingErrorMessage);

            String actualMessage = errorMessage.getText()
                    .trim()
                    .replaceAll("\\s+", " ");

            LoggerUtils.info(
                    "Mandatory tagging validation message: "
                            + actualMessage
            );

            boolean validMessage =
                    actualMessage.toLowerCase()
                            .contains("please tag atleast one")
                    && actualMessage.toLowerCase()
                            .contains("enquiry")
                    && actualMessage.toLowerCase()
                            .contains("request")
                    && actualMessage.toLowerCase()
                            .contains("complaint")
                    && actualMessage.toLowerCase()
                            .contains("end conversation");

            if (!validMessage) {
                LoggerUtils.error(
                        "Unexpected mandatory tagging error message: "
                                + actualMessage
                );
                return false;
            }

            LoggerUtils.info(
                    "Interaction submission was correctly blocked"
            );

            WebElement okButton =
                    errorModal.findElement(
                            By.xpath(
                                    ".//button[normalize-space()='OK'" +
                                    " or normalize-space()='Ok']"
                            )
                    );

            new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(15)
            ).until(ExpectedConditions.elementToBeClickable(okButton));

            okButton.click();

            LoggerUtils.info(
                    "Clicked OK on mandatory tagging error popup"
            );

            new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(15)
            ).until(
                    ExpectedConditions.invisibilityOfElementLocated(
                            mandatoryTaggingErrorModal
                    )
            );

            LoggerUtils.info(
                    "Mandatory tagging error popup closed successfully"
            );

            return true;

        } catch (Exception e) {
            LoggerUtils.error(
                    "Mandatory tagging validation failed: "
                            + e.getMessage()
            );
            return false;
        }
    }
    private void scrollElementIntoView(WebElement element) {

        ((JavascriptExecutor) DriverFactory.getDriver())
                .executeScript(
                        "arguments[0].scrollIntoView(" +
                        "{block:'center', inline:'nearest'});",
                        element
                );
    }

    public void closeCreatedSrDetails() {

        LoggerUtils.info("Closing created SR details");

        WebElement backButton =
                Wait.waitForClickability(srDetailsBackButton);

        ((JavascriptExecutor) DriverFactory.getDriver())
                .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        backButton
                );

        backButton.click();

        new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        ).until(
                ExpectedConditions.invisibilityOfElementLocated(srViewModal)
        );

        LoggerUtils.info("Created SR details closed successfully");
    }
    public void submitTaggedInteraction() {

        LoggerUtils.info("Submitting interaction after mandatory tagging");

        WebElement submitButton =
                Wait.waitForClickability(interactionSubmitButton);

        ((JavascriptExecutor) DriverFactory.getDriver())
                .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        submitButton
                );

        submitButton.click();

        Wait.waitForVisibility(endInteractionConfirmationModal);

        LoggerUtils.info(
                "End Interaction confirmation popup displayed for tagged interaction"
        );
    }


    private By customerMoodByName(String mood) {

        return By.xpath(
                "//*[contains(@class,'customer_mood')" +
                " and translate(@data-bs-content," +
                "'ABCDEFGHIJKLMNOPQRSTUVWXYZ'," +
                "'abcdefghijklmnopqrstuvwxyz')='" +
                mood.trim().toLowerCase() +
                "']"
        );
    }
    public void selectCustomerMood(String mood) {

        LoggerUtils.info("Selecting customer mood: " + mood);

        By moodLocator = customerMoodByName(mood);

        WebElement moodElement =
                Wait.waitForClickability(moodLocator);

        ((JavascriptExecutor) DriverFactory.getDriver())
                .executeScript(
                        "arguments[0].scrollIntoView(" +
                        "{block:'center', inline:'center'});",
                        moodElement
                );

        try {
            moodElement.click();
        } catch (Exception e) {

            LoggerUtils.info(
                    "Normal mood click failed. Using JavaScript click."
            );

            ((JavascriptExecutor) DriverFactory.getDriver())
                    .executeScript("arguments[0].click();", moodElement);
        }

        CustomerMoodContext.setSelectedMood(mood.trim());

        LoggerUtils.info(
                "Customer mood clicked and stored: " + mood
        );
    }
    public boolean isCustomerMoodSelected(String expectedMood) {

        try {
            String storedMood =
                    CustomerMoodContext.getSelectedMood();

            WebElement moodElement = Wait.waitForVisibility(
                    customerMoodByName(expectedMood)
            );

            LoggerUtils.info(
                    "Validating selected customer mood"
                            + " | Expected: " + expectedMood
                            + " | Stored: " + storedMood
                            + " | UI Mood Attribute: "
                            + moodElement.getAttribute("data-bs-content")
            );

            return storedMood != null
                    && storedMood.equalsIgnoreCase(expectedMood)
                    && expectedMood.equalsIgnoreCase(
                            moodElement.getAttribute("data-bs-content")
                    );

        } catch (Exception e) {
            LoggerUtils.error(
                    "Customer mood selection validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    public boolean validateSrCustomerMoodWithSelectedMood() {

        try {
            LoggerUtils.info(
                    "Validating SR Customer Mood against selected mood"
            );

            String expectedMood =
                    CustomerMoodContext.getSelectedMood();

            if (expectedMood == null || expectedMood.isBlank()) {

                LoggerUtils.error(
                        "Expected customer mood is not available in context"
                );

                return false;
            }

            Wait.waitForVisibility(srViewModal);

            WebElement moodValueElement =
                    Wait.waitForVisibility(srDetailsCustomerMood);

            String actualMood = moodValueElement
                    .getText()
                    .trim();

            LoggerUtils.info(
                    "Customer mood comparison"
                            + " | Expected: " + expectedMood
                            + " | Actual: " + actualMood
            );

            if (actualMood.isBlank()
                    || actualMood.equalsIgnoreCase("Not Selected")
                    || actualMood.equalsIgnoreCase("NA")
                    || actualMood.equals("-")) {

                LoggerUtils.error(
                        "SR Customer Mood was not saved correctly: "
                                + actualMood
                );

                return false;
            }

            boolean matches =
                    normalizeMood(expectedMood)
                            .equals(normalizeMood(actualMood));

            LoggerUtils.info(
                    "Customer mood match result: " + matches
            );

            return matches;

        } catch (Exception e) {
            LoggerUtils.error(
                    "SR Customer Mood validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    private String normalizeMood(String mood) {

        return mood == null
                ? ""
                : mood.trim()
                      .replaceAll("\\s+", " ")
                      .toLowerCase();
    }
    public boolean checkSrCustomerMoodConditionally() {

        LoggerUtils.info(
                "Performing optional SR Customer Mood validation"
        );

        try {
            String expectedMood =
                    CustomerMoodContext.getSelectedMood();

            if (expectedMood == null || expectedMood.isBlank()) {

                LoggerUtils.info(
                        "Optional mood check skipped because selected "
                                + "Customer Mood is unavailable in context"
                );

                return false;
            }

            Wait.waitForVisibility(srViewModal);

            List<WebElement> moodElements =
                    DriverFactory.getDriver()
                            .findElements(srDetailsCustomerMood);

            if (moodElements.isEmpty()) {

                LoggerUtils.info(
                        "Optional mood check skipped because Mood of "
                                + "Customer is not available in SR details"
                );

                return false;
            }

            WebElement moodValueElement =
                    moodElements.stream()
                            .filter(element -> {
                                try {
                                    return element.isDisplayed();
                                } catch (Exception e) {
                                    return false;
                                }
                            })
                            .findFirst()
                            .orElse(null);

            if (moodValueElement == null) {

                LoggerUtils.info(
                        "Optional mood check skipped because the SR "
                                + "Customer Mood value is not visible"
                );

                return false;
            }

            String actualMood =
                    moodValueElement.getText().trim();

            LoggerUtils.info(
                    "Optional Customer Mood comparison"
                            + " | Expected: " + expectedMood
                            + " | Actual: " + actualMood
            );

            if (actualMood.isBlank()
                    || actualMood.equalsIgnoreCase("Not Selected")
                    || actualMood.equalsIgnoreCase("NA")
                    || actualMood.equalsIgnoreCase("N/A")
                    || actualMood.equals("-")) {

                LoggerUtils.info(
                        "SR Customer Mood is not populated. "
                                + "This is currently treated as non-mandatory."
                );

                return false;
            }

            boolean matches =
                    normalizeMood(expectedMood)
                            .equals(normalizeMood(actualMood));

            LoggerUtils.info(
                    "Optional Customer Mood match result: "
                            + matches
            );

            return matches;

        } catch (Exception e) {

            LoggerUtils.info(
                    "Optional SR Customer Mood validation could not be "
                            + "completed. Scenario will continue. Reason: "
                            + e.getMessage()
            );

            return false;
        }
    }
    public void enterPinPukSrDetails(
            String enquiryType,
            String callingContactNumber) {

        LoggerUtils.info(
                "Entering PIN/PUK SR details"
                        + " | Enquiry Type: "
                        + enquiryType
        );

        validatePinPukSrInput(
                enquiryType,
                callingContactNumber
        );

        /*
         * Select SR classification:
         * Services > SIM > Pin and Puk
         */
        userEntersSRDetails(
                "Services",
                "SIM",
                "Pin and Puk"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        /*
         * field2 is an autocomplete text input,
         * not an HTML select element.
         */
        WebElement enquiryTypeInput = wait.until(
                ExpectedConditions.elementToBeClickable(
                        typeOfEnquiryDropdown
                )
        );

        scrollToElement(enquiryTypeInput);

        String enquiryControlTag =
                enquiryTypeInput.getTagName();

        LoggerUtils.info(
                "Type of Enquiry control located"
                        + " | Element tag: "
                        + enquiryControlTag
        );

        if (!"input".equalsIgnoreCase(
                enquiryControlTag)) {

            throw new IllegalStateException(
                    "Type of Enquiry locator returned "
                            + enquiryControlTag
                            + " instead of input"
            );
        }

        setAutocompleteInputValue(
                typeOfEnquiryDropdown,
                enquiryType,
                "Type of Enquiry"
        );

        /*
         * Enter Calling Contact Number.
         */
        WebElement contactNumberInput = wait.until(
                ExpectedConditions.elementToBeClickable(
                        callingContactNumberInput
                )
        );

        scrollToElement(contactNumberInput);

        contactNumberInput.click();

        contactNumberInput.sendKeys(
                Keys.chord(
                        Keys.CONTROL,
                        "a"
                )
        );

        contactNumberInput.sendKeys(
                Keys.BACK_SPACE
        );

        contactNumberInput.sendKeys(
                callingContactNumber
        );

        contactNumberInput.sendKeys(
                Keys.TAB
        );

        wait.until(driver -> {

            String actualContactNumber =
                    driver.findElement(
                            callingContactNumberInput
                    )
                    .getAttribute("value");

            return callingContactNumber.equals(
                    actualContactNumber
            )
                    ? true
                    : null;
        });

        LoggerUtils.info(
                "PIN/PUK SR details entered successfully"
                        + " | Type of Enquiry: "
                        + enquiryType
                        + " | Calling Contact Number populated: true"
        );
    }
    private void setAutocompleteInputValue(
            By inputLocator,
            String expectedValue,
            String fieldName) {

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        LoggerUtils.info(
                "Setting autocomplete value"
                        + " | Field: "
                        + fieldName
                        + " | Value: "
                        + expectedValue
        );

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(
                        inputLocator
                )
        );

        input.click();

        input.sendKeys(
                Keys.chord(
                        Keys.CONTROL,
                        "a"
                )
        );

        input.sendKeys(
                Keys.BACK_SPACE
        );

        input.sendKeys(
                expectedValue
        );

        /*
         * The application should display a suggestion
         * after entering the value.
         */
        By visibleSuggestion = By.xpath(
                "//*[self::div or self::li]" +
                "[not(contains(@style,'display: none'))]" +
                "[normalize-space()='" + expectedValue + "']"
        );

        List<WebElement> suggestions = wait.until(driver -> {

            List<WebElement> matchingSuggestions =
                    driver.findElements(
                            visibleSuggestion
                    );

            List<WebElement> visibleSuggestions =
                    matchingSuggestions.stream()
                            .filter(element -> {
                                try {
                                    return element.isDisplayed()
                                            && element.isEnabled();

                                } catch (Exception e) {
                                    return false;
                                }
                            })
                            .toList();

            return visibleSuggestions.isEmpty()
                    ? null
                    : visibleSuggestions;
        });

        WebElement suggestion =
                suggestions.get(
                        suggestions.size() - 1
                );

        scrollToElement(suggestion);
        safeClick(suggestion);

        wait.until(driver -> {

            String actualValue =
                    driver.findElement(
                            inputLocator
                    )
                    .getAttribute("value");

            return actualValue != null
                    && actualValue.trim()
                            .equalsIgnoreCase(
                                    expectedValue
                            )
                    ? true
                    : null;
        });

        LoggerUtils.info(
                "Autocomplete value selected successfully"
                        + " | Field: "
                        + fieldName
                        + " | Value: "
                        + expectedValue
        );
    }

    private void validatePinPukSrInput(
            String enquiryType,
            String callingContactNumber) {

        if (enquiryType == null
                || enquiryType.isBlank()) {

            throw new IllegalArgumentException(
                    "Type of Enquiry cannot be blank"
            );
        }

        boolean supportedEnquiry =
                enquiryType.equalsIgnoreCase(
                        "Info related to PIN"
                )
                || enquiryType.equalsIgnoreCase(
                        "Info related to PUK"
                );

        if (!supportedEnquiry) {

            throw new IllegalArgumentException(
                    "Unsupported PIN/PUK enquiry type: "
                            + enquiryType
            );
        }

        if (callingContactNumber == null
                || !callingContactNumber.matches("\\d{10}")) {

            throw new IllegalArgumentException(
                    "Calling Contact Number must contain exactly 10 digits"
            );
        }
    }
    private void scrollToElement(WebElement element) {

        ((JavascriptExecutor) DriverFactory.getDriver())
                .executeScript(
                        "arguments[0].scrollIntoView(" +
                        "{block:'center', inline:'nearest'});",
                        element
                );
    }
    private void safeClick(WebElement element) {

        try {
            element.click();

        } catch (Exception normalClickError) {

            LoggerUtils.info(
                    "Normal click failed. Trying JavaScript click."
            );

            ((JavascriptExecutor) DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            element
                    );
        }
    }
    private By createdSrCellInServiceRequestTab() {

        if (createdSrNumber == null
                || createdSrNumber.isBlank()) {

            throw new RuntimeException(
                    "Created SR number is not available"
            );
        }

        return By.xpath(
                "//div[@id='panel-serviceReqeust']" +
                "//*[self::td or self::a or self::span]" +
                "[" +
                "@title='" + createdSrNumber + "'" +
                " or normalize-space()='" + createdSrNumber + "'" +
                "]"
        );
    }
    public void openServiceRequestTab() {

        LoggerUtils.info(
                "Opening Service Request tab"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        boolean alreadyActive =
                DriverFactory.getDriver()
                        .findElements(activeServiceRequestTab)
                        .stream()
                        .anyMatch(element -> {
                            try {
                                return element.isDisplayed();
                            } catch (Exception e) {
                                return false;
                            }
                        });

        if (!alreadyActive) {

            WebElement tab = wait.until(
                    ExpectedConditions.refreshed(
                            ExpectedConditions.elementToBeClickable(
                                    serviceRequestTab
                            )
                    )
            );

            scrollToElement(tab);

            try {
                tab.click();

            } catch (Exception normalClickError) {

                LoggerUtils.info(
                        "Normal Service Request tab click failed. "
                                + "Trying JavaScript click."
                );

                ((JavascriptExecutor)
                        DriverFactory.getDriver())
                        .executeScript(
                                "arguments[0].click();",
                                tab
                        );
            }
        }

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        activeServiceRequestTab
                )
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        serviceRequestPanel
                )
        );

        LoggerUtils.info(
                "Service Request tab opened successfully"
        );
    }
    public boolean isCreatedSrDisplayedInServiceRequestTab() {

        try {
            LoggerUtils.info(
                    "Validating created SR in Service Request tab: "
                            + createdSrNumber
            );

            if (createdSrNumber == null
                    || createdSrNumber.isBlank()) {

                LoggerUtils.error(
                        "Created SR number is unavailable"
                );

                return false;
            }

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(20)
            );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            serviceRequestPanel
                    )
            );

            List<WebElement> createdSrElements =
                    DriverFactory.getDriver()
                            .findElements(
                                    createdSrCellInServiceRequestTab()
                            );

            boolean directlyVisible =
                    createdSrElements.stream()
                            .anyMatch(element -> {
                                try {
                                    return element.isDisplayed();
                                } catch (Exception e) {
                                    return false;
                                }
                            });

            if (directlyVisible) {

                LoggerUtils.info(
                        "Created SR is directly visible in "
                                + "Service Request tab"
                );

                return true;
            }

            /*
             * Search only if a search box is available
             * in the Service Request tab.
             */
            List<WebElement> searchBoxes =
                    DriverFactory.getDriver()
                            .findElements(
                                    serviceRequestSearchBox
                            );

            WebElement searchBox = searchBoxes.stream()
                    .filter(element -> {
                        try {
                            return element.isDisplayed()
                                    && element.isEnabled();
                        } catch (Exception e) {
                            return false;
                        }
                    })
                    .findFirst()
                    .orElse(null);

            if (searchBox != null) {

                LoggerUtils.info(
                        "Created SR is not directly visible. "
                                + "Searching in Service Request tab."
                );

                searchBox.click();
                searchBox.sendKeys(
                        Keys.chord(Keys.CONTROL, "a")
                );
                searchBox.sendKeys(Keys.BACK_SPACE);
                searchBox.sendKeys(createdSrNumber);
            }

            WebElement createdSrElement = wait.until(
                    ExpectedConditions.refreshed(
                            ExpectedConditions.visibilityOfElementLocated(
                                    createdSrCellInServiceRequestTab()
                            )
                    )
            );

            boolean displayed =
                    createdSrElement.isDisplayed();

            LoggerUtils.info(
                    "Created SR display status in Service Request tab: "
                            + displayed
            );

            return displayed;

        } catch (Exception e) {

            LoggerUtils.error(
                    "Created SR was not found in Service Request tab: "
                            + e.getMessage()
            );

            return false;
        }
    }
    public void openCreatedSrDetailsFromServiceRequestTab() {

        LoggerUtils.info(
                "Opening created SR details from Service Request tab: "
                        + createdSrNumber
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement srCell = wait.until(
                ExpectedConditions.refreshed(
                        ExpectedConditions.elementToBeClickable(
                                createdSrCellInServiceRequestTab()
                        )
                )
        );

        scrollToElement(srCell);

        try {
            srCell.click();

        } catch (Exception normalClickError) {

            LoggerUtils.info(
                    "Normal SR click failed. "
                            + "Trying JavaScript click."
            );

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            srCell
                    );
        }

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        srViewModal
                )
        );

        String openedSrNumber = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        srViewSrNumber
                )
        ).getText().trim();

        LoggerUtils.info(
                "Opened SR details from Service Request tab"
                        + " | Captured SR: "
                        + createdSrNumber
                        + " | Opened SR: "
                        + openedSrNumber
        );

        if (openedSrNumber == null
                || !openedSrNumber.contains(createdSrNumber)) {

            throw new IllegalStateException(
                    "Incorrect SR details were opened"
                            + " | Expected: "
                            + createdSrNumber
                            + " | Actual: "
                            + openedSrNumber
            );
        }
    }
    private void enterPaymentIfApplicable(
            String type,
            String subType,
            String subSubType) {

        WebElement paymentField =
                waitForPaymentFieldIfApplicable();

        if (paymentField == null) {

            LoggerUtils.info(
                    "Payment field is not applicable for flow: "
                            + type
                            + " > "
                            + subType
                            + " > "
                            + subSubType
                            + ". Skipping Payment."
            );

            return;
        }

        LoggerUtils.info(
                "Payment field is mandatory for this flow. "
                        + "Entering Payment details."
        );

        scrollToElement(paymentField);

        paymentField.click();

        paymentField.sendKeys(
                Keys.chord(Keys.CONTROL, "a")
        );

        paymentField.sendKeys(Keys.BACK_SPACE);
        paymentField.sendKeys("4321");
        paymentField.sendKeys(Keys.TAB);

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(10)
        );

        wait.ignoring(
                StaleElementReferenceException.class
        ).until(driver -> {

            List<WebElement> currentPaymentFields =
                    driver.findElements(srPaymentInput);

            for (WebElement currentPaymentField
                    : currentPaymentFields) {

                try {
                    if (!currentPaymentField.isDisplayed()) {
                        continue;
                    }

                    String currentValue =
                            currentPaymentField
                                    .getDomProperty("value");

                    if (currentValue == null) {
                        currentValue =
                                currentPaymentField
                                        .getAttribute("value");
                    }

                    return "4321".equals(currentValue)
                            ? true
                            : null;

                } catch (
                        StaleElementReferenceException e) {

                    return null;
                }
            }

            return null;
        });

        LoggerUtils.info(
                "Payment details entered and verified successfully"
        );
    }
    //---------------------------------Search and open the Visa Extension journey--------------------------
    public void searchForGuidedJourney(
            String journeyName) {

        LoggerUtils.info(
                "Searching for guided journey: "
                        + journeyName
        );

        if (journeyName == null
                || journeyName.isBlank()) {

            throw new IllegalArgumentException(
                    "Guided journey name cannot be blank"
            );
        }

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        LoggerUtils.info(
                "Locating visible CRM search input"
        );

        WebElement searchInput =
                wait.until(driver ->
                        findVisibleEnabledElement(
                                customerSearchInputs
                        )
                );

        LoggerUtils.info(
                "CRM search input located"
                        + " | Tag: "
                        + searchInput.getTagName()
                        + " | Current value available: "
                        + hasText(
                                searchInput.getAttribute("value")
                        )
        );

        scrollToElement(searchInput);

        /*
         * The field currently contains the searched
         * customer MSISDN. Use the UI Clear button first.
         */
        List<WebElement> clearButtons =
                DriverFactory.getDriver()
                        .findElements(
                                customerSearchClearButton
                        );

        WebElement visibleClearButton =
                clearButtons.stream()
                        .filter(element -> {
                            try {
                                return element.isDisplayed()
                                        && element.isEnabled();

                            } catch (Exception exception) {
                                return false;
                            }
                        })
                        .findFirst()
                        .orElse(null);

        if (visibleClearButton != null) {

            LoggerUtils.info(
                    "Clearing CRM search through Clear button"
            );

            safeClick(visibleClearButton);

        } else {

            LoggerUtils.info(
                    "CRM Clear button was not available. "
                            + "Using keyboard clear."
            );

            searchInput.click();

            searchInput.sendKeys(
                    Keys.chord(
                            Keys.CONTROL,
                            "a"
                    )
            );

            searchInput.sendKeys(
                    Keys.BACK_SPACE
            );
        }

        /*
         * Wait until React updates the input value.
         */
        wait.until(driver -> {

            WebElement currentInput =
                    findVisibleEnabledElement(
                            customerSearchInputs
                    );

            if (currentInput == null) {
                return null;
            }

            String currentValue =
                    currentInput.getAttribute("value");

            return currentValue == null
                    || currentValue.isBlank()
                    ? true
                    : null;
        });

        LoggerUtils.info(
                "CRM search input cleared successfully"
        );

        /*
         * React may re-render the search input after clear.
         * Re-locate it before entering the journey name.
         */
        searchInput =
                wait.until(driver ->
                        findVisibleEnabledElement(
                                customerSearchInputs
                        )
                );

        searchInput.click();
        searchInput.sendKeys(
                journeyName
        );

        /*
         * Confirm that the application accepted the text.
         */
        wait.until(driver -> {

            WebElement currentInput =
                    findVisibleEnabledElement(
                            customerSearchInputs
                    );

            if (currentInput == null) {
                return null;
            }

            String currentValue =
                    currentInput.getAttribute("value");

            return currentValue != null
                    && currentValue.trim()
                            .equalsIgnoreCase(
                                    journeyName
                            )
                    ? true
                    : null;
        });

        LoggerUtils.info(
                "Guided journey name entered successfully: "
                        + journeyName
        );

        /*
         * Wait for the VISA Extension suggestion.
         */
        try {
            wait.until(driver -> {

                List<WebElement> matchingSuggestions =
                        driver.findElements(
                                visaExtensionSearchSuggestion
                        );

                long visibleCount =
                        matchingSuggestions.stream()
                                .filter(element -> {
                                    try {
                                        return element.isDisplayed()
                                                && element.isEnabled();

                                    } catch (Exception exception) {
                                        return false;
                                    }
                                })
                                .count();

                LoggerUtils.info(
                        "VISA Extension suggestion state"
                                + " | Total matches: "
                                + matchingSuggestions.size()
                                + " | Visible matches: "
                                + visibleCount
                );

                return visibleCount > 0
                        ? true
                        : null;
            });

        } catch (TimeoutException exception) {

            WebElement currentInput =
                    findVisibleEnabledElement(
                            customerSearchInputs
                    );

            String currentValue =
                    currentInput == null
                            ? ""
                            : currentInput.getAttribute(
                                    "value"
                            );

            throw new TimeoutException(
                    "VISA Extension suggestion was not displayed"
                            + " | Search text entered correctly: "
                            + journeyName.equalsIgnoreCase(
                                    currentValue == null
                                            ? ""
                                            : currentValue.trim()
                            ),
                    exception
            );
        }

        LoggerUtils.info(
                "Visible guided journey search result displayed"
        );
    }
    private WebElement findVisibleEnabledElement(
            By locator) {

        return DriverFactory.getDriver()
                .findElements(locator)
                .stream()
                .filter(element -> {
                    try {
                        return element.isDisplayed()
                                && element.isEnabled();

                    } catch (
                        StaleElementReferenceException exception) {

                        return false;

                    } catch (Exception exception) {

                        return false;
                    }
                })
                .findFirst()
                .orElse(null);
    }
    private boolean hasText(
            String value) {

        return value != null
                && !value.isBlank();
    }

    public void selectVisaExtensionSearchSuggestion() {

        LoggerUtils.info(
                "Selecting visible VISA Extension search suggestion"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement visibleSuggestion = wait
                .ignoring(
                        StaleElementReferenceException.class
                )
                .until(driver -> {

                    List<WebElement> suggestions =
                            driver.findElements(
                                    visaExtensionSearchSuggestion
                            );

                    LoggerUtils.info(
                            "Matching VISA Extension suggestions found: "
                                    + suggestions.size()
                    );

                    return suggestions.stream()
                            .filter(element -> {
                                try {
                                    return element.isDisplayed()
                                            && element.isEnabled();
                                } catch (Exception e) {
                                    return false;
                                }
                            })
                            .findFirst()
                            .orElse(null);
                });

        scrollToElement(visibleSuggestion);

        try {
            visibleSuggestion.click();

            LoggerUtils.info(
                    "Visible VISA Extension suggestion clicked "
                            + "using Selenium"
            );

        } catch (StaleElementReferenceException e) {

            LoggerUtils.info(
                    "Suggestion was refreshed before click. "
                            + "Re-locating and retrying."
            );

            visibleSuggestion = wait.until(driver ->
                    driver.findElements(
                            visaExtensionSearchSuggestion
                    )
                    .stream()
                    .filter(element -> {
                        try {
                            return element.isDisplayed()
                                    && element.isEnabled();
                        } catch (Exception ignored) {
                            return false;
                        }
                    })
                    .findFirst()
                    .orElse(null)
            );

            visibleSuggestion.click();

        } catch (Exception clickError) {

            LoggerUtils.info(
                    "Normal suggestion click failed. "
                            + "Re-locating visible suggestion "
                            + "and trying JavaScript click."
            );

            visibleSuggestion = DriverFactory.getDriver()
                    .findElements(
                            visaExtensionSearchSuggestion
                    )
                    .stream()
                    .filter(element -> {
                        try {
                            return element.isDisplayed()
                                    && element.isEnabled();
                        } catch (Exception ignored) {
                            return false;
                        }
                    })
                    .findFirst()
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Visible VISA Extension "
                                            + "suggestion disappeared"
                            )
                    );

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            visibleSuggestion
                    );
        }

        WebElement guidedPopup = wait
                .ignoring(
                        StaleElementReferenceException.class
                )
                .until(driver -> {

                    List<WebElement> popovers =
                            driver.findElements(
                                    guidedQueryPopover
                            );

                    return popovers.stream()
                            .filter(element -> {
                                try {
                                    return element.isDisplayed();
                                } catch (Exception e) {
                                    return false;
                                }
                            })
                            .findFirst()
                            .orElse(null);
                });

        LoggerUtils.info(
                "VISA Extension query popup displayed: "
                        + guidedPopup.isDisplayed()
        );
    }
    public void openVisaExtensionGuidedJourney() {

        LoggerUtils.info(
                "Opening VISA Extension guided journey"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement journeyCard = wait
                .ignoring(
                        StaleElementReferenceException.class
                )
                .until(driver -> {

                    List<WebElement> cards =
                            driver.findElements(
                                    visaExtensionJourneyCard
                            );

                    return cards.stream()
                            .filter(element -> {
                                try {
                                    return element.isDisplayed()
                                            && element.isEnabled();
                                } catch (Exception e) {
                                    return false;
                                }
                            })
                            .findFirst()
                            .orElse(null);
                });

        scrollToElement(journeyCard);
        safeClick(journeyCard);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        visaAuthenticationModal
                )
        );

        LoggerUtils.info(
                "VISA Extension authentication popup displayed"
        );
    }
    //------------------------------------Validate Visa authentication popup-------------------------
    public boolean isVisaAuthenticationPopupDisplayed() {

        try {
            return Wait.waitForVisibility(
                    visaAuthenticationModal
            ).isDisplayed();

        } catch (Exception e) {

            LoggerUtils.error(
                    "VISA Extension authentication popup "
                            + "was not displayed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    //-------------------------------------------Dynamically answer up to five questions-------------------------
    public void answerVisaAuthenticationQuestions() {

        LoggerUtils.info(
                "Answering available VISA Extension "
                        + "authentication questions"
        );

        int answeredCount = 0;
        int maximumQuestions = 5;

        while (isVisaAuthenticationModalVisible()
                && answeredCount < maximumQuestions) {

            List<WebElement> yesOptions =
                    DriverFactory.getDriver()
                            .findElements(
                                    visaUnansweredYesOptions
                            );

            WebElement nextYesOption =
                    yesOptions.stream()
                            .filter(element -> {
                                try {
                                    return element.isDisplayed()
                                            && element.isEnabled();
                                } catch (Exception e) {
                                    return false;
                                }
                            })
                            .findFirst()
                            .orElse(null);

            if (nextYesOption == null) {

                throw new RuntimeException(
                        "VISA authentication popup is open, "
                                + "but no unanswered Yes option is available"
                );
            }

            scrollToElement(nextYesOption);
            safeClick(nextYesOption);

            answeredCount++;

            waitForVisaAuthenticationProgress(
                    answeredCount
            );
        }

        if (isVisaAuthenticationModalVisible()) {

            throw new RuntimeException(
                    "VISA authentication popup remained open "
                            + "after answering "
                            + answeredCount
                            + " questions"
            );
        }

        LoggerUtils.info(
                "VISA Extension authentication completed"
                        + " | Questions answered: "
                        + answeredCount
        );
    }

    private boolean isVisaAuthenticationModalVisible() {

        return DriverFactory.getDriver()
                .findElements(visaAuthenticationModal)
                .stream()
                .anyMatch(element -> {
                    try {
                        return element.isDisplayed();
                    } catch (Exception e) {
                        return false;
                    }
                });
    }

    private void waitForVisaAuthenticationProgress(
            int answeredCount) {

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(10)
        );

        wait.ignoring(
                StaleElementReferenceException.class
        ).until(driver -> {

            boolean modalClosed =
                    driver.findElements(visaAuthenticationModal)
                            .stream()
                            .noneMatch(element -> {
                                try {
                                    return element.isDisplayed();
                                } catch (Exception e) {
                                    return false;
                                }
                            });

            if (modalClosed) {
                return true;
            }

            int completedCount = driver.findElements(
                    By.xpath(
                            "//div[contains(@class,'modal-content')]" +
                            "[.//div[normalize-space()=" +
                            "'Verify Customer For Visa Extension']]" +
                            "//div[contains(@class,'simex-question-number')" +
                            " and contains(@class,'completed')]"
                    )
            ).size();

            return completedCount >= answeredCount
                    ? true
                    : null;
        });
    }

    //-------------------------------Validate request form-----------------------------
    public boolean isVisaExtensionRequestFormDisplayed() {

        try {
            return Wait.waitForVisibility(
                    expatDocumentTypeDropdown
            ).isDisplayed();

        } catch (Exception e) {

            LoggerUtils.error(
                    "VISA Extension request form was not displayed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    //----------------------------------Select the two dropdowns--------------------------------
    public void selectExpatDocumentType(
            String documentType) {

        selectedExpatDocumentType =
                documentType.trim();

        WebElement dropdown = Wait.waitForVisibility(
                expatDocumentTypeDropdown
        );

        new Select(dropdown)
                .selectByVisibleText(
                        selectedExpatDocumentType
                );

        LoggerUtils.info(
                "Expat document type selected: "
                        + selectedExpatDocumentType
        );
    }
    public void selectNewVisaType(
            String visaType) {

        selectedNewVisaType =
                visaType.trim();

        WebElement dropdown = Wait.waitForVisibility(
                newVisaTypeDropdown
        );

        new Select(dropdown)
                .selectByVisibleText(
                        selectedNewVisaType
                );

        LoggerUtils.info(
                "New VISA Type selected: "
                        + selectedNewVisaType
        );
    }
    //-----------------------------------------Read old expiry and set a later date---------------------
    public void selectNewVisaExpiryDateAfterOldDate() {

        String oldDateText =
                Wait.waitForVisibility(
                        oldVisaExpiryDateText
                )
                .getText()
                .trim();

        DateTimeFormatter displayFormatter =
                DateTimeFormatter.ofPattern(
                        "dd-MMM-yyyy",
                        Locale.ENGLISH
                );

        oldVisaExpiryDate =
                LocalDate.parse(
                        oldDateText,
                        displayFormatter
                );

        newVisaExpiryDate =
                oldVisaExpiryDate.plusDays(30);

        String browserDateValue =
                newVisaExpiryDate.format(
                        DateTimeFormatter.ISO_LOCAL_DATE
                );

        WebElement dateInput =
                DriverFactory.getDriver()
                        .findElement(
                                newVisaExpiryDateInput
                        );

        JavascriptExecutor js =
                (JavascriptExecutor)
                        DriverFactory.getDriver();

        js.executeScript(
                "const input = arguments[0];" +
                "const value = arguments[1];" +
                "const setter = Object.getOwnPropertyDescriptor(" +
                "HTMLInputElement.prototype, 'value').set;" +
                "setter.call(input, value);" +
                "input.dispatchEvent(new Event('input'," +
                "{bubbles:true}));" +
                "input.dispatchEvent(new Event('change'," +
                "{bubbles:true}));" +
                "input.dispatchEvent(new Event('blur'," +
                "{bubbles:true}));",
                dateInput,
                browserDateValue
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(10)
        );

        wait.until(driver -> {

            String actualValue = driver
                    .findElement(newVisaExpiryDateInput)
                    .getDomProperty("value");

            return browserDateValue.equals(actualValue);
        });

        LoggerUtils.info(
                "VISA expiry dates validated"
                        + " | Old expiry available: true"
                        + " | New expiry later than old: "
                        + newVisaExpiryDate
                                .isAfter(oldVisaExpiryDate)
        );
    }
    //------------------------------------------Enter the new Visa number---------------------------------
    public void enterNewVisaNumber(
            String visaNumber) {

        if (visaNumber == null
                || !visaNumber.matches("\\d+")) {

            throw new IllegalArgumentException(
                    "New VISA Number must be numeric"
            );
        }

        WebElement input = Wait.waitForVisibility(
                newVisaNumberInput
        );

        input.click();
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        input.sendKeys(Keys.BACK_SPACE);
        input.sendKeys(visaNumber);
        input.sendKeys(Keys.TAB);

        LoggerUtils.info(
                "New VISA Number populated successfully"
                        + " | Length: "
                        + visaNumber.length()
        );
    }
    //-----------------------------------------Reusable project-relative file path-----------------------------

    //---------------------------------------------Upload both documents--------------------------------
    public void uploadVisaDocument(
            String fileName) {

       FileUploadUtils.uploadDocument(
                visaDocumentUploadInput,
                fileName,
                "VISA Document"
        );
    }
    public void uploadPassportDocument(
            String fileName) {

    	FileUploadUtils.uploadDocument(
                passportDocumentUploadInput,
                fileName,
                "Passport Document"
        );
    }
    //-----------------Validate and click Continue-----------------------------
    public boolean isVisaContinueButtonEnabled() {

        try {
            LoggerUtils.info(
                    "Waiting for VISA Extension Continue button "
                            + "to become enabled"
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(20)
            );

            WebElement continueButton = wait.until(driver -> {

                List<WebElement> buttons =
                        driver.findElements(
                                visaContinueButton
                        );

                if (buttons.isEmpty()) {
                    return null;
                }

                WebElement button =
                        buttons.get(0);

                String disabled =
                        button.getAttribute("disabled");

                String ariaDisabled =
                        button.getAttribute(
                                "aria-disabled"
                        );

                if (button.isDisplayed()
                        && button.isEnabled()
                        && disabled == null
                        && !"true".equalsIgnoreCase(
                                ariaDisabled
                        )) {

                    return button;
                }

                return null;
            });

            LoggerUtils.info(
                    "VISA Extension Continue button is enabled"
            );

            return continueButton != null;

        } catch (Exception e) {

            LoggerUtils.error(
                    "VISA Extension Continue button "
                            + "did not become enabled: "
                            + e.getMessage()
            );

            return false;
        }
    }

    public void continueVisaExtensionRequest() {

        WebElement button =
                Wait.waitForClickability(
                        visaContinueButton
                );

        scrollToElement(button);
        safeClick(button);

        Wait.waitForVisibility(
                visaConfirmationGrid
        );

        LoggerUtils.info(
                "VISA Extension confirmation form displayed"
        );
    }

    //------------------------------------Validate confirmation data----------------------------
    private By confirmationValueByLabel(
            String label) {

        return By.xpath(
                "//div[contains(@class,'sr-confirmation-form-grid')]" +
                "//div[contains(@class,'form-field')]" +
                "[.//label[contains(normalize-space(.),'" + label + "')]]" +
                "//*[self::select or self::input or self::span]" +
                "[1]"
        );
    }
    private String readConfirmationValue(
            String label) {

        WebElement element =
                Wait.waitForVisibility(
                        confirmationValueByLabel(label)
                );

        String tagName =
                element.getTagName();

        if ("select".equalsIgnoreCase(tagName)) {

            return new Select(element)
                    .getFirstSelectedOption()
                    .getText()
                    .trim();
        }

        if ("input".equalsIgnoreCase(tagName)) {

            String value =
                    element.getDomProperty("value");

            return value == null
                    ? ""
                    : value.trim();
        }

        return element.getText().trim();
    }
    public boolean areVisaConfirmationDetailsCorrect() {

        try {
            LoggerUtils.info(
                    "Validating VISA Extension confirmation details"
            );

            Wait.waitForVisibility(
                    visaConfirmationGrid
            );

            String actualExpatDocumentType =
                    readConfirmationDropdownValue(
                            confirmationExpatDocType,
                            "Expat Document Type"
                    );

            String actualOldExpiryText =
                    readConfirmationDate(
                            confirmationOldVisaExpiryDate,
                            "Old VISA Expiry Date"
                    );

            String actualNewExpiryText =
                    readConfirmationDate(
                            confirmationNewVisaExpiryDate,
                            "New VISA Expiry Date"
                    );

            String actualNewVisaType =
                    readConfirmationDropdownValue(
                            confirmationNewVisaType,
                            "New VISA Type"
                    );

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern(
                            "dd-MMM-yyyy",
                            Locale.ENGLISH
                    );

            LocalDate confirmationOldExpiry =
                    LocalDate.parse(
                            actualOldExpiryText,
                            formatter
                    );

            LocalDate confirmationNewExpiry =
                    LocalDate.parse(
                            actualNewExpiryText,
                            formatter
                    );

            boolean expatDocumentTypeMatches =
                    selectedExpatDocumentType != null
                            && selectedExpatDocumentType
                            .equalsIgnoreCase(
                                    actualExpatDocumentType
                            );

            boolean newVisaTypeMatches =
                    selectedNewVisaType != null
                            && selectedNewVisaType
                            .equalsIgnoreCase(
                                    actualNewVisaType
                            );

            boolean oldExpiryMatches =
                    oldVisaExpiryDate != null
                            && oldVisaExpiryDate.equals(
                                    confirmationOldExpiry
                            );

            boolean newExpiryMatches =
                    newVisaExpiryDate != null
                            && newVisaExpiryDate.equals(
                                    confirmationNewExpiry
                            );

            boolean newExpiryIsLater =
                    confirmationNewExpiry.isAfter(
                            confirmationOldExpiry
                    );

            LoggerUtils.info(
                    "VISA confirmation validation"
                            + " | Expat Document Type correct: "
                            + expatDocumentTypeMatches
                            + " | New VISA Type correct: "
                            + newVisaTypeMatches
                            + " | Old expiry correct: "
                            + oldExpiryMatches
                            + " | New expiry correct: "
                            + newExpiryMatches
                            + " | New expiry later than old: "
                            + newExpiryIsLater
            );

            return expatDocumentTypeMatches
                    && newVisaTypeMatches
                    && oldExpiryMatches
                    && newExpiryMatches
                    && newExpiryIsLater;

        } catch (Exception e) {

            LoggerUtils.error(
                    "VISA confirmation validation failed"
                            + " | Exception: "
                            + e.getClass().getSimpleName()
                            + " | Reason: "
                            + e.getMessage()
            );

            return false;
        }
    }
    //------------------------------------------Submit Visa request and capture SR number-------------------------
    public void submitVisaExtensionRequest() {

        LoggerUtils.info(
                "Submitting VISA Extension request"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement submitButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        visaSubmitButton
                )
        );

        String disabledAttribute =
                submitButton.getAttribute("disabled");

        String ariaDisabled =
                submitButton.getAttribute(
                        "aria-disabled"
                );

        if (!submitButton.isEnabled()
                || disabledAttribute != null
                || "true".equalsIgnoreCase(
                        ariaDisabled
                )) {

            throw new IllegalStateException(
                    "VISA Extension Submit button is disabled"
            );
        }

        scrollToElement(submitButton);

        try {
            submitButton.click();

            LoggerUtils.info(
                    "VISA Extension Submit button clicked "
                            + "using Selenium"
            );

        } catch (Exception normalClickError) {

            LoggerUtils.info(
                    "Normal VISA Submit click failed. "
                            + "Trying JavaScript click."
            );

            /*
             * Re-locate before JavaScript click in case
             * confirmation form was redrawn.
             */
            submitButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            visaSubmitButton
                    )
            );

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            submitButton
                    );
        }

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        visaSuccessMessage
                )
        );

        LoggerUtils.info(
                "VISA Extension success popup displayed"
        );
    }
    public boolean isVisaExtensionSrSubmitted() {

        try {
            LoggerUtils.info(
                    "Validating VISA Extension SR submission"
            );

            WebElement successMessage =
                    Wait.waitForVisibility(
                            visaSuccessMessage
                    );

            WebElement srNumberElement =
                    Wait.waitForVisibility(
                            visaSuccessSrNumber
                    );

            String successText =
                    successMessage.getText()
                            .trim()
                            .replaceAll("\\s+", " ");

            String srNumberText =
                    srNumberElement.getText()
                            .trim()
                            .replaceAll("\\s+", " ");

            /*
             * Do not log the entire popup content.
             */
            createdSrNumber =
                    extractSrNumber(srNumberText);

            boolean successMessageDisplayed =
                    successMessage.isDisplayed()
                            && successText.equalsIgnoreCase(
                                    "SR Submitted Successfully"
                            );

            boolean srNumberCaptured =
                    createdSrNumber != null
                            && !createdSrNumber.isBlank();

            boolean submitted =
                    successMessageDisplayed
                            && srNumberCaptured;

            LoggerUtils.info(
                    "VISA Extension SR submission validation"
                            + " | Success message displayed: "
                            + successMessageDisplayed
                            + " | SR number captured: "
                            + srNumberCaptured
                            + " | Submitted: "
                            + submitted
            );

            return submitted;

        } catch (Exception e) {

            LoggerUtils.error(
                    "VISA Extension SR submission validation failed"
                            + " | Exception: "
                            + e.getClass().getSimpleName()
                            + " | Reason: "
                            + e.getMessage()
            );

            return false;
        }
    }
    public void closeVisaExtensionSuccessPopup() {

        LoggerUtils.info(
                "Closing VISA Extension success popup"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement okButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        visaSuccessOkButton
                )
        );

        scrollToElement(okButton);

        try {
            okButton.click();

            LoggerUtils.info(
                    "VISA Extension success popup OK "
                            + "clicked using Selenium"
            );

        } catch (Exception normalClickError) {

            LoggerUtils.info(
                    "Normal OK click failed. "
                            + "Trying JavaScript click."
            );

            /*
             * Re-locate because the popup may have re-rendered.
             */
            okButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            visaSuccessOkButton
                    )
            );

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            okButton
                    );
        }

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        visaSuccessPopup
                )
        );

        LoggerUtils.info(
                "VISA Extension success popup closed successfully"
        );
    }
    //-----------------------------Open Service Request & Orders tab-----------------------------
    public void openServiceRequestAndOrdersTab() {

        LoggerUtils.info(
                "Opening Service Request & Orders tab"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        boolean active =
                DriverFactory.getDriver()
                        .findElements(
                                activeServiceRequestAndOrdersTab
                        )
                        .stream()
                        .anyMatch(element -> {
                            try {
                                return element.isDisplayed();
                            } catch (Exception e) {
                                return false;
                            }
                        });

        if (!active) {

            WebElement tab = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            serviceRequestAndOrdersTab
                    )
            );

            scrollToElement(tab);
            safeClick(tab);
        }

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        activeServiceRequestAndOrdersTab
                )
        );

        LoggerUtils.info(
                "Service Request & Orders tab opened"
        );
    }
    //-----------------------Find and open the captured Visa SR----------------------------
    private By createdVisaSrCell() {

        if (createdSrNumber == null
                || createdSrNumber.isBlank()) {

            throw new RuntimeException(
                    "VISA Extension SR number is unavailable"
            );
        }

        return By.xpath(
                "//div[@id='panel-srAndOrders']" +
                "//td[contains(@class,'clickable-cell')" +
                " and (@title='" + createdSrNumber + "'" +
                " or normalize-space()='" + createdSrNumber + "')]"
        );
    }
    public boolean isCreatedVisaSrDisplayed() {

        try {
            WebElement srCell =
                    Wait.waitForVisibility(
                            createdVisaSrCell()
                    );

            return srCell.isDisplayed();

        } catch (Exception e) {

            LoggerUtils.error(
                    "Created VISA Extension SR was not displayed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    public void openCreatedVisaSrDetails() {

        WebElement srCell =
                Wait.waitForClickability(
                        createdVisaSrCell()
                );

        scrollToElement(srCell);
        safeClick(srCell);

        Wait.waitForVisibility(srViewModal);

        LoggerUtils.info(
                "Created VISA Extension SR details opened"
        );
    }
    //-------------------------------------Validate the final SR details------------------------------
    public boolean areVisaExtensionSrDetailsCorrect() {

        try {
            String type = Wait
                    .waitForVisibility(
                            visaSrTypeDetails
                    )
                    .getText()
                    .trim();

            String subType = Wait
                    .waitForVisibility(
                            visaSrSubTypeDetails
                    )
                    .getText()
                    .trim();

            String subSubType = Wait
                    .waitForVisibility(
                            visaSrSubSubTypeDetails
                    )
                    .getText()
                    .trim();

            String expatDocType = Wait
                    .waitForVisibility(
                            visaSrExpatDocTypeDetails
                    )
                    .getText()
                    .trim();

            String oldExpiry = Wait
                    .waitForVisibility(
                            visaSrOldExpiryDetails
                    )
                    .getText()
                    .trim();

            String newExpiry = Wait
                    .waitForVisibility(
                            visaSrNewExpiryDetails
                    )
                    .getText()
                    .trim();

            String newVisaType = Wait
                    .waitForVisibility(
                            visaSrNewVisaTypeDetails
                    )
                    .getText()
                    .trim();

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern(
                            "dd-MMM-yyyy",
                            Locale.ENGLISH
                    );

            LocalDate actualOldExpiry =
                    LocalDate.parse(
                            oldExpiry,
                            formatter
                    );

            LocalDate actualNewExpiry =
                    LocalDate.parse(
                            newExpiry,
                            formatter
                    );

            boolean valid =
                    type.equalsIgnoreCase("Services")
                    && subType.equalsIgnoreCase(
                            "Foreign Nationals"
                    )
                    && subSubType.equalsIgnoreCase(
                            "Visa Expiry Extension"
                    )
                    && expatDocType.equalsIgnoreCase(
                            selectedExpatDocumentType
                    )
                    && newVisaType.equalsIgnoreCase(
                            selectedNewVisaType
                    )
                    && actualNewExpiry.isAfter(
                            actualOldExpiry
                    );

            LoggerUtils.info(
                    "VISA Extension SR detail validation"
                            + " | Type valid: "
                            + type.equalsIgnoreCase("Services")
                            + " | Sub-Type valid: "
                            + subType.equalsIgnoreCase(
                                    "Foreign Nationals"
                            )
                            + " | Sub-Sub-Type valid: "
                            + subSubType.equalsIgnoreCase(
                                    "Visa Expiry Extension"
                            )
                            + " | Expiry extension valid: "
                            + actualNewExpiry.isAfter(
                                    actualOldExpiry
                            )
            );

            return valid;

        } catch (Exception e) {

            LoggerUtils.error(
                    "VISA Extension SR detail validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }

    private String readConfirmationDropdownValue(
            By locator,
            String fieldName) {

        WebElement dropdownElement =
                Wait.waitForVisibility(locator);

        String selectedValue =
                new Select(dropdownElement)
                        .getFirstSelectedOption()
                        .getText()
                        .trim();

        if (selectedValue.isBlank()
                || selectedValue.equalsIgnoreCase(
                        "--Select--"
                )) {

            throw new IllegalStateException(
                    fieldName
                            + " is blank or not selected "
                            + "in confirmation form"
            );
        }

        return selectedValue;
    }
    private String readConfirmationDate(
            By locator,
            String fieldName) {

        WebElement dateElement =
                Wait.waitForVisibility(locator);

        String displayedDate =
                dateElement.getText()
                        .trim()
                        .replaceAll("\\s+", " ");

        if (displayedDate.isBlank()
                || displayedDate.equals("*")
                || displayedDate.equalsIgnoreCase(
                        "dd-mmm-yyyy"
                )) {

            throw new IllegalStateException(
                    fieldName
                            + " is unavailable in confirmation form"
            );
        }

        return displayedDate;
    }
    //--------------------------------------SR negative validation-----------------------
    public void enterEnquirySrWithoutMandatorySubSubType() {

        LoggerUtils.info(
                "Entering Enquiry SR classification while "
                        + "leaving mandatory Sub-Sub-Type blank"
        );

        setValueIfRequired(
                srType,
                "Enterprise"
        );

        setValueIfRequired(
                srSubType,
                "Enquiry"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        WebElement subSubTypeField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        srSubSubType
                )
        );

        /*
         * Deliberately leave this mandatory field blank.
         * Keyboard clearing is used to trigger controlled-form events.
         */
        subSubTypeField.click();

        subSubTypeField.sendKeys(
                Keys.chord(Keys.CONTROL, "a")
        );

        subSubTypeField.sendKeys(
                Keys.BACK_SPACE
        );

        subSubTypeField.sendKeys(
                Keys.TAB
        );

        wait.until(driver -> {

            String currentValue = driver
                    .findElement(srSubSubType)
                    .getAttribute("value");

            return currentValue == null
                    || currentValue.isBlank();
        });

        LoggerUtils.info(
                "Enquiry SR classification entered"
                        + " | SR Type: Enterprise"
                        + " | SR Sub-Type: Enquiry"
                        + " | SR Sub-Sub-Type blank: true"
        );
    }
    public void attemptSrSubmissionWithMissingMandatoryDetails() {

        LoggerUtils.info(
                "Attempting SR submission with missing "
                        + "mandatory Sub-Sub-Type"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        /*
         * Use presence first because a disabled button will never
         * satisfy elementToBeClickable().
         */
        WebElement submitButton = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        addSrSubmitButton
                )
        );

        scrollToElement(submitButton);

        String buttonClass =
                submitButton.getAttribute("class");

        String disabledAttribute =
                submitButton.getAttribute("disabled");

        String ariaDisabled =
                submitButton.getAttribute("aria-disabled");

        boolean visuallyDisabled =
                buttonClass != null
                        && buttonClass.contains("disable-btn");

        boolean functionallyDisabled =
                !submitButton.isEnabled()
                        || disabledAttribute != null
                        || "true".equalsIgnoreCase(ariaDisabled)
                        || visuallyDisabled;

        LoggerUtils.info(
                "Add SR Submit button state"
                        + " | Displayed: "
                        + submitButton.isDisplayed()
                        + " | Selenium enabled: "
                        + submitButton.isEnabled()
                        + " | Disabled attribute: "
                        + disabledAttribute
                        + " | Aria-disabled: "
                        + ariaDisabled
                        + " | Disable class present: "
                        + visuallyDisabled
                        + " | Submission blocked: "
                        + functionallyDisabled
        );

        if (functionallyDisabled) {

            srSubmissionBlockedByDisabledButton = true;

            LoggerUtils.info(
                    "SR submission is already blocked because "
                            + "the Submit button is disabled"
            );

            /*
             * Do not JavaScript-click a disabled control.
             * That would bypass the validation being tested.
             */
            return;
        }

        srSubmissionBlockedByDisabledButton = false;

        safeClick(submitButton);

        /*
         * If the button was enabled and clicked, wait for either
         * mandatory validation or unexpected success.
         */
        wait.until(driver -> {

            boolean validationDisplayed =
                    driver.findElements(
                            srSubSubTypeMandatoryError
                    )
                    .stream()
                    .anyMatch(element -> {
                        try {
                            return element.isDisplayed()
                                    && !element.getText()
                                    .trim()
                                    .isBlank();
                        } catch (Exception e) {
                            return false;
                        }
                    });

            boolean successModalDisplayed =
                    driver.findElements(srSuccessModal)
                            .stream()
                            .anyMatch(element -> {
                                try {
                                    return element.isDisplayed();
                                } catch (Exception e) {
                                    return false;
                                }
                            });

            return validationDisplayed
                    || successModalDisplayed
                    ? true
                    : null;
        });

        LoggerUtils.info(
                "SR Submit button was clicked and "
                        + "the resulting UI state was captured"
        );
    }
    //---------------------------------Validate that submission was blocked--------------------------
    public boolean isSrSubmissionBlocked() {

        try {
            LoggerUtils.info(
                    "Validating SR submission was blocked"
            );

            boolean successModalDisplayed =
                    DriverFactory.getDriver()
                            .findElements(srSuccessModal)
                            .stream()
                            .anyMatch(element -> {
                                try {
                                    return element.isDisplayed();
                                } catch (Exception e) {
                                    return false;
                                }
                            });

            boolean addSrModalDisplayed =
                    DriverFactory.getDriver()
                            .findElements(addSrModal)
                            .stream()
                            .anyMatch(element -> {
                                try {
                                    return element.isDisplayed();
                                } catch (Exception e) {
                                    return false;
                                }
                            });

            boolean validationDisplayed =
                    DriverFactory.getDriver()
                            .findElements(
                                    visibleSrMandatoryErrors
                            )
                            .stream()
                            .anyMatch(element -> {
                                try {
                                    return element.isDisplayed()
                                            && !element.getText()
                                            .trim()
                                            .isBlank();
                                } catch (Exception e) {
                                    return false;
                                }
                            });

            boolean blocked =
                    !successModalDisplayed
                            && addSrModalDisplayed
                            && (srSubmissionBlockedByDisabledButton
                            || validationDisplayed);

            LoggerUtils.info(
                    "SR mandatory validation state"
                            + " | Submit disabled: "
                            + srSubmissionBlockedByDisabledButton
                            + " | Success modal displayed: "
                            + successModalDisplayed
                            + " | Add SR modal displayed: "
                            + addSrModalDisplayed
                            + " | Validation displayed: "
                            + validationDisplayed
                            + " | Submission blocked: "
                            + blocked
            );

            return blocked;

        } catch (Exception e) {

            LoggerUtils.error(
                    "SR submission-block validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    public boolean isSubSubTypeMandatoryValidationDisplayed() {

        try {
            LoggerUtils.info(
                    "Validating mandatory Sub-Sub-Type handling"
            );

            List<WebElement> messages =
                    DriverFactory.getDriver()
                            .findElements(
                                    srSubSubTypeMandatoryError
                            );

            WebElement displayedMessage =
                    messages.stream()
                            .filter(element -> {
                                try {
                                    return element.isDisplayed()
                                            && !element.getText()
                                            .trim()
                                            .isBlank();
                                } catch (Exception e) {
                                    return false;
                                }
                            })
                            .findFirst()
                            .orElse(null);

            if (displayedMessage == null) {

                LoggerUtils.info(
                        "Mandatory message was not displayed, "
                                + "but Submit button blocked submission: "
                                + srSubmissionBlockedByDisabledButton
                );

                return srSubmissionBlockedByDisabledButton;
            }

            String actualMessage =
                    displayedMessage.getText()
                            .trim()
                            .replaceAll("\\s+", " ");

            String normalizedMessage =
                    actualMessage.toLowerCase();

            boolean valid =
                    normalizedMessage.contains("sub-sub-type")
                            && (normalizedMessage.contains("mandatory")
                            || normalizedMessage.contains("required"));

            LoggerUtils.info(
                    "Sub-Sub-Type mandatory validation"
                            + " | Message: "
                            + actualMessage
                            + " | Message valid: "
                            + valid
            );

            return valid;

        } catch (Exception e) {

            LoggerUtils.error(
                    "Sub-Sub-Type mandatory validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    public boolean isAddSrModalStillOpen() {

        try {
            LoggerUtils.info(
                    "Validating Add SR modal remains open"
            );

            WebElement modal =
                    Wait.waitForVisibility(addSrModal);

            boolean modalOpen =
                    modal != null
                            && modal.isDisplayed();

            LoggerUtils.info(
                    "Add SR modal remains open: "
                            + modalOpen
            );

            return modalOpen;

        } catch (Exception e) {

            LoggerUtils.error(
                    "Add SR modal is not open: "
                            + e.getMessage()
            );

            return false;
        }
    }

    //-------------------------------------------SR details verification----------------------------------------------
    private String getSrDetailText(
            By locator,
            String fieldName) {

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        locator
                )
        );

        String value = element.getText()
                .trim()
                .replaceAll("\\s+", " ");

        if (value.isBlank()) {

            throw new IllegalStateException(
                    "SR detail value is blank for: "
                            + fieldName
            );
        }

        return value;
    }
    public boolean validateSrClassification(
            String expectedType,
            String expectedSubType,
            String expectedSubSubType) {

        try {
            LoggerUtils.info(
                    "Validating created SR classification"
            );

            Wait.waitForVisibility(srViewModal);

            String actualType = getSrDetailText(
                    srDetailsType,
                    "Type"
            );

            String actualSubType = getSrDetailText(
                    srDetailsSubType,
                    "Sub-Type"
            );

            String actualSubSubType = getSrDetailText(
                    srDetailsSubSubType,
                    "Sub-SubType"
            );

            boolean typeMatches =
                    actualType.equalsIgnoreCase(
                            expectedType
                    );

            boolean subTypeMatches =
                    actualSubType.equalsIgnoreCase(
                            expectedSubType
                    );

            boolean subSubTypeMatches =
                    actualSubSubType.equalsIgnoreCase(
                            expectedSubSubType
                    );

            LoggerUtils.info(
                    "SR classification validation"
                            + " | Type matches: "
                            + typeMatches
                            + " | Sub-Type matches: "
                            + subTypeMatches
                            + " | Sub-SubType matches: "
                            + subSubTypeMatches
            );

            if (!typeMatches) {
                LoggerUtils.error(
                        "SR Type mismatch"
                                + " | Expected: "
                                + expectedType
                                + " | Actual: "
                                + actualType
                );
            }

            if (!subTypeMatches) {
                LoggerUtils.error(
                        "SR Sub-Type mismatch"
                                + " | Expected: "
                                + expectedSubType
                                + " | Actual: "
                                + actualSubType
                );
            }

            if (!subSubTypeMatches) {
                LoggerUtils.error(
                        "SR Sub-SubType mismatch"
                                + " | Expected: "
                                + expectedSubSubType
                                + " | Actual: "
                                + actualSubSubType
                );
            }

            return typeMatches
                    && subTypeMatches
                    && subSubTypeMatches;

        } catch (Exception e) {

            LoggerUtils.error(
                    "SR classification validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }

    public boolean validateSrStatus(
            String expectedStatus) {

        try {
            LoggerUtils.info(
                    "Validating SR status"
            );

            Wait.waitForVisibility(srViewModal);

            String actualStatus = getSrDetailText(
                    srDetailsStatus,
                    "Status"
            );

            boolean matches =
                    normalizeSrValue(actualStatus)
                            .equals(
                                    normalizeSrValue(
                                            expectedStatus
                                    )
                            );

            LoggerUtils.info(
                    "SR status validation"
                            + " | Expected: "
                            + expectedStatus
                            + " | Actual: "
                            + actualStatus
                            + " | Matches: "
                            + matches
            );

            return matches;

        } catch (Exception e) {

            LoggerUtils.error(
                    "SR status validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    public boolean validateSrSource(
            String expectedSource) {

        try {
            LoggerUtils.info(
                    "Validating SR source"
            );

            Wait.waitForVisibility(srViewModal);

            String actualSource = getSrDetailText(
                    srDetailsSource,
                    "Source"
            );

            String normalizedActual =
                    normalizeSrValue(actualSource);

            String normalizedExpected =
                    normalizeSrValue(expectedSource);

            boolean matches =
                    normalizedActual.equals(
                            normalizedExpected
                    )
                    || normalizedActual.startsWith(
                            normalizedExpected + " -"
                    );

            LoggerUtils.info(
                    "SR source validation"
                            + " | Expected: "
                            + expectedSource
                            + " | Actual: "
                            + actualSource
                            + " | Matches: "
                            + matches
            );

            return matches;

        } catch (Exception e) {

            LoggerUtils.error(
                    "SR source validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    public boolean isSrManualIndicatorDisplayed() {

        try {
            LoggerUtils.info(
                    "Validating SR manual indicator"
            );

            Wait.waitForVisibility(srViewModal);

            String actualValue = getSrDetailText(
                    srDetailsIsManual,
                    "Is Manual"
            );

            boolean valid =
                    actualValue.equalsIgnoreCase("Yes")
                            || actualValue.equalsIgnoreCase("No");

            LoggerUtils.info(
                    "SR manual indicator"
                            + " | Value available: "
                            + !actualValue.isBlank()
                            + " | Supported value: "
                            + valid
            );

            return valid;

        } catch (Exception e) {

            LoggerUtils.error(
                    "SR manual-indicator validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    public boolean validateSrManualIndicator(
            String expectedValue) {

        try {
            String actualValue = getSrDetailText(
                    srDetailsIsManual,
                    "Is Manual"
            );

            boolean matches =
                    actualValue.equalsIgnoreCase(
                            expectedValue
                    );

            LoggerUtils.info(
                    "SR manual-indicator validation"
                            + " | Expected: "
                            + expectedValue
                            + " | Actual: "
                            + actualValue
                            + " | Matches: "
                            + matches
            );

            return matches;

        } catch (Exception e) {

            LoggerUtils.error(
                    "SR manual-indicator validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    private String normalizeSrValue(
            String value) {

        return value == null
                ? ""
                : value.trim()
                        .replaceAll("\\s+", " ")
                        .toLowerCase();
    }
    public boolean validateCreatedSrClosureType(
            String expectedClosureType) {

        try {
            LoggerUtils.info(
                    "Validating Closure Type for created SR"
                            + " | Expected Closure Type: "
                            + expectedClosureType
            );

            if (createdSrNumber == null
                    || createdSrNumber.isBlank()) {

                LoggerUtils.error(
                        "Created SR number is unavailable"
                );

                return false;
            }

            if (expectedClosureType == null
                    || expectedClosureType.isBlank()) {

                LoggerUtils.error(
                        "Expected SR Closure Type is unavailable"
                );

                return false;
            }

            Wait.waitForVisibility(srHistoryCard);

            /*
             * Ensure the created SR row itself is displayed.
             */
            WebElement srRow =
                    Wait.waitForVisibility(
                            createdSrRow()
                    );

            if (!srRow.isDisplayed()) {

                LoggerUtils.error(
                        "Created SR row is not displayed"
                );

                return false;
            }

            /*
             * Find Closure Type only inside the created SR row.
             */
            WebElement closureTypeCell =
                    Wait.waitForVisibility(
                            createdSrClosureTypeCell(
                                    expectedClosureType
                            )
                    );

            String actualClosureType =
                    closureTypeCell.getText()
                            .trim()
                            .replaceAll("\\s+", " ");

            if (actualClosureType.isBlank()) {

                actualClosureType =
                        closureTypeCell
                                .getAttribute("title");
            }

            boolean matches =
                    actualClosureType != null
                            && actualClosureType
                            .trim()
                            .equalsIgnoreCase(
                                    expectedClosureType.trim()
                            );

            LoggerUtils.info(
                    "Created SR Closure Type validation"
                            + " | Expected: "
                            + expectedClosureType
                            + " | Actual: "
                            + actualClosureType
                            + " | Matches: "
                            + matches
            );

            return matches;

        } catch (Exception e) {

            LoggerUtils.error(
                    "Created SR Closure Type validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    //----------------------------------db sr validation------------------------------
    public boolean waitForEnquirySmsNotification(
            String expectedMsisdn) {

        try {
            LoggerUtils.info(
                    "Waiting for Enquiry SR SMS notification audit"
            );

            if (createdSrNumber == null
                    || createdSrNumber.isBlank()) {

                LoggerUtils.error(
                        "Created SR number is unavailable "
                                + "for notification verification"
                );

                return false;
            }

            if (expectedMsisdn == null
                    || expectedMsisdn.isBlank()) {

                LoggerUtils.error(
                        "Expected customer MSISDN is unavailable"
                );

                return false;
            }

            String templateId =
                    ConfigReader.get(
                            "notification.enquiry.template.id"
                    );

            long timeoutSeconds =
                    Long.parseLong(
                            ConfigReader.get(
                                    "notification.sms.poll.timeout.seconds"
                            )
                    );

            long intervalSeconds =
                    Long.parseLong(
                            ConfigReader.get(
                                    "notification.sms.poll.interval.seconds"
                            )
                    );

            latestSmsNotificationAudit =
                    NotificationVerifier
                            .waitForSmsNotification(
                                    createdSrNumber,
                                    templateId,
                                    Duration.ofSeconds(
                                            timeoutSeconds
                                    ),
                                    Duration.ofSeconds(
                                            intervalSeconds
                                    )
                            );

            boolean srMatches =
                    createdSrNumber.equalsIgnoreCase(
                            latestSmsNotificationAudit
                                    .getSrNumber()
                    );

            boolean msisdnMatches =
                    expectedMsisdn.equals(
                            latestSmsNotificationAudit
                                    .getCustomerMsisdn()
                    );

            boolean templateMatches =
                    templateId.equalsIgnoreCase(
                            latestSmsNotificationAudit
                                    .getTemplateId()
                    );

            LoggerUtils.info(
                    "SMS notification correlation validation"
                            + " | SR matched: "
                            + srMatches
                            + " | Customer MSISDN matched: "
                            + msisdnMatches
                            + " | Template matched: "
                            + templateMatches
            );

            return srMatches
                    && msisdnMatches
                    && templateMatches;

        } catch (Exception e) {

            LoggerUtils.error(
                    "Enquiry SMS notification verification failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    public boolean doesSmsNotificationContainCreatedSrNumber() {

        try {
            LoggerUtils.info(
                    "Validating SMS notification content"
            );

            if (latestSmsNotificationAudit == null) {

                LoggerUtils.error(
                        "SMS notification audit is unavailable"
                );

                return false;
            }

            String notificationText =
                    latestSmsNotificationAudit
                            .getNotificationText();

            if (notificationText == null
                    || notificationText.isBlank()) {

                LoggerUtils.error(
                        "SMS notification text is blank"
                );

                return false;
            }

            boolean srNumberPresent =
                    notificationText.contains(
                            createdSrNumber
                    );

            String normalizedText =
                    notificationText
                            .trim()
                            .replaceAll("\\s+", " ")
                            .toLowerCase();

            boolean serviceRequestMeaningPresent =
                    normalizedText.contains(
                            "service request"
                    );

            boolean creationMeaningPresent =
                    normalizedText.contains("created");

            LoggerUtils.info(
                    "SMS notification content validation"
                            + " | Notification text available: true"
                            + " | Created SR number present: "
                            + srNumberPresent
                            + " | Service Request meaning present: "
                            + serviceRequestMeaningPresent
                            + " | Creation meaning present: "
                            + creationMeaningPresent
            );

            /*
             * Do not print the complete notification text.
             * It can contain customer-sensitive information.
             */
            return srNumberPresent
                    && serviceRequestMeaningPresent
                    && creationMeaningPresent;

        } catch (Exception e) {

            LoggerUtils.error(
                    "SMS notification content validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    public boolean doesSmsNotificationMatchSitOutcome() {

        try {
            LoggerUtils.info(
                    "Validating SIT SMS notification outcome"
            );

            if (latestSmsNotificationAudit == null) {

                LoggerUtils.error(
                        "SMS notification audit is unavailable"
                );

                return false;
            }

            String expectedStatus =
                    ConfigReader.get(
                            "notification.sms.expected.status"
                    );

            String expectedErrorCode =
                    ConfigReader.get(
                            "notification.sms.expected.error.code"
                    );

            String expectedErrorText =
                    ConfigReader.get(
                            "notification.sms.expected.error.text"
                    );

            String actualStatus =
                    latestSmsNotificationAudit
                            .getStatus();

            String actualErrorCode =
                    latestSmsNotificationAudit
                            .getErrorCode();

            String actualErrorText =
                    latestSmsNotificationAudit
                            .getError();

            boolean statusMatches =
                    normalizeNotificationValue(
                            expectedStatus
                    ).equals(
                            normalizeNotificationValue(
                                    actualStatus
                            )
                    );

            boolean errorCodeMatches =
                    normalizeNotificationValue(
                            expectedErrorCode
                    ).equals(
                            normalizeNotificationValue(
                                    actualErrorCode
                            )
                    );

            boolean errorTextMatches =
                    normalizeNotificationValue(
                            expectedErrorText
                    ).equals(
                            normalizeNotificationValue(
                                    actualErrorText
                            )
                    );

            boolean notificationIdAvailable =
                    latestSmsNotificationAudit
                            .getNotificationId() != null
                    && !latestSmsNotificationAudit
                            .getNotificationId()
                            .isBlank();

            boolean messageIdAvailable =
                    latestSmsNotificationAudit
                            .getMessageId() != null
                    && !latestSmsNotificationAudit
                            .getMessageId()
                            .isBlank();

            LoggerUtils.info(
                    "SIT SMS notification outcome validation"
                            + " | Expected status: "
                            + expectedStatus
                            + " | Actual status: "
                            + actualStatus
                            + " | Status matched: "
                            + statusMatches
                            + " | Error code matched: "
                            + errorCodeMatches
                            + " | Error text matched: "
                            + errorTextMatches
                            + " | Notification ID available: "
                            + notificationIdAvailable
                            + " | Message ID available: "
                            + messageIdAvailable
            );

            return statusMatches
                    && errorCodeMatches
                    && errorTextMatches
                    && notificationIdAvailable
                    && messageIdAvailable;

        } catch (Exception e) {

            LoggerUtils.error(
                    "SIT SMS notification outcome validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    private String normalizeNotificationValue(
            String value) {

        return value == null
                ? ""
                : value.trim()
                        .replaceAll("\\s+", " ")
                        .toLowerCase();
    }
    //-------------------------------Click Create Enquiry SR------------------------------
    public void openPinPukEnquirySrForm() {
        LoggerUtils.info(
                "Opening PIN/PUK Enquiry SR form"
        );

        WebElement createButton =
                Wait.waitForClickability(
                        createPinPukEnquirySrButton
                );

        scrollToElement(createButton);
        safeClick(createButton);

        Wait.waitForVisibility(
                pinPukEnquiryModal
        );

        LoggerUtils.info(
                "PIN/PUK Enquiry SR form displayed"
        );
    }
    //--------------------------------Validate Type, Sub-Type and Sub-Sub-Type-----------------------
    public boolean validatePinPukEnquiryClassification(
            String expectedType,
            String expectedSubType,
            String expectedSubSubType) {

        try {
            LoggerUtils.info(
                    "Validating PIN/PUK Enquiry SR classification"
            );

            Wait.waitForVisibility(
                    pinPukEnquiryModal
            );

            String actualType =
                    Wait.waitForVisibility(
                            pinPukEnquiryClassificationValue(
                                    "Type"
                            )
                    )
                    .getText()
                    .trim()
                    .replaceAll("\\s+", " ");

            String actualSubType =
                    Wait.waitForVisibility(
                            pinPukEnquiryClassificationValue(
                                    "Sub Type"
                            )
                    )
                    .getText()
                    .trim()
                    .replaceAll("\\s+", " ");

            String actualSubSubType =
                    Wait.waitForVisibility(
                            pinPukEnquiryClassificationValue(
                                    "Sub Sub Type"
                            )
                    )
                    .getText()
                    .trim()
                    .replaceAll("\\s+", " ");

            boolean typeMatches =
                    actualType.equalsIgnoreCase(
                            expectedType
                    );

            boolean subTypeMatches =
                    actualSubType.equalsIgnoreCase(
                            expectedSubType
                    );

            boolean subSubTypeMatches =
                    actualSubSubType.equalsIgnoreCase(
                            expectedSubSubType
                    );

            LoggerUtils.info(
                    "PIN/PUK Enquiry classification validation"
                            + " | Type matches: "
                            + typeMatches
                            + " | Sub-Type matches: "
                            + subTypeMatches
                            + " | Sub-Sub-Type matches: "
                            + subSubTypeMatches
            );

            return typeMatches
                    && subTypeMatches
                    && subSubTypeMatches;

        } catch (Exception e) {
            LoggerUtils.error(
                    "PIN/PUK Enquiry classification validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
    //----------------------------Select the enquiry type--------------------------
    public void selectPinPukEnquiryType(
            String enquiryType) {

        LoggerUtils.info(
                "Selecting PIN/PUK enquiry type: "
                        + enquiryType
        );

        WebElement enquiryDropdown =
                Wait.waitForVisibility(
                        pinPukEnquiryTypeDropdown
                );

        Select select =
                new Select(enquiryDropdown);

        select.selectByVisibleText(
                enquiryType
        );

        String selectedValue =
                select.getFirstSelectedOption()
                        .getText()
                        .trim();

        if (!selectedValue.equalsIgnoreCase(
                enquiryType)) {

            throw new IllegalStateException(
                    "PIN/PUK enquiry type was not selected"
                            + " | Expected: "
                            + enquiryType
                            + " | Actual: "
                            + selectedValue
            );
        }

        LoggerUtils.info(
                "PIN/PUK enquiry type selected successfully: "
                        + selectedValue
        );
    }

    //-------------------------------Enter the calling contact number------------------------
    public void enterPinPukCallingContactNumber(
            String contactNumber) {

        LoggerUtils.info(
                "Entering PIN/PUK calling contact number"
        );

        if (contactNumber == null
                || !contactNumber.matches("\\d{10}")) {

            throw new IllegalArgumentException(
                    "Calling contact number must contain "
                            + "exactly 10 digits"
            );
        }

        WebElement contactInput =
                Wait.waitForVisibility(
                        pinPukCallingContactNumber
                );

        contactInput.click();

        contactInput.sendKeys(
                Keys.chord(Keys.CONTROL, "a")
        );

        contactInput.sendKeys(
                Keys.BACK_SPACE
        );

        contactInput.sendKeys(
                contactNumber
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        wait.until(driver -> {
            String currentValue =
                    driver.findElement(
                            pinPukCallingContactNumber
                    )
                    .getAttribute("value");

            return contactNumber.equals(currentValue)
                    ? true
                    : null;
        });

        LoggerUtils.info(
                "PIN/PUK calling contact number "
                        + "entered successfully"
        );
    }
    //------------------------Validate that Submit is enabled--------------------------
    public boolean isPinPukEnquirySubmitEnabled() {
        try {
            LoggerUtils.info(
                    "Waiting for PIN/PUK Enquiry Submit "
                            + "button to become enabled"
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(15)
            );

            WebElement submitButton =
                    wait.until(driver -> {
                        List<WebElement> buttons =
                                driver.findElements(
                                        pinPukEnquirySubmitButton
                                );

                        if (buttons.isEmpty()) {
                            return null;
                        }

                        WebElement button =
                                buttons.get(0);

                        String disabled =
                                button.getAttribute(
                                        "disabled"
                                );

                        String ariaDisabled =
                                button.getAttribute(
                                        "aria-disabled"
                                );

                        boolean enabled =
                                button.isDisplayed()
                                        && button.isEnabled()
                                        && disabled == null
                                        && !"true".equalsIgnoreCase(
                                                ariaDisabled
                                        );

                        return enabled
                                ? button
                                : null;
                    });

            LoggerUtils.info(
                    "PIN/PUK Enquiry Submit button is enabled"
            );

            return submitButton != null;

        } catch (Exception e) {
            LoggerUtils.error(
                    "PIN/PUK Enquiry Submit button "
                            + "did not become enabled: "
                            + e.getMessage()
            );

            return false;
        }
    }
    //---------------------------Submit the Enquiry SR-------------------------
    public void submitPinPukEnquirySr() {
        LoggerUtils.info(
                "Submitting PIN/PUK Enquiry SR"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement submitButton =
                wait.until(
                        ExpectedConditions
                                .elementToBeClickable(
                                        pinPukEnquirySubmitButton
                                )
                );

        scrollToElement(submitButton);

        try {
            submitButton.click();

        } catch (Exception clickError) {
            LoggerUtils.info(
                    "Normal PIN/PUK Enquiry Submit click failed. "
                            + "Trying JavaScript click."
            );

            submitButton = wait.until(
                    ExpectedConditions
                            .elementToBeClickable(
                                    pinPukEnquirySubmitButton
                            )
            );

            ((JavascriptExecutor) DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            submitButton
                    );
        }

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        pinPukEnquirySuccessPopup
                )
        );

        LoggerUtils.info(
                "PIN/PUK Enquiry success popup displayed"
        );
    }

    //--------------------------------Capture and validate the generated SR number--------------------
    public boolean isPinPukEnquirySrSubmitted() {
        try {
            LoggerUtils.info(
                    "Validating PIN/PUK Enquiry SR submission"
            );

            WebElement successPopup =
                    Wait.waitForVisibility(
                            pinPukEnquirySuccessPopup
                    );

            WebElement srNumberElement =
                    Wait.waitForVisibility(
                            pinPukEnquirySrNumber
                    );

            String srNumberText =
                    srNumberElement.getText()
                            .trim()
                            .replaceAll("\\s+", " ");

            createdSrNumber =
                    extractSrNumber(
                            srNumberText
                    );

            boolean submissionMessageDisplayed =
                    successPopup.isDisplayed();

            boolean srNumberCaptured =
                    createdSrNumber != null
                            && !createdSrNumber.isBlank();

            LoggerUtils.info(
                    "PIN/PUK Enquiry SR submission validation"
                            + " | Success popup displayed: "
                            + submissionMessageDisplayed
                            + " | SR number captured: "
                            + srNumberCaptured
            );

            return submissionMessageDisplayed
                    && srNumberCaptured;

        } catch (Exception e) {
            LoggerUtils.error(
                    "PIN/PUK Enquiry SR submission validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }

    //------------------------Close the success popup--------------------------------
    public void closePinPukEnquirySuccessPopup() {

        LoggerUtils.info(
                "Closing PIN/PUK Enquiry SR success popup"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        WebElement okButton =
                wait.until(
                        ExpectedConditions
                                .elementToBeClickable(
                                        pinPukEnquirySuccessOkButton
                                )
                );

        try {
            okButton.click();

        } catch (Exception clickError) {

            okButton = wait.until(
                    ExpectedConditions
                            .elementToBeClickable(
                                    pinPukEnquirySuccessOkButton
                            )
            );

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            okButton
                    );
        }

        wait.until(
                ExpectedConditions
                        .invisibilityOfElementLocated(
                                pinPukEnquirySuccessPopup
                        )
        );

        LoggerUtils.info(
                "PIN/PUK Enquiry SR success popup closed"
        );
    }


}

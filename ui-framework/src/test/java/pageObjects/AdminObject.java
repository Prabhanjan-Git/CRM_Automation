package pageObjects;

import java.util.EnumMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import core.Action;
import core.LoggerUtils;
import core.Wait;
import utils.Constants;
import utils.Constants.NavActionType;
import utils.Utils;

public class AdminObject {

    // =====================================================
    // ENUMS
    // =====================================================

    public enum Menu {
        BULK,
        NOTIFICATION,
        GENERAL,
        SR_CONFIGURATION,
        EMPOWERMENT_MATRIX,
        LEAD,
        ONBOARD_FIELD_ENGINEER,
        ALERT_MESSAGE,
        SCROLLER_MESSAGE,
        QUEUE_CONFIGURATION,
        HOLIDAY_CONFIGURATION,
        CONSENT_CONFIGURATION,
        WORKFLOW,
        ORDER_MANAGEMENT
    }

    public enum SubMenu {
        BULK_LEAD_GENERATION,
        BULK_ORDER_CREATION,
        BULK_SR_CREATION,
        BULK_USER_CREATION,
        SPECIFIC_BULK_MSISDN_CONFIGURATION,
        EXCLUDE_MSISDN_BULK_CONFIGURATION,
        BULK_ROLE_CREATION,

        CREATE_LEAD,

        ALERT_MESSAGE_CONFIGURATION,
        ALERT_MESSAGE_CHECKER,

        EMPOWERMENT_MATRIX_CONFIGURATION,

        SCROLLER_MESSAGE_CONFIGURATION,
        SCROLLER_MAKER_VIEW,
        SCROLLER_CHECKER_VIEW,
        SCROLLER_VIEW,

        CONSENT_CONFIGURATION,
        
        NOTIFICATION_CONFIGURATION,
        NOTIFICATION_MAKER_VIEW,
        NOTIFICATION_CHECKER_VIEW,
        NOTIFICATION_HISTORY
    }

    // =====================================================
    // MENU LOCATORS
    // =====================================================

    private static final Map<Menu, By> MENU_LOCATORS =
            new EnumMap<>(Menu.class);

    static {

        MENU_LOCATORS.put(Menu.BULK,
                By.xpath("//div[@class='category-title']//span[normalize-space()='Bulk']"));

        MENU_LOCATORS.put(Menu.NOTIFICATION,
                By.xpath("//div[@class='category-title']//span[normalize-space()='Notification']"));

        MENU_LOCATORS.put(Menu.GENERAL,
                By.xpath("//div[@class='category-title']//span[contains(text(),'General')]"));

        MENU_LOCATORS.put(Menu.SR_CONFIGURATION,
                By.xpath("//div[@class='category-title']//span[normalize-space()='SR Configuration']"));

        MENU_LOCATORS.put(Menu.EMPOWERMENT_MATRIX,
                By.xpath("//div[@class='category-title']//span[normalize-space()='Empowerment Matrix']"));

        MENU_LOCATORS.put(Menu.LEAD,
                By.xpath("//div[@class='category-title']//span[normalize-space()='Lead']"));

        MENU_LOCATORS.put(Menu.ONBOARD_FIELD_ENGINEER,
                By.xpath("//div[@class='category-title']//span[normalize-space()='Onboard Field Engineer']"));

        MENU_LOCATORS.put(Menu.ALERT_MESSAGE,
                By.xpath("//div[@class='category-title']//span[normalize-space()='Alert Message']"));

        MENU_LOCATORS.put(Menu.SCROLLER_MESSAGE,
                By.xpath("//div[@class='category-title']//span[contains(text(),'Scroller Message')]"));

        MENU_LOCATORS.put(Menu.QUEUE_CONFIGURATION,
                By.xpath("//div[@class='category-title']//span[contains(text(),'Queue Configuration')]"));

        MENU_LOCATORS.put(Menu.HOLIDAY_CONFIGURATION,
                By.xpath("//div[@class='category-title']//span[contains(text(),'Holiday Configuration')]"));

        MENU_LOCATORS.put(Menu.CONSENT_CONFIGURATION,
                By.xpath("//div[@class='category-title']//span[contains(text(),'Consent Configuration')]"));

        MENU_LOCATORS.put(Menu.WORKFLOW,
                By.xpath("//div[@class='category-title']//span[contains(text(),'Workflow')]"));

        MENU_LOCATORS.put(Menu.ORDER_MANAGEMENT,
                By.xpath("//div[@class='category-title']//span[contains(text(),'OM')]"));
    }

    // =====================================================
    // SUB MENU LOCATORS
    // =====================================================

    private static final Map<SubMenu, By> SUBMENU_LOCATORS =
            new EnumMap<>(SubMenu.class);

    static {

        SUBMENU_LOCATORS.put(SubMenu.BULK_LEAD_GENERATION,
                By.xpath("//span[normalize-space()='Bulk Lead Generation']"));

        SUBMENU_LOCATORS.put(SubMenu.BULK_ORDER_CREATION,
                By.xpath("//span[normalize-space()='Bulk Order Creation']"));

        SUBMENU_LOCATORS.put(SubMenu.BULK_SR_CREATION,
                By.xpath("//div[contains(@class,'category-tab')][.//span[normalize-space()='Bulk SR Creation']]"));

        SUBMENU_LOCATORS.put(SubMenu.BULK_USER_CREATION,
                By.xpath("//div[contains(@class,'category-tab')][.//span[normalize-space()='Bulk User Creation']]"));

        SUBMENU_LOCATORS.put(SubMenu.SPECIFIC_BULK_MSISDN_CONFIGURATION,
                By.xpath("//div[contains(@class,'category-tab')][.//span[normalize-space()='Specific Bulk MSISDN Configuration']]"));

        SUBMENU_LOCATORS.put(SubMenu.EXCLUDE_MSISDN_BULK_CONFIGURATION,
                By.xpath("//div[contains(@class,'category-tab')][.//span[normalize-space()='Exclude MSISDN Bulk Configuration']]"));

        SUBMENU_LOCATORS.put(SubMenu.BULK_ROLE_CREATION,
                By.xpath("//div[contains(@class,'category-tab')][.//span[normalize-space()='Bulk Role Creation']]"));

        SUBMENU_LOCATORS.put(SubMenu.CREATE_LEAD,
                By.xpath("//span[normalize-space()='Create Lead']"));

        SUBMENU_LOCATORS.put(SubMenu.ALERT_MESSAGE_CONFIGURATION,
                By.xpath("//span[normalize-space()='Alert Message Configuration']"));

        SUBMENU_LOCATORS.put(SubMenu.ALERT_MESSAGE_CHECKER,
                By.xpath("//span[normalize-space()='Alert Message Maker View']"));

        SUBMENU_LOCATORS.put(SubMenu.EMPOWERMENT_MATRIX_CONFIGURATION,
                By.xpath("//span[normalize-space()='Empowerment Matrix Configuration']"));

        SUBMENU_LOCATORS.put(SubMenu.SCROLLER_MESSAGE_CONFIGURATION,
                By.xpath("//span[normalize-space()='Scroller Message Configuration']"));

        SUBMENU_LOCATORS.put(SubMenu.SCROLLER_MAKER_VIEW,
                By.xpath("//span[normalize-space()='Scroller Maker View']"));

        SUBMENU_LOCATORS.put(SubMenu.SCROLLER_CHECKER_VIEW,
                By.xpath("//span[normalize-space()='Scroller Checker View']"));

        SUBMENU_LOCATORS.put(SubMenu.SCROLLER_VIEW,
                By.xpath("//span[normalize-space()='Scroller View']"));

        SUBMENU_LOCATORS.put(SubMenu.CONSENT_CONFIGURATION,
                By.xpath("//div[contains(@class,'category-tab')][.//span[normalize-space()='Consent Configuration']]"));
        
        SUBMENU_LOCATORS.put(SubMenu.NOTIFICATION_CONFIGURATION,
                By.xpath("//span[normalize-space()='Notification Configuration']"));
        
        SUBMENU_LOCATORS.put(SubMenu.NOTIFICATION_CHECKER_VIEW,
                By.xpath("//span[normalize-space()='Notification Checker View']"));
        
        SUBMENU_LOCATORS.put(SubMenu.NOTIFICATION_MAKER_VIEW,
                By.xpath("//span[normalize-space()='Notification Maker View']"));
        
        SUBMENU_LOCATORS.put(SubMenu.NOTIFICATION_HISTORY,
                By.xpath("//div[contains(@class,'category-tab')][.//span[normalize-space()='Notification History']]"));
    }

    // =====================================================
    // COMMON LOCATORS
    // =====================================================

    private final By uploadCard =
            By.xpath("//div[contains(@class,'blg-upload-card')]");

    private final By uploadButton =
            By.xpath("//button[normalize-space()='Upload' and not(@disabled)]");

    private final By browseLabel =
            By.xpath("//label[@for='fileUpload' and normalize-space()='Browse']");

    public final By fileUploadInput =
            By.xpath("//input[@id='fileUpload']");

    private final By backButton =
            By.xpath("//button[contains(text(),'← Back')]");

    private final By okButton =
            By.xpath("//button[normalize-space()='OK']");

    private final By saveButton =
            By.xpath("//button[text()='Save']");

    private final By searchBar =
            By.xpath("//div[contains(@class,'card-header')]"
                    + "[.//h6[normalize-space()='Scorller Message View']]"
                    + "//input[@placeholder='Search...']");

    // =====================================================
    // GENERIC ACTIONS
    // =====================================================

    public void clickMenu(Menu menu) {

        By locator = MENU_LOCATORS.get(menu);

        if (locator == null) {
            throw new RuntimeException("No menu locator configured for: " + menu);
        }

        Action.click(locator, menu.name());
    }

    public void clickSubMenu(SubMenu subMenu) {

        By locator = SUBMENU_LOCATORS.get(subMenu);

        if (locator == null) {
            throw new RuntimeException("No submenu locator configured for: " + subMenu);
        }

        Action.click(locator, subMenu.name());
    }

    public void navigate(Menu menu, SubMenu subMenu) {
        clickMenu(menu);
        clickSubMenu(subMenu);
    }

    public boolean isMenuVisible(Menu menu) {

        By locator = MENU_LOCATORS.get(menu);

        return locator != null
                && Wait.waitForVisibility(locator).isDisplayed();
    }

    public boolean areAllMenuItemsVisible() {

        for (Menu menu : Menu.values()) {

            if (!isMenuVisible(menu)) {

                LoggerUtils.error(
                        "Menu not visible : " + menu);

                return false;
            }
        }

        return true;
    }

    // =====================================================
    // UPLOAD ACTIONS
    // =====================================================

    public boolean isUploadFileMenuVisible() {

        return Wait.waitForVisibility(uploadCard).isDisplayed()
                && Wait.waitForVisibility(browseLabel).isDisplayed();
    }

    public boolean isFileReadyToSubmit() {

        return Wait.waitForClickability(uploadButton)
                .isEnabled();
    }

    // =====================================================
    // COMMON BUTTONS
    // =====================================================

    public void clickBackButton() {
        Action.click(backButton, "Back Button");
    }

    public void clickOkButton() {
        Action.click(okButton, "OK Button");
    }

    public void clickSaveButton() {
        Action.click(saveButton, "Save Button");
    }

    // =====================================================
    // SEARCH
    // =====================================================

    public void search(String key) {

        LoggerUtils.info("Searching value: " + key);

        WebElement input =
                Wait.waitForVisibility(searchBar);

        input.clear();
        input.sendKeys(key);
    }

    // =====================================================
    // SHORTCUT METHODS
    // =====================================================

    public void navigateToCreateLead() {
    	Utils.navAction(NavActionType.NAVIGATION, "Lead");
    }

    public void navigateToAlertMessageConfiguration() {

        navigate(
                Menu.ALERT_MESSAGE,
                SubMenu.ALERT_MESSAGE_CONFIGURATION);
    }

    public void navigateToAlertMessageChecker() {

        navigate(
                Menu.ALERT_MESSAGE,
                SubMenu.ALERT_MESSAGE_CHECKER);
    }

    public void navigateToEmpowermentMatrix() {

        navigate(
                Menu.EMPOWERMENT_MATRIX,
                SubMenu.EMPOWERMENT_MATRIX_CONFIGURATION);
    }

    public void navigateToScrollerConfiguration() {

        navigate(
                Menu.SCROLLER_MESSAGE,
                SubMenu.SCROLLER_MESSAGE_CONFIGURATION);
    }

    public void navigateToScrollerMakerView() {

        navigate(
                Menu.SCROLLER_MESSAGE,
                SubMenu.SCROLLER_MAKER_VIEW);
    }

    public void navigateToScrollerCheckerView() {

        navigate(
                Menu.SCROLLER_MESSAGE,
                SubMenu.SCROLLER_CHECKER_VIEW);
    }

    public void navigateToScrollerView() {

        navigate(
                Menu.SCROLLER_MESSAGE,
                SubMenu.SCROLLER_VIEW);
    }

    public void navigateToConsentConfiguration() {

        navigate(
                Menu.SR_CONFIGURATION,
                SubMenu.CONSENT_CONFIGURATION);
    }

    public void clickOnAdmin() {

        Utils.navAction(
                Constants.NavActionType.NAVIGATION,
                "Admin");
    }

    public void clickOMModule() {

        clickMenu(Menu.ORDER_MANAGEMENT);
    }
    
    
    /*
     * =========================================================================================================
     * 				Notification
     * ========================================================================================================
     */
    public void navigateToNotificationConfg() {
    	
    	navigate(
    			Menu.NOTIFICATION, 
    			SubMenu.NOTIFICATION_CONFIGURATION);
    }
    
    
    public void navigateToNotificationMakerView() {
    	
    	navigate(
    			Menu.NOTIFICATION, 
    			SubMenu.NOTIFICATION_MAKER_VIEW);
    }
    
    
 public void navigateToNotificationCheckerView() {
    	
    	navigate(
    			Menu.NOTIFICATION, 
    			SubMenu.NOTIFICATION_CHECKER_VIEW);
    }
    
}

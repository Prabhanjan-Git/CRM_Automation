package pageObjects.agentonboarding;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import base.DriverFactory;
import core.LoggerUtils;
import core.Wait;
import utils.ConfigReader;
import utils.ProfileMenuUtils;

public class ProfilePage {

    /*
     * ===============================================================================================
     * LOCATORS
     * ===============================================================================================
     */

    private By userName =
            By.cssSelector(".usr-name");

    private By userRole =
            By.cssSelector(".usr-role");

    private By userEmail =
            By.cssSelector(".usr-email");

    private By circleInfo =
            By.xpath("//span[normalize-space()='Sub Media']/parent::span/following-sibling::span");

    private By assignedRoles =
            By.cssSelector(".menu-sub-item");

    private By sessionSince =
            By.xpath("//span[normalize-space()='Session Since']/parent::span/following-sibling::span");

    private By activeTime =
            By.xpath("//span[normalize-space()='Active Time']/parent::span/following-sibling::span");

    private By unauthorizedMsg =
            By.xpath("//*[contains(text(),'not authorized')]");

    /*
     * ===============================================================================================
     * VARIABLES
     * ===============================================================================================
     */

    private String storedName;
    private String storedRole;
    private String storedEmail;

    /*
     * ===============================================================================================
     * PROFILE VALIDATIONS
     * ===============================================================================================
     */

    public void verifyUserNameDisplayed() {

        LoggerUtils.info("===== Verifying User Name =====");

        String actualUserName =
                Wait.waitForVisibility(userName)
                        .getText()
                        .trim();

        LoggerUtils.info("Captured User Name : " + actualUserName);

        Assert.assertFalse(
                actualUserName.isEmpty(),
                "User Name is not displayed");

        LoggerUtils.info("User Name validation successful");
    }

    public void verifyUserRoleDisplayed() {

        LoggerUtils.info("===== Verifying User Role =====");

        String actualRole =
                Wait.waitForVisibility(userRole)
                        .getText()
                        .trim();

        LoggerUtils.info("Captured User Role : " + actualRole);

        Assert.assertFalse(
                actualRole.isEmpty(),
                "User Role is not displayed");

        LoggerUtils.info("User Role validation successful");
    }

    public void verifyUserEmailDisplayed() {

        LoggerUtils.info("===== Verifying User Email =====");

        String actualEmail =
                Wait.waitForVisibility(userEmail)
                        .getText()
                        .trim();

        LoggerUtils.info("Captured User Email : " + actualEmail);

        Assert.assertFalse(
                actualEmail.isEmpty(),
                "User Email is not displayed");

        LoggerUtils.info("User Email validation successful");
    }

    public void verifyCircleDisplayed() {

        LoggerUtils.info("===== Verifying Circle Information =====");

        String circle =
                Wait.waitForVisibility(circleInfo)
                        .getText()
                        .trim();

        LoggerUtils.info("Circle Information : " + circle);

        Assert.assertFalse(
                circle.isBlank(),
                "Circle information not displayed");

        LoggerUtils.info("Circle Information validation successful");
    }

    public void verifyAssignedRolesDisplayed() {

        LoggerUtils.info("===== Verifying Assigned Roles =====");

        List<WebElement> roles =
                DriverFactory.getDriver()
                        .findElements(assignedRoles);

        LoggerUtils.info("Total Roles Found : " + roles.size());

        for (WebElement role : roles) {

            LoggerUtils.info(
                    "Role : " +
                            role.getText().trim());
        }

        Assert.assertTrue(
                roles.size() > 0,
                "Roles are not displayed");

        LoggerUtils.info("Assigned Roles validation successful");
    }

    public void verifySessionSinceDisplayed() {

        LoggerUtils.info("===== Verifying Session Since =====");

        String sessionInfo =
                Wait.waitForVisibility(sessionSince)
                        .getText()
                        .trim();

        LoggerUtils.info(
                "Session Since : " + sessionInfo);

        Assert.assertFalse(
                sessionInfo.isBlank(),
                "Session Since information not displayed");

        LoggerUtils.info("Session Since validation successful");
    }

    public void verifyActiveTimeDisplayed() {

        LoggerUtils.info("===== Verifying Active Time =====");

        String activeTimeText =
                Wait.waitForVisibility(activeTime)
                        .getText()
                        .trim();

        LoggerUtils.info(
                "Active Time : " + activeTimeText);

        Assert.assertFalse(
                activeTimeText.isBlank(),
                "Active Time not displayed");

        LoggerUtils.info("Active Time validation successful");
    }

    /*
     * ===============================================================================================
     * STORE PROFILE DETAILS
     * ===============================================================================================
     */

    public void storeProfileDetails() {

        LoggerUtils.info(
                "===== Capturing Profile Information =====");

        storedName =
                DriverFactory.getDriver()
                        .findElement(userName)
                        .getText()
                        .trim();

        storedRole =
                DriverFactory.getDriver()
                        .findElement(userRole)
                        .getText()
                        .trim();

        storedEmail =
                DriverFactory.getDriver()
                        .findElement(userEmail)
                        .getText()
                        .trim();

        LoggerUtils.info(
                "Stored Name  : " + storedName);

        LoggerUtils.info(
                "Stored Role  : " + storedRole);

        LoggerUtils.info(
                "Stored Email : " + storedEmail);
    }

    /*
     * ===============================================================================================
     * VERIFY PROFILE PERSISTENCE
     * ===============================================================================================
     */

    public void verifyProfileDetailsPersisted() {

        LoggerUtils.info(
                "===== Verifying Profile Persistence =====");

        String currentName =
                DriverFactory.getDriver()
                        .findElement(userName)
                        .getText()
                        .trim();

        String currentRole =
                DriverFactory.getDriver()
                        .findElement(userRole)
                        .getText()
                        .trim();

        String currentEmail =
                DriverFactory.getDriver()
                        .findElement(userEmail)
                        .getText()
                        .trim();

        LoggerUtils.info(
                "Expected Name : " + storedName);

        LoggerUtils.info(
                "Actual Name   : " + currentName);

        LoggerUtils.info(
                "Expected Role : " + storedRole);

        LoggerUtils.info(
                "Actual Role   : " + currentRole);

        LoggerUtils.info(
                "Expected Email : " + storedEmail);

        LoggerUtils.info(
                "Actual Email   : " + currentEmail);

        Assert.assertEquals(
                currentName,
                storedName,
                "User Name mismatch");

        Assert.assertEquals(
                currentRole,
                storedRole,
                "Role mismatch");

        Assert.assertEquals(
                currentEmail,
                storedEmail,
                "Email mismatch");

        LoggerUtils.info(
                "Profile persistence validation successful");
    }

    /*
     * ===============================================================================================
     * PAGE REFRESH
     * ===============================================================================================
     */



    public void verifyProfileLoaded() {

        LoggerUtils.info(
                "Verifying Profile Page after refresh");

        ProfileMenuUtils.openProfileMenu();

        Assert.assertTrue(
                Wait.waitForVisibility(userName)
                        .isDisplayed(),
                "Profile page is not loaded");

        LoggerUtils.info(
                "Profile Page loaded successfully");
    }

    /*
     * ===============================================================================================
     * PROFILE URL AUTHORIZATION
     * ===============================================================================================
     */

    public void accessAnotherUserProfile() {

        String profileUrl =
                ConfigReader.get("url")
                        + "/profile/testuser";

        LoggerUtils.info(
                "Accessing another user profile");

        LoggerUtils.info(
                "Target URL : " + profileUrl);

        DriverFactory.getDriver()
                .navigate()
                .to(profileUrl);
    }

    public void verifyUnauthorizedAccess() {

        LoggerUtils.info(
                "Verifying Unauthorized Access Message");

        String actualMessage =
                Wait.waitForVisibility(unauthorizedMsg)
                        .getText()
                        .trim();

        LoggerUtils.info(
                "Unauthorized Message : "
                        + actualMessage);

        Assert.assertTrue(
                actualMessage.toLowerCase()
                        .contains("not authorized"),
                "Unauthorized message not displayed");

        LoggerUtils.info(
                "Unauthorized access validation successful");
    }

    /*
     * ===============================================================================================
     * GENERIC PROFILE VALUE FETCHER
     * ===============================================================================================
     */

    public String getProfileValue(
            String label) {

        LoggerUtils.info(
                "Fetching Profile Value for : "
                        + label);

        By locator =
                By.xpath(
                        "//span[contains(@class,'menu-left-label') and normalize-space()='"
                                + label
                                + "']/ancestor::div[contains(@class,'profile-detail-item')]//span[contains(@class,'profile-detail-value')]");

        String value =
                Wait.waitForVisibility(locator)
                        .getText()
                        .trim();

        LoggerUtils.info(
                label + " : " + value);

        return value;
    }
    
    public void verifyProfileMenuAccessible() {

        LoggerUtils.info(
                "Verifying Profile Menu Accessibility");

        ProfileMenuUtils.openProfileMenu();

        Assert.assertTrue(
                Wait.waitForVisibility(
                        By.cssSelector(".usr-profile"))
                        .isDisplayed(),
                "Profile Menu is not accessible");

        LoggerUtils.info(
                "Profile Menu is accessible");
    }
    
    public void accessInvalidProfileUrl() {

        String url =
                ConfigReader.get("url")
                        + "/profile/testuser";

        LoggerUtils.info(
                "Accessing invalid profile URL : "
                        + url);

        DriverFactory.getDriver()
                .navigate()
                .to(url);
    }
    
    
    public void verify404ErrorDisplayed() {

        String pageSource =
                DriverFactory.getDriver()
                        .getPageSource();

        LoggerUtils.info(
                "Validating 404 response");

        Assert.assertTrue(
                pageSource.contains("404"),
                "404 status not found");

        Assert.assertTrue(
                pageSource.contains("The requested resource could not be found"),
                "Expected error message not found");

        LoggerUtils.info(
                "404 validation completed successfully");
    }
}

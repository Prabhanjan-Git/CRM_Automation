package utils;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.DriverFactory;
import core.Wait;

public class ProfileMenuUtils {

    private ProfileMenuUtils() {}

    private static final By PROFILE_ICON =
            By.cssSelector(".user-menu-toggle");

    private static final By USER_MENU =
            By.cssSelector(".user-menu");

    /**
     * Opens Profile Menu
     */
    public static void openProfileMenu() {

        if (!isMenuOpened()) {
            Wait.waitForClickability(PROFILE_ICON).click();
            Wait.waitForVisibility(USER_MENU);
        }
    }

    /**
     * Select Main Menu Option
     *
     * Examples:
     * Update KBA
     * Change Password
     * Switch Position
     * Switch Division
     * Log Out
     */
    public static void selectOption(String option) {

        openProfileMenu();

        By optionLocator = By.xpath(
                "//button[contains(@class,'menu-item')" +
                " and normalize-space(.)='" + option + "']");

        Wait.waitForClickability(optionLocator).click();
    }

    /**
     * Select Sub Menu Option
     *
     * Examples:
     * Store Agent
     * Store Manager
     * UPE Retail Mini Store In-charge
     */
    public static void selectSubOption(String parent,
                                       String child) {

        openProfileMenu();

        By parentLocator = By.xpath(
                "//button[contains(@class,'menu-item')]" +
                "//span[contains(@class,'menu-left-label')" +
                " and normalize-space()='" + parent + "']");

        Wait.waitForClickability(parentLocator).click();

        By childLocator = By.xpath(
                "//button[contains(@class,'menu-sub-item')" +
                " and normalize-space()='" + child + "']");

        Wait.waitForClickability(childLocator).click();
    }

    private static boolean isMenuOpened() {

        try {

            WebElement menu =
                    DriverFactory.getDriver()
                            .findElement(USER_MENU);

            return menu.isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }
}

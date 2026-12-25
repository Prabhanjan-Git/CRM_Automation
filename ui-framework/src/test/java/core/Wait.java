package core;

import base.DriverFactory;
import core.exceptions.GlobalErrorHandler;
import utils.Constants;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Wait {

    private Wait() {}

    private static WebDriverWait getWait() {
        return new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(Constants.DEFAULT_TIMEOUT)
        );
    }

    /*
     * Wait For Visibility
     */

    public static WebElement waitForVisibility(By locator) {

        try {

            LoggerUtils.info("Waiting for visibility: " + locator);

            return getWait().until(
                    ExpectedConditions
                            .visibilityOfElementLocated(locator)
            );

        } catch (Exception e) {

            GlobalErrorHandler.handleUIError(
                    "Wait For Visibility",
                    locator.toString(),
                    e);

            return null;
        }
    }
    
    public static WebElement waitForVisibility(By locator, int timeoutInSeconds) {

        try {

            LoggerUtils.info(
                    "Waiting for visibility for "
                            + timeoutInSeconds
                            + " seconds: "
                            + locator
            );

            WebDriverWait customWait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(timeoutInSeconds)
            );

            return customWait.until(
                    ExpectedConditions.visibilityOfElementLocated(locator)
            );

        } catch (Exception e) {

            LoggerUtils.info(
                    "Element was not visible within "
                            + timeoutInSeconds
                            + " seconds: "
                            + locator
            );

            return null;
        }
    }

    /*
     * Wait For Invisibility
     */

    public static boolean waitForInVisibility(By locator) {

        try {

            LoggerUtils.info("Waiting for invisibility: " + locator);

            return getWait().until(
                    ExpectedConditions
                            .invisibilityOfElementLocated(locator)
            );

        } catch (Exception e) {

            GlobalErrorHandler.handleUIError(
                    "Wait For Invisibility",
                    locator.toString(),
                    e);

            return false;
        }
    }

    /*
     * Is Element Present
     */

    public static boolean isElementPresent(By locator) {

        try {

            return !DriverFactory
                    .getDriver()
                    .findElements(locator)
                    .isEmpty();

        } catch (Exception e) {

            LoggerUtils.error(
                    "Unable to verify element presence: "
                            + locator);

            return false;
        }
    }

    /*
     * Wait For Clickability
     */

    public static WebElement waitForClickability(By locator) {

        try {

            LoggerUtils.info("Waiting for clickability: " + locator);

            return getWait().until(
                    ExpectedConditions
                            .elementToBeClickable(locator)
            );

        } catch (Exception e) {

            GlobalErrorHandler.handleUIError(
                    "Wait For Clickability",
                    locator.toString(),
                    e);

            throw new IllegalStateException("Unreachable");
        }
    }

    /*
     * Wait For Presence
     */

    public static WebElement waitForPresence(By locator) {

        try {

            LoggerUtils.info("Waiting for presence: " + locator);

            return getWait().until(
                    ExpectedConditions
                            .presenceOfElementLocated(locator)
            );

        } catch (Exception e) {

            GlobalErrorHandler.handleUIError(
                    "Wait For Presence",
                    locator.toString(),
                    e);

            return null;
        }
    }

    /*
     * Wait For Visibility Of List
     */

    public static List<WebElement> waitForVisibilityOfList(By locator) {

        try {

            LoggerUtils.info(
                    "Waiting for list visibility: "
                            + locator);

            return getWait().until(
                    ExpectedConditions
                            .visibilityOfAllElementsLocatedBy(locator)
            );

        } catch (Exception e) {

            GlobalErrorHandler.handleUIError(
                    "Wait For List Visibility",
                    locator.toString(),
                    e);

            return null;
        }
    }

    /*
     * Wait For Minimum Elements
     */

    public static List<WebElement> waitForMinimumElements(
            By locator,
            int expectedCount) {

        try {

            LoggerUtils.info(
                    "Waiting for minimum "
                            + expectedCount
                            + " elements");

            getWait().until(driver ->
                    driver.findElements(locator).size() >= expectedCount);

            return DriverFactory
                    .getDriver()
                    .findElements(locator);

        } catch (Exception e) {

            GlobalErrorHandler.handleUIError(
                    "Wait For Minimum Elements [" + expectedCount + "]",
                    locator.toString(),
                    e);

            return null;
        }
    }

	public static void hardWait(int time) {
		try {
			Thread.sleep(time);
			LoggerUtils.info("Waiting for " + time);
		} catch (Exception e) {
			LoggerUtils.error("Failed to block");
		}
		
	}
}

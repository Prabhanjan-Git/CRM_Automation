package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import core.Action;
import core.LoggerUtils;
import core.Wait;

import java.util.List;

public class BasePage {

    /*
     * ==========================================================================================================
     *                                         CLICK ACTIONS
     * ==========================================================================================================
     */

    protected void click(By locator, String name) {
            Action.click(locator, name);
    }


    /*
     * ==========================================================================================================
     *                                         TEXT ACTIONS
     * ==========================================================================================================
     */

    protected String getText(By locator, String elementName) {
        try {
            String text = Wait.waitForVisibility(locator).getText().trim();
            LoggerUtils.info("Fetched [" + elementName + "] : " + text);
            return text;
            
        } catch (Exception e) {
            LoggerUtils.error("Failed to get text from: " + elementName);
            return null;
        }
    }
    
    protected String getValue(By locator, String elementName) {
        try {
            String value = Wait.waitForVisibility(locator)
                               .getAttribute("value")
                               .trim();

            LoggerUtils.info("Fetched [" + elementName + "] : " + value);
            return value;

        } catch (Exception e) {
            LoggerUtils.error("Failed to get value from: " + elementName);
            return null;
        }
    }

    protected void enterText(By locator, String value, String elementName) {
        Action.sendKey(value, locator, elementName);
    }
    
    public void clear(By locator) {

        Action.clear(locator);
    }
    
    
    protected void enterKey(By locator, String value, String elementName) {
        Action.enterKey(value, locator, elementName);
    }


    /*
     * ==========================================================================================================
     *                                         WAIT HELPERS
     * ==========================================================================================================
     */

    protected void waitForVisible(By locator) {
        Wait.waitForVisibility(locator);
    }

    protected void waitForClickable(By locator) {
        Wait.waitForClickability(locator);
    }

    protected boolean waitForInvisible(By locator) {
        return Wait.waitForInVisibility(locator);
    }


    /*
     * ==========================================================================================================
     *                                         ELEMENT VALIDATION
     * ==========================================================================================================
     */

    protected boolean isPresent(By locator) {
        return Wait.isElementPresent(locator); // fixing your util logic
    }

    protected boolean isVisibleSafe(By locator) {
        try {
            return Wait.waitForVisibility(locator).isDisplayed();
        } catch (Exception e) {
            LoggerUtils.warn("Element not visible: " + locator);
            return false;
        }
    }

    protected boolean isClickableSafe(By locator) {
        try {
            return Wait.waitForClickability(locator).isDisplayed();
        } catch (Exception e) {
            LoggerUtils.warn("Element not clickable: " + locator);
            return false;
        }
    }


    /*
     * ==========================================================================================================
     *                                         LIST HANDLING
     * ==========================================================================================================
     */

    protected List<WebElement> getElements(By locator, String name) {
        try {
            LoggerUtils.info("Fetching elements list: " + name);
            return Wait.waitForVisibilityOfList(locator);
        } catch (Exception e) {
            LoggerUtils.warn("Elements not found: " + name);
            return null;
        }
    }

    protected int getElementCount(By locator) {
        try {
            return Wait.waitForVisibilityOfList(locator).size();
        } catch (Exception e) {
            return 0;
        }
    }


    /*
     * ==========================================================================================================
     *                                         ADVANCED UTILITIES
     * ==========================================================================================================
     */

    protected void clickIfPresent(By locator, String name) {
        if (isVisibleSafe(locator)) {
            click(locator, name);
        } else {
            LoggerUtils.warn("Skipping click, element not present: " + name);
        }
    }

    protected String getTextIfPresent(By locator, String name) {
        return isVisibleSafe(locator) ? getText(locator, name) : null;
    }

    protected void waitForMinimumElements(By locator, int count) {
        Wait.waitForMinimumElements(locator, count);
    }
}

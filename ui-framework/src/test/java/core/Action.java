package core;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import base.DriverFactory;
import core.exceptions.GlobalErrorHandler;
import core.exceptions.UIException;
import utils.Constants;

public class Action {

	/*
	 * =============================================================================
	 * ============= Select Radio Button
	 * =============================================================================
	 * =============
	 */
	/**
	 * Selects a radio button using its name and value attributes.
	 *
	 * Example: selectRadioButton("enable", "true"); selectRadioButton("enable",
	 * "false");
	 *
	 * @param radioName  value of the radio button's name attribute
	 * @param radioValue value of the radio button's value attribute
	 */
	public static void selectRadioByValue(String radioName, String radioValue) {

		try {

			By locator = By.xpath("//input[@type='radio' and @value='" + radioValue + "']");

			WebElement radio = Wait.waitForVisibility(locator);

			LoggerUtils.info("Selecting radio button [" + radioValue + "] for group [" + radioName + "]");
			if (!radio.isSelected()) {
				radio.click();
			}

		} catch (Exception e) {

			GlobalErrorHandler.handleUIError("Select Radio Button", radioValue, e);
		}
	}

	/*
	 * =============================================================================
	 * ============= Click
	 * =============================================================================
	 * =============
	 */
	public static void click(By locator, String elementName) {

		try {

			long startTime = System.currentTimeMillis();

			LoggerUtils.info("Starting click action for: " + elementName);

			WebElement element = Wait.waitForClickability(locator);

			long waitCompletedTime = System.currentTimeMillis();

			LoggerUtils
					.info("Element became clickable after " + (waitCompletedTime - startTime) + " ms: " + elementName);

			LoggerUtils.info("Executing click on: " + elementName);

			element.click();

			long clickCompletedTime = System.currentTimeMillis();

			LoggerUtils.info("Click command completed after " + (clickCompletedTime - waitCompletedTime) + " ms: "
					+ elementName);

		} catch (Exception e) {

			GlobalErrorHandler.handleUIError("Click", elementName, e);
		}
	}

	/*
	 * =============================================================================
	 * ============= Coordinate Click
	 * =============================================================================
	 * =============
	 */
	public static void clickAnyWhere(WebDriver driver, int x, int y) {

		try {

			LoggerUtils.info("Clicking at coordinates [" + x + ", " + y + "]");

			new Actions(driver).moveByOffset(x, y).click().perform();

		} catch (Exception e) {

			GlobalErrorHandler.handleUIError("Coordinate Click", x + "," + y, e);
		}
	}

	/*
	 * =============================================================================
	 * Send Keys
	 * =============================================================================
	 */
	public static void sendKey(String value, By locator, String elementName) {

		try {

			WebElement input = Wait.waitForVisibility(locator);

			LoggerUtils.info("Entering value : " + value + " in " + elementName);

			input.clear();
			input.sendKeys(value);
			input.sendKeys(Keys.ENTER);

		} catch (Exception e) {

			GlobalErrorHandler.handleUIError("Send Keys", elementName, e);
		}
	}

	/*
	 * =============================================================================
	 * Send Keys
	 * =============================================================================
	 */
	public static void enterKey(String value, By locator, String elementName) {

		try {

			WebElement input = Wait.waitForVisibility(locator);

			LoggerUtils.info("Entering value : " + value + " in " + elementName);

			input.clear();
			input.sendKeys(value);

		} catch (Exception e) {

			GlobalErrorHandler.handleUIError("Send Keys", elementName, e);
		}
	}

	/*
	 * =============================================================================
	 * ============== get text from ui element
	 * =============================================================================
	 * =================
	 */

	protected String getText(By locator, String elementName) {

		try {

			String text = Wait.waitForVisibility(locator).getText().trim();

			LoggerUtils.info("Fetched [" + elementName + "] : " + text);

			return text;

		} catch (Exception e) {

			throw new UIException("Failed to fetch text from element [" + elementName + "]", e);
		}
	}

	public static void moveToElement(WebElement element) {

		Actions actions = new Actions(DriverFactory.getDriver());

		actions.moveToElement(element).perform();
	}
	
	public static void scrollByPixels(int x, int y) {

        LoggerUtils.info(
                "Scrolling page by X: " + x +
                " pixels, Y: " + y + " pixels");

        JavascriptExecutor js =
                (JavascriptExecutor) DriverFactory.getDriver();

        js.executeScript(
                "window.scrollBy(arguments[0], arguments[1]);",
                x,
                y);

        LoggerUtils.info("Scroll completed successfully");
    }

	private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

	/**
	 * Selects a specific date in an HTML date input field.
	 *
	 * @param locator   Locator of the date input field.
	 * @param date      Date to be selected.
	 * @param fieldName Logical name of the field for logging.
	 */
	public static void selectDateFromOpenCalendar(By inputLocator, LocalDate date, String fieldName) {

		scrollToCenter(Wait.waitForPresence(inputLocator));

		WebElement input = Wait.waitForClickability(inputLocator);

		input.click();

		String day = String.valueOf(date.getDayOfMonth());

		String monthYear = date.format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH));

		By dateLocator = By.xpath("//*[normalize-space()='" + monthYear + "']" + "/following::*"
				+ "[normalize-space()='" + day + "'" + " and not(contains(@class,'disabled'))][1]");

		Wait.waitForClickability(dateLocator).click();

		input = Wait.waitForPresence(inputLocator);

		String selectedValue = input.getAttribute("value");

		LoggerUtils.info(fieldName + " selected value: [" + selectedValue + "]");

		if (selectedValue == null || selectedValue.isBlank()) {

			throw new AssertionError(fieldName + " was not populated after selecting " + date);
		}
	}

	private static void scrollToCenter(WebElement element) {

		JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getDriver();

		js.executeScript("arguments[0].scrollIntoView(" + "{block:'center', inline:'center'});", element);
	}

	/**
	 * Selects a future date relative to the current system date.
	 *
	 * Example: daysToAdd = 1 -> Tomorrow daysToAdd = 7 -> One week from today
	 * daysToAdd = 30 -> Thirty days from today
	 *
	 * Internally calculates the future date and delegates the operation to
	 * selectDate().
	 *
	 * @param locator   Locator of the date input field.
	 * @param daysToAdd Number of days to add to the current date.
	 * @param fieldName Logical name of the field for logging.
	 */
//	public static void selectFutureDate(By locator, int daysToAdd, String fieldName) {
//
//		selectDate(locator, LocalDate.now().plusDays(daysToAdd), fieldName);
//	}

	/**
	 * Selects a date range by populating the "Valid From" and "Valid To" date
	 * fields.
	 *
	 * Dates are calculated relative to the current system date.
	 *
	 * Example: fromDays = 1 toDays = 5
	 *
	 * Result: Valid From = Today + 1 Day Valid To = Today + 5 Days
	 *
	 * This method ensures both date fields are populated with valid future dates
	 * and logs the complete range selected during execution.
	 *
	 * @param validFromLocator Locator for the "Valid From" field.
	 * @param validToLocator   Locator for the "Valid To" field.
	 * @param fromDays         Number of days to add to today's date for the start
	 *                         date.
	 * @param toDays           Number of days to add to today's date for the end
	 *                         date.
	 */
	public static void selectDateRange(By validFromLocator, By validToLocator, int fromDays, int toDays) {

		LocalDate today = LocalDate.now();

		LocalDate fromDate = today.plusDays(fromDays);

		LocalDate toDate = today.plusDays(toDays);

		Action.selectDateFromOpenCalendar(validFromLocator, today.minusDays(3), "From");

		Action.selectDateFromOpenCalendar(validFromLocator, today, "To");

		LoggerUtils.info("Date range selected: " + fromDate + " -> " + toDate);
	}

	/*
	 * 
	 */
	public static void selectNativeDate(By locator, LocalDate date, String fieldName) {

		WebElement input = Wait.waitForPresence(locator);

		scrollToCenter(input);

		String expectedDate = date.toString();

		JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getDriver();

		js.executeScript("const input = arguments[0];" + "const value = arguments[1];"
				+ "const setter = Object.getOwnPropertyDescriptor(" + "HTMLInputElement.prototype, 'value').set;"
				+ "setter.call(input, value);" + "input.dispatchEvent(new Event('input', " + "{bubbles:true}));"
				+ "input.dispatchEvent(new Event('change', " + "{bubbles:true}));"
				+ "input.dispatchEvent(new Event('blur', " + "{bubbles:true}));", input, expectedDate);

		input = Wait.waitForPresence(locator);

		String actualDate = input.getAttribute("value");

		LoggerUtils.info(fieldName + " expected date: [" + expectedDate + "] | actual date: [" + actualDate + "]");

		if (!expectedDate.equals(actualDate)) {
			throw new AssertionError(
					fieldName + " was not selected. Expected: " + expectedDate + ", Actual: " + actualDate);
		}
	}

	public static void clear(By locator) {

		Wait.waitForVisibility(locator).clear();
	}
	
    public static void refreshPage() {

        LoggerUtils.info(
                "Refreshing Profile Page");

        DriverFactory.getDriver()
                .navigate()
                .refresh();

        LoggerUtils.info(
                "Page refreshed successfully");
    }

}

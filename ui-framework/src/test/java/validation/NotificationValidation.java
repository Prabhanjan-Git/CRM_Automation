package validation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.DriverFactory;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

import core.LoggerUtils;
import core.Wait;
import utils.Utils;


/*
 * DESCP	this function is used to validate if user is on validation page or not
 * 
 * @param	MAKER_REQUEST_TABLE 
 * @param	By MAKER_REQUEST_SEARCH
 * @param	NOTIFICATION_MAKER_HEADING
 */
public class NotificationValidation {
	public static boolean isNotificationMakerViewDisplayed(By MAKER_REQUEST_SEARCH, By NOTIFICATION_MAKER_HEADING) {

	    WebElement heading =
	            Wait.waitForVisibility(
	                    NOTIFICATION_MAKER_HEADING
	            );

//	    WebElement searchBox =
//	            Wait.waitForPresence(
//	                    MAKER_REQUEST_SEARCH
//	            );

//	    WebElement requestTable =
//	            Wait.waitForVisibility(
//	                    MAKER_REQUEST_TABLE
//	            );

	    return heading.isDisplayed()
	           ;
	            
	}
	
	
	/**
	 * Returns the count of displayed dates within the given inclusive range.
	 */
	public static int getDatesWithinRangeCount(
	        By dateCells,
	        LocalDate fromDate,
	        LocalDate toDate,
	        String dateFormat) {

	    DateTimeFormatter formatter =
	            DateTimeFormatter.ofPattern(
	                    dateFormat,
	                    Locale.ENGLISH
	            );

	    List<WebElement> elements =
	            Wait.waitForVisibilityOfList(dateCells);

	    if (elements == null || elements.isEmpty()) {
	        return 0;
	    }

	    return (int) elements.stream()
	            .map(WebElement::getText)
	            .map(String::trim)
	            .map(value ->
	                    LocalDateTime.parse(value, formatter)
	                            .toLocalDate()
	            )
	            .filter(date ->
	                    !date.isBefore(fromDate)
	                            && !date.isAfter(toDate)
	            )
	            .count();
	}
	
	
	/**
	 * Checks whether data is present in a table.
	 *
	 * <p>Returns {@code true} if at least one row of data is present; otherwise,
	 * returns {@code false}.</p>
	 *
	 * <p>If no data is found, the method verifies the presence of the
	 * "No Data Found" message.</p>
	 *
	 * @param row            locator representing the table row
	 * @param noDataMessage  locator representing the "No Data Found" message
	 * @return {@code true} if data is present; {@code false} otherwise
	 */
	public static boolean areRowDisplayed(By row, By noDataMessage) {

	    List<WebElement> rows =
	            DriverFactory.getDriver()
	                    .findElements(row);

	    int rowCount = rows.size();

	    LoggerUtils.info(
	            "Number of records displayed: "
	                    + rowCount
	    );

	    if (rowCount == 0) {
	    	
	    	Utils.scrollToCenter(DriverFactory.getDriver(), Wait.waitForPresence(noDataMessage));

	        boolean noDataDisplayed =
	                Wait.isElementPresent(noDataMessage);

	        LoggerUtils.error(
	                "No of records found. "
	                        + "'No data found' displayed: "
	                        + noDataDisplayed
	        );
	        
	        return noDataDisplayed; 
	    }

	    return rows.stream()
	            .allMatch(WebElement::isDisplayed);
	}
}

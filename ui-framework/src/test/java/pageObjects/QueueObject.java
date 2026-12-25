package pageObjects;

import org.openqa.selenium.By;

import core.LoggerUtils;
import core.Wait;

public class QueueObject {
	
	/*
	 * ========================================================================================================
	 * 											Locators
	 * ========================================================================================================
	 */
	
	private By container = By.xpath("//div[contains(@class,'queueLanding-container')]");
	private By queueListHeader = By.xpath("//h6[normalize-space()='Queue List']");
	private By srAssignedHeader = By.xpath("//h6[normalize-space()='SR Assigned to Me']");
	private By firstRowText = By.xpath("//td[contains(@class,'clickable-cell') and contains(text(),'ASSIGNED TO ME')]");
	private By tables = By.xpath("//table[contains(@class,'preference-table')]");

	
	
	/*
	 * ========================================================================================================
	 * 											Actions
	 * ========================================================================================================
	 */
	

	public boolean isOnQueueConsoleScreen() {

		LoggerUtils.info("Validating Queue Console Screen");

		try {
			// ✅ 1. Wait for main container
			

			Wait.waitForPresence(container);

			LoggerUtils.info("Queue container loaded");

			// ✅ 2. Validate "SR Assigned to Me"
			Wait.waitForVisibility(srAssignedHeader);

			LoggerUtils.info("SR Assigned section visible");

			// ✅ 3. Validate "Queue List"
			Wait.waitForVisibility(queueListHeader);

			LoggerUtils.info("Queue List section visible");

			// ✅ 4. Validate tables loaded
			Wait.waitForMinimumElements(tables, 2);

			LoggerUtils.info("Tables are loaded");

			// ✅ 5. Validate data row present (Assigned to Me)
			Wait.waitForVisibility(firstRowText);

			LoggerUtils.info("Queue data verified");

			return true;

		} catch (Exception e) {

			LoggerUtils.error("Queue Console validation FAILED: " + e.getMessage());
			return false;
		}
	}

}

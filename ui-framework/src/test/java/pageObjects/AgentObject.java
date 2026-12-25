package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import base.DriverFactory;
import core.Action;
import core.LoggerUtils;
import core.Wait;
import db.DBManager;
import db.PostPaidCrmDAO;
import helper.AgentHelper;
import model.Agent;
import utils.Constants;
import utils.Utils;
import validation.ValidationEngine;

import java.time.Duration;

public class AgentObject extends BasePage{

	
	AgentHelper agentService = new AgentHelper();
	
	/*
	 * #############################################################################
	 * 										Locators
	 * #############################################################################
	 * 
	 */

//	----------------------------------------------------------------------------------------------------
//    									Agent Details	
//	-----------------------------------------------------------------------------------------------------
	private final By agentName = By.xpath("//div[@class='arc-item'][.//div[@class='arc-label' and text()='Agent ID']]//div[@class='arc-value']/div[1]");
	
	private By agentEmail = By.xpath("//div[@class='arc-item'][.//div[@class='arc-label' and text()='Agent ID']]//div[@class='arc-value']/div[2]");
	
	private final By circle = By.xpath("//div[@class='arc-item'][.//div[text()='Circle']]//div[@class='arc-value']");
	
	private By agentPosition = By.xpath("//div[contains(@class,'arc-item') and .//span[normalize-space()='Position']]//div[contains(@class,'arc-value')]");
	
	private By agentDivision = By.xpath("//*[text()='Division']/following::div[@class='arc-value'][1]");
	
	private By agentOrganization = By.xpath("//div[normalize-space()='Organization']/following-sibling::div");
	
	private final By agentRole = By.xpath("//div[contains(@class,'arc-item') and .//span[normalize-space()='Role']]//div[contains(@class,'arc-value')]");
	
	private final By lastLogin = By.xpath("//div[@class='arc-item'][.//div[@class='arc-label' and text()='Last Login']]//div[@class='arc-value']/div[1]");
	
	private final By agent = By.id("mblty-top-nav-bar-tab-Agent");

//    -------------------------------------dashboard Actions---------------------------------------------
	public void clickAgent() {
		try {
			LoggerUtils.info("Clicking on Agent tab");
			Wait.waitForClickability(agent).click();
		} catch (Exception e) {
			LoggerUtils.error("Failed to click Agent tab: " + e.getMessage());
			throw new RuntimeException("Unable to click Agent tab", e);
		}
	}


	
	/*
	 * =======================================================================================================
	 * 									Getters
	 * =======================================================================================================
	 */
    public String getAgentName() { return getText(agentName, "agent name"); }

    public String getAgentEmail() { return getText(agentEmail, "Agent Email"); }

    public String getCircle() { return getText(circle, "Circle"); }

    public String getPosition() { return getText(agentPosition, "Agent Position"); }

    public String getDivision() { return getText(agentDivision, "Agent Division"); }

    public String getOrganization() { return getText(agentOrganization, "Agent Organization"); }

    public String getRole() { return getText(agentRole, "Agent Role"); }

    public String getLastLogin() { return getText(lastLogin, "Last Login"); }


	
    
    /*
	 * #############################################################################
	 * 									Actions
	 * #############################################################################
	 * 
	 */
    
    public void isAgentDetailsDisplayed() {
    	
    	DBManager.getConnection();
    	Agent actual   = agentService.getAgentFromUI(getAgentName(), getAgentEmail(), getCircle(), getDivision(), getPosition(), getRole());
    	Agent expected = PostPaidCrmDAO.getAgentDetails();
    	ValidationEngine.validateAgent(actual, expected);
    }
    
    
    public void userEnterNumberToSearch() {
    	
    	Utils.navAction(Constants.NavActionType.SEARCH, Constants.userNumber);
    	
	}


}

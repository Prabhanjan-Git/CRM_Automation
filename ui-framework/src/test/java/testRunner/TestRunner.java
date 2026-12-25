package testRunner;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;

import core.LoggerUtils;
import core.RetryListener;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import report.ExtentManager;
import report.ManagementPdfReport;
import utils.ConfigReader;

@Listeners(RetryListener.class)
@CucumberOptions(
    	tags = "@ForgotPassword",
    	features = "src/test/resources/features/user_story", glue = {
    	"stepDefinitions", "hooks" },
    	// dryRun = true,
    	plugin = {
    				"pretty",
    				"json:target/cucumber-reports/cucumber.json",
    				"html:target/cucumber-reports/cucumber.html",
    				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
    				"rerun:target/failedrerun.txt"
    			},  monochrome = true
    		)
public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
    	return super.scenarios();
    }

    static {
    	ExtentManager.setExtentProp();
    }

    @AfterSuite
    public void generatePdf() {

        try {


        	LoggerUtils.info("******************************************************************************");
        	LoggerUtils.info("					GENERATING PDF REPORT                                       ");
        	LoggerUtils.info("******************************************************************************");
            ManagementPdfReport.generate();

        } catch (Exception e) {

        	LoggerUtils.info("******************************************************************************");
        	LoggerUtils.info("					FAILED TO GENERATE PDF REPORT                               ");
        	LoggerUtils.info("******************************************************************************");
            e.printStackTrace();
        }
    }

}

// Tags
// @passwordPolicy
// @createUserByApi
// @e2eOtpattempt
// @AgentOnboarding

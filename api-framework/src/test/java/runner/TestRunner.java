package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import reports.CucumberReportCustomizer;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "stepdefinitions",
                "hooks"
        },
        tags = "@customerOnboardingV2",
        plugin = {
                "pretty",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
                "html:target/cucumber-report.html",
                "json:target/cucumber.json",
                "junit:target/cucumber.xml"
        },
        monochrome = true
)
public class TestRunner {
	
	@AfterClass

	public static void customizeCucumberReport() {
	
	CucumberReportCustomizer.customizeReport();
	
	}
}


//===============================================================================
//							Tags
//===============================================================================
//			1. @customerBillingSubscriberE2E
//			2. @api
//			3. @createUser
//			4. @createCustomer
//			5. @AO-REG-003
//			6. @TC_SEG_POS_012
//			7. @TC_SEG_POS_24
//			8. @marketingSegmentType
//			9. @priorityClass

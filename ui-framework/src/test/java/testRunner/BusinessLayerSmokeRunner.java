package testRunner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/test_suite/business_layer_smoke.feature",
        glue = {
                "stepDefinitions",
                "hooks"
        },
        tags = "@smoke",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/business-layer-smoke.html",
                "json:target/cucumber-reports/business-layer-smoke.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true
)
public class BusinessLayerSmokeRunner extends AbstractTestNGCucumberTests {

//    @Override
//    @DataProvider(parallel = false)
//    public Object[][] scenarios() {
//        return super.scenarios();
//    }
}

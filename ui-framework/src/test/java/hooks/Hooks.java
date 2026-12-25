package hooks;

import base.DriverFactory;
import core.Action;
import core.LoggerUtils;
import db.DBManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.ConfigReader;
import utils.Constants;
import utils.ExcelUtils;
import utils.ScenarioContext;
import utils.Utils;
import core.ImsNetworkStubContext;
import db.NotificationDBManager;
import base.NetworkComplaintContext;
import helper.ImsBrowserApiMock;
import base.CustomerMoodContext;

import base.InteractionSessionContext;
import base.UserManager;
import base.AgentSessionContext;
import pageObjects.Customer360Page;
import report.ExecutionSummary;
import report.ExtentManager;
import report.FeatureSummary;
import report.ManagementPdfReport;
import report.ModuleSummary;

import java.io.File;
import java.net.URI;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;

import core.ImsNetworkContext;

public class Hooks {

    private static final ThreadLocal<Boolean>
    USER_ASSIGNED =
    ThreadLocal.withInitial(
            () -> false
    );

    @BeforeSuite
    public void cleanFailedScenarios() {



        File file = new File("target/failedrerun.txt");

        if (file.exists()) {
            file.delete();
        }






    }

    @Before("@e2euserapiui")
    public void e2eLogin(Scenario scenario) {

        LoggerUtils.info(
                "Login validation scenario started"
                        + " | Scenario: "
                        + scenario.getName()
                        + " | Environment: "

        );


        Utils.captureModule(scenario);
    }



    @Before("@noLogin")
    public void setUpWithoutLogin(
            Scenario scenario) {

        String env =
                ConfigReader.getEnvironment();

        String browser =
                ConfigReader.get("browser");

        String mode =
                ConfigReader.get("mode");

        String url =
                ConfigReader.get("url");

        DriverFactory.setDriver(
                browser,
                mode
        );

        DriverFactory.getDriver()
                .get(url);

        LoggerUtils.info("========================================================================");
        LoggerUtils.info(
                "Login validation scenario started"
                        + " | Scenario: "
                        + scenario.getName()
                        + " | Environment: "
                        + env
                        + " | Browser: "
                        + browser
                        + " | Mode: "
                        + mode
        );


        Utils.captureModule(scenario);

    }

    @Before("@login")
    public void setUpAndLogin(Scenario scenario) {

        String browser = null, url = null, username = null, password = null, answer = null, mode = null, env = null;

        switch (Constants.configManager) {

        case "xlsx":
            Map<String, String> config = ExcelUtils.getConfigData();
            browser = config.get("browser");
            url = config.get("url");
            username = config.get("username");
            password = config.get("password");
            answer = config.get("securityAnswer");
            mode = ConfigReader.get("mode");
            break;

        case "config":

            env = ConfigReader.getEnvironment();
            // Assign User
            Map<String, String> user = UserManager.getUser();
            USER_ASSIGNED.set(true);

            username = user.get("username");
            password = user.get("password");
            answer = user.get("answer");
            browser = ConfigReader.get("browser");
            url = ConfigReader.get("url");
            mode = ConfigReader.get("mode");
            break;

        default:
            LoggerUtils.error("Enter vaild config manager");
            throw new RuntimeException("Invalid config manager: " + Constants.configManager);
        }

        ScenarioContext.setUsername(username);
        Utils.loginToCRMPortal(username, password, answer, browser, mode, url);

        LoggerUtils.info("\n======== Test Execution Started ========");
        LoggerUtils.info("Scenario : " + scenario.getName());
        LoggerUtils.info("Browser  : " + browser);
        LoggerUtils.info("Mode     : " + mode);
        LoggerUtils.info("Env      : " + env);
        LoggerUtils.info("========================================\n");

        Customer360Page customer360Page = new Customer360Page();

        String agentName = customer360Page.captureLoggedInAgentName();

        LoggerUtils.info(
                "Logged-in agent details captured successfully: " + agentName
        );

        Utils.captureModule(scenario);

    }


    // ✅ SCREENSHOT ON EVERY STEP
    @AfterStep
    public void takeScreenshotAfterEveryStep(Scenario scenario) {

        if (DriverFactory.getDriver() == null)
            return;

        try {
            byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", scenario.getName() + " - Step Screenshot");

        } catch (Exception e) {
            LoggerUtils.error("Unable to capture step screenshot: " + e.getMessage());
        }
    }



    @After
    public void updateSummary(Scenario scenario) {

        String featureName =
                extractFeatureName(
                        scenario.getUri());
//
//        updateFeatureExecutionResult(
//                featureName,
//                scenario);

        String moduleName =
                extractModuleName(
                        scenario.getSourceTagNames());

        updateExecutionResults(
                moduleName,
                scenario);

        updateAutomationExecutionResult(
                scenario);

        updateModuleExecutionCount(
                scenario.getSourceTagNames());

        LoggerUtils.info(
                "Feature result captured"
                        + " | Feature: "
                        + featureName
                        + " | Scenario: "
                        + scenario.getName()
                        + " | Status: "
                        + scenario.getStatus());

        LoggerUtils.info(
                "======== Test Execution Finished ========\n");

        try {

            if (Boolean.TRUE.equals(USER_ASSIGNED.get())) {
                UserManager.releaseUser();
            }

            DBManager.closeConnection();

            NotificationDBManager.closeConnection();

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Error during scenario cleanup: "
                            + exception.getMessage());

        } finally {

            USER_ASSIGNED.remove();

            try {
                ImsNetworkContext.clear();
            } catch (Exception exception) {
                LoggerUtils.error(
                        "Unable to clear IMS network context: "
                                + exception.getMessage());
            }

            try {
                ImsBrowserApiMock.clear();
            } catch (Exception exception) {
                LoggerUtils.error(
                        "Unable to clear IMS browser mock: "
                                + exception.getMessage());
            }

            try {
//                DriverFactory.quitDriver();
            } catch (Exception exception) {
                LoggerUtils.error(
                        "Unable to quit driver: "
                                + exception.getMessage());
            }

            try {
                NetworkComplaintContext.clear();
                ScenarioContext.clear();
                InteractionSessionContext.clear();
                AgentSessionContext.clear();
                CustomerMoodContext.clear();
                ImsNetworkStubContext.clear();

            } catch (Exception exception) {

                LoggerUtils.error(
                        "Unable to clear scenario contexts: "
                                + exception.getMessage());
            }

            LoggerUtils.info(
                    "Thread-local scenario context cleared");
        }
    }

    private void updateAutomationExecutionResult(
            Scenario scenario) {

        switch (scenario.getStatus()) {

            case PASSED:

                ExecutionSummary.pass();
                break;

            case FAILED:

                ExecutionSummary.fail(
                        scenario.getName());
                break;

            case SKIPPED:
            case PENDING:
            case UNDEFINED:
            case AMBIGUOUS:
            case UNUSED:

                ExecutionSummary.skip();
                break;

            default:

                LoggerUtils.error(
                        "Unsupported scenario status: "
                                + scenario.getStatus());

                ExecutionSummary.skip();
                break;
        }
    }

//    private void updateFeatureExecutionResult(
//            String featureName,
//            Scenario scenario) {
//
//        switch (scenario.getStatus()) {
//
//            case PASSED:
//
//                FeatureSummary.recordPassed(
//                        featureName);
//                break;
//
//            case FAILED:
//
//                FeatureSummary.recordFailed(
//                        featureName);
//                break;
//
//            case SKIPPED:
//            case PENDING:
//            case UNDEFINED:
//            case AMBIGUOUS:
//            case UNUSED:
//
//                FeatureSummary.recordSkipped(
//                        featureName);
//                break;
//
//            default:
//
//                FeatureSummary.recordSkipped(
//                        featureName);
//                break;
//        }
//    }



    private void updateExecutionResults(
            String moduleName,
            Scenario scenario) {

        switch (scenario.getStatus()) {

            case PASSED:

                ExecutionSummary.pass();

                ModuleSummary.recordPassed(
                        moduleName);

                break;

            case FAILED:

                ExecutionSummary.fail(
                        scenario.getName());

                ModuleSummary.recordFailed(
                        moduleName);

                break;

            case SKIPPED:
            case PENDING:
            case UNDEFINED:
            case AMBIGUOUS:
            case UNUSED:

                ExecutionSummary.skip();

                ModuleSummary.recordSkipped(
                        moduleName);

                break;

            default:

                ExecutionSummary.skip();

                ModuleSummary.recordSkipped(
                        moduleName);

                break;
        }
    }

    private void updateModuleExecutionCount(
            Collection<String> tags) {

        if (tags == null || tags.isEmpty()) {
            return;
        }

        tags.stream()
                .map(tag -> tag.replaceFirst("^@", ""))
                .filter(this::isBusinessModuleTag)
                .findFirst()
                .ifPresent(ModuleSummary::increment);
    }

    private boolean isBusinessModuleTag(
            String tag) {

        return tag.equalsIgnoreCase(
                        "AgentOnboarding")
                || tag.equalsIgnoreCase(
                        "CustomerCommunication")
                || tag.equalsIgnoreCase(
                        "PinPuk")
                || tag.equalsIgnoreCase(
                        "SR")
                || tag.equalsIgnoreCase(
                        "UpdateProfile");
    }

    private String extractFeatureName(
            URI featureUri) {

        if (featureUri == null) {
            return "Unknown Feature";
        }

        try {

            Path featurePath =
                    Paths.get(
                            featureUri.getPath());

            String fileName =
                    featurePath
                            .getFileName()
                            .toString();

            String rawFeatureName =
                    fileName.replaceFirst(
                            "(?i)\\.feature$",
                            "");

            return beautifyFeatureName(
                    rawFeatureName);

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Unable to extract feature name from URI: "
                            + featureUri
                            + " | Error: "
                            + exception.getMessage());

            return "Unknown Feature";
        }
    }

    private String beautifyFeatureName(
            String rawFeatureName) {

        if (rawFeatureName == null
                || rawFeatureName.isBlank()) {

            return "Unknown Feature";
        }

        String normalizedName =
                rawFeatureName
                        .replace("_", " ")
                        .replace("-", " ")
                        .replaceAll("\\s+", " ")
                        .trim();

        String[] words =
                normalizedName.split(" ");

        StringBuilder result =
                new StringBuilder();

        for (String word : words) {

            if (word.isBlank()) {
                continue;
            }

            /*
             * Preserve common uppercase names.
             */
            if (word.equalsIgnoreCase("SR")
                    || word.equalsIgnoreCase("CRM")
                    || word.equalsIgnoreCase("SMS")
                    || word.equalsIgnoreCase("PIN")
                    || word.equalsIgnoreCase("PUK")
                    || word.equalsIgnoreCase("API")) {

                result.append(
                        word.toUpperCase());

            } else {

                result.append(
                        Character.toUpperCase(
                                word.charAt(0)));

                if (word.length() > 1) {

                    result.append(
                            word.substring(1)
                                    .toLowerCase());
                }
            }

            result.append(" ");
        }

        return result.toString().trim();
    }

    private static final Map<String, String>
    MODULE_TAG_MAPPING =
    new LinkedHashMap<>();

static {

MODULE_TAG_MAPPING.put(
        "agentonboarding",
        "Agent Onboarding");

MODULE_TAG_MAPPING.put(
        "customercommunicationandnotification",
        "Customer Communication And Notification");

MODULE_TAG_MAPPING.put(
        "servicerequest",
        "Service Request");

MODULE_TAG_MAPPING.put(
        "sr",
        "Service Request");

MODULE_TAG_MAPPING.put(
        "pinpuk",
        "PIN PUK");

MODULE_TAG_MAPPING.put(
        "updateprofile",
        "Update Profile");
}


private String extractModuleName(
        Collection<String> tags) {

    if (tags == null || tags.isEmpty()) {

        return "Unmapped";
    }

    for (String tag : tags) {

        if (tag == null || tag.isBlank()) {
            continue;
        }

        String normalizedTag =
                tag.replace("@", "")
                        .replace("_", "")
                        .replace("-", "")
                        .replace(" ", "")
                        .toLowerCase()
                        .trim();

        String moduleName =
                MODULE_TAG_MAPPING.get(
                        normalizedTag);

        if (moduleName != null) {

            return moduleName;
        }
    }

    return "Unmapped";
}



}

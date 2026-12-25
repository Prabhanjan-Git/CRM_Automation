package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;

import core.LoggerUtils;

import java.util.logging.Level;

public class DriverFactory {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static void setDriver(String browser, String mode) {

		if (browser == null) {
			throw new RuntimeException("Browser value is null. Check config.properties");
		}

		switch (browser.toLowerCase()) {

		case "edge":

		    System.setProperty(
		            "webdriver.edge.driver",
		            System.getProperty("user.dir")
		                    + "\\drivers\\msedgedriver.exe"
		    );

		    EdgeOptions edgeOptions =
		            new EdgeOptions();

		    /*
		     * Accept invalid/self-signed SIT certificates
		     * for this WebDriver session.
		     */
		    edgeOptions.setAcceptInsecureCerts(true);

		    /*
		     * Chromium fallback for certificate warning pages.
		     * Keep this limited to non-production automation.
		     */
		    edgeOptions.addArguments(
		            "--ignore-certificate-errors"
		    );

		    /*
		     * Enable performance logging for Edge.
		     */
		    LoggingPreferences edgeLoggingPreferences =
		            new LoggingPreferences();

		    edgeLoggingPreferences.enable(
		            LogType.PERFORMANCE,
		            Level.ALL
		    );

		    edgeOptions.setCapability(
		            EdgeOptions.LOGGING_PREFS,
		            edgeLoggingPreferences
		    );

		    /*
		     * Enable Network events in performance logs.
		     */
		    Map<String, Object> performancePreferences =
		            new HashMap<>();

		    performancePreferences.put(
		            "enableNetwork",
		            true
		    );

		    performancePreferences.put(
		            "enablePage",
		            false
		    );
		    
		    edgeOptions .setAcceptInsecureCerts(true);


		    edgeOptions.setExperimentalOption(
		            "perfLoggingPrefs",
		            performancePreferences
		    );

		    if ("headless".equalsIgnoreCase(mode)) {

		        edgeOptions.addArguments(
		                "--headless=new"
		        );

		        edgeOptions.addArguments(
		                "--window-size=1920,1080"
		        );

		        edgeOptions.addArguments(
		                "--disable-gpu"
		        );

		    } else {

		        edgeOptions.addArguments(
		                "--start-maximized"
		        );
		    }

		    driver.set(
		            new EdgeDriver(edgeOptions)
		    );

		    LoggerUtils.info(
		            "Edge browser started"
		                    + " | Mode: "
		                    + mode
		                    + " | Visible browser: "
		                    + !"headless".equalsIgnoreCase(mode)
		                    + " | Accept insecure certificates: true"
		    );

		    break;

		case "chrome":

		    ChromeOptions chromeOptions =
		            new ChromeOptions();

		    chromeOptions.setAcceptInsecureCerts(true);

		    LoggingPreferences chromeLoggingPreferences =
		            new LoggingPreferences();

		    chromeLoggingPreferences.enable(
		            LogType.PERFORMANCE,
		            Level.ALL
		    );

		    chromeOptions.setCapability(
		            "goog:loggingPrefs",
		            chromeLoggingPreferences
		    );

		    Map<String, Object> chromePerformancePreferences =
		            new HashMap<>();

		    chromePerformancePreferences.put(
		            "enableNetwork",
		            true
		    );

		    chromePerformancePreferences.put(
		            "enablePage",
		            false
		    );

		    chromeOptions.setExperimentalOption(
		            "perfLoggingPrefs",
		            chromePerformancePreferences
		    );

		    if ("headless".equalsIgnoreCase(mode)) {

		        chromeOptions.addArguments("--headless=new");
		        chromeOptions.addArguments("--window-size=1920,1080");
		        chromeOptions.addArguments("--disable-gpu");

		    } else {

		        chromeOptions.addArguments("--start-maximized");
		    }

		    driver.set(
		            new ChromeDriver(chromeOptions)
		    );

		    break;


		case "firefox":
			FirefoxOptions firefoxOptions = new FirefoxOptions();
			firefoxOptions.setAcceptInsecureCerts(true);
			firefoxOptions.addArguments("--headless");
			driver.set(new FirefoxDriver(firefoxOptions));
			break;

		default:
			throw new RuntimeException("Unsupported browser: " + browser);
		}

		// Common browser setup
//        driver.get().manage().window().maximize();
		driver.get().manage().deleteAllCookies();
	}

	public static WebDriver getDriver() {
		return driver.get();
	}

	public static void quitDriver() {
		if (driver.get() != null) {
			driver.get().quit();
			driver.remove();
		}
	}
}

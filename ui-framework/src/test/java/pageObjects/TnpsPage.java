package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import base.DriverFactory;
import core.LoggerUtils;

public class TnpsPage extends BasePage {

    /*
     * Main-page TNPS card.
     */
    private final By tnpsCard = By.xpath(
            "//div[contains(@class,'tnps-fixed')]"
                    + "//div[contains(@class,'asb-card')]"
                    + "[.//div[contains(@class,'asb-title')"
                    + " and normalize-space()='TNPS']]"
    );

    /*
     * View Details control inside the TNPS card.
     * It is a div with role=button rather than a button element.
     */
    private final By tnpsViewDetailsButton = By.xpath(
            "//div[contains(@class,'tnps-fixed')]"
                    + "//div[contains(@class,'asb-card')]"
                    + "[.//div[contains(@class,'asb-title')"
                    + " and normalize-space()='TNPS']]"
                    + "//div[@role='button'"
                    + " and contains(@class,'view-details')"
                    + " and normalize-space()='View Details']"
    );

    /*
     * TNPS Overview dialog.
     */
    private final By tnpsOverviewPopup = By.xpath(
            "//div[@role='dialog'"
                    + " and @aria-modal='true'"
                    + " and contains(@class,'tnps-popup-box')]"
                    + "[.//div[@id='tnps-popup-title'"
                    + " and normalize-space()='TNPS Overview']]"
    );

    private final By tnpsPopupTitle = By.xpath(
            "//div[contains(@class,'tnps-popup-box')]"
                    + "//div[@id='tnps-popup-title'"
                    + " and normalize-space()='TNPS Overview']"
    );

    /*
     * Currently selected FTD/MTD toggle.
     */
    private final By activeTnpsPeriod = By.xpath(
            "//div[contains(@class,'tnps-popup-box')]"
                    + "//button[contains(@class,'tnps-toggle-btn')"
                    + " and contains(@class,'active')]"
    );

    private final By tnpsMonthDropdown = By.xpath(
            "//div[contains(@class,'tnps-popup-box')]"
                    + "//select[contains(@class,'tnps-month-select')]"
    );

    /*
     * Every CEIS/LTR/ASAT row in the popup table.
     */
    private final By tnpsMetricRows = By.xpath(
            "//div[contains(@class,'tnps-popup-box')]"
                    + "//div[contains(@class,'tnps-table-row')]"
                    + "[.//div[contains(@class,'metric-title')]]"
    );

    /*
     * Close button has a useful accessibility attribute.
     * Avoid relying only on the generated data-test-id number.
     */
    private final By tnpsPopupCloseButton = By.xpath(
            "//div[contains(@class,'tnps-popup-overlay')]"
                    + "//div[contains(@class,'tnps-popup-box')"
                    + " and @role='dialog']"
                    + "//button[@type='button'"
                    + " and contains(@class,'tnps-popup-close')"
                    + " and @aria-label='Close TNPS overview']"
    );

    private By valueInside(
            String className) {

        return By.xpath(
                ".//*[contains(@class,'"
                        + className
                        + "')][1]"
        );
    }

    private void scrollToElement(
            WebElement element) {

        ((JavascriptExecutor)
                DriverFactory.getDriver())
                .executeScript(
                        "arguments[0].scrollIntoView("
                                + "{block:'center',"
                                + "inline:'nearest'}"
                                + ");",
                        element
                );
    }

    private void clickWithFallback(
            WebElement element) {

        try {
            element.click();

        } catch (Exception clickException) {

            LoggerUtils.info(
                    "Normal TNPS click failed. "
                            + "Trying JavaScript click."
            );

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            element
                    );
        }
    }

    public boolean isTnpsCardDisplayed() {

        try {
            LoggerUtils.info(
                    "Validating TNPS card on main page"
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(20)
            );

            WebElement card = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            tnpsCard
                    )
            );

            scrollToElement(
                    card
            );

            boolean displayed =
                    card.isDisplayed();

            LoggerUtils.info(
                    "TNPS card visibility"
                            + " | Displayed: "
                            + displayed
            );

            return displayed;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "TNPS card was not displayed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public void openTnpsViewDetails() {

        LoggerUtils.info(
                "Opening TNPS View Details"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement viewDetails = wait
                .ignoring(
                        StaleElementReferenceException.class
                )
                .until(
                        ExpectedConditions.elementToBeClickable(
                                tnpsViewDetailsButton
                        )
                );

        scrollToElement(
                viewDetails
        );

        clickWithFallback(
                viewDetails
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        tnpsOverviewPopup
                )
        );

        LoggerUtils.info(
                "TNPS View Details opened successfully"
        );
    }

    public boolean isTnpsOverviewPopupDisplayed() {

        try {
            LoggerUtils.info(
                    "Validating TNPS Overview popup"
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(20)
            );

            WebElement popup = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            tnpsOverviewPopup
                    )
            );

            WebElement title = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            tnpsPopupTitle
                    )
            );

            boolean displayed =
                    popup.isDisplayed()
                            && title.isDisplayed();

            LoggerUtils.info(
                    "TNPS Overview popup validation"
                            + " | Popup displayed: "
                            + popup.isDisplayed()
                            + " | Title displayed: "
                            + title.isDisplayed()
                            + " | Result: "
                            + displayed
            );

            return displayed;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "TNPS Overview popup was not displayed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public void logTnpsOverviewDetails() {

        LoggerUtils.info(
                "Reading TNPS Overview details"
        );

        try {
            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(20)
            );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            tnpsOverviewPopup
                    )
            );

            String selectedPeriod =
                    readTextIfAvailable(
                            activeTnpsPeriod
                    );

            String selectedMonth =
                    readSelectedOptionIfAvailable(
                            tnpsMonthDropdown
                    );

            LoggerUtils.info(
                    "TNPS OVERVIEW"
                            + " | Period: "
                            + selectedPeriod
                            + " | Month: "
                            + selectedMonth
            );

            List<WebElement> metricRows =
                    DriverFactory.getDriver()
                            .findElements(
                                    tnpsMetricRows
                            );

            LoggerUtils.info(
                    "TNPS metric rows found: "
                            + metricRows.size()
            );

            for (WebElement row : metricRows) {

                try {
                    if (!row.isDisplayed()) {
                        continue;
                    }

                    String metricName =
                            readTextFromParent(
                                    row,
                                    "metric-title"
                            );

                    String metricSubtitle =
                            readTextFromParent(
                                    row,
                                    "metric-subtitle"
                            );

                    String score =
                            readTextFromParent(
                                    row,
                                    "tnps-number"
                            );

                    String promoter =
                            readTextFromParent(
                                    row,
                                    "green-value"
                            );

                    String passive =
                            readTextFromParent(
                                    row,
                                    "orange-value"
                            );

                    String detractor =
                            readTextFromParent(
                                    row,
                                    "red-value"
                            );

                    LoggerUtils.info(
                            "TNPS METRIC DETAILS"
                                    + " | Metric: "
                                    + metricName
                                    + " | Description: "
                                    + metricSubtitle
                                    + " | Score: "
                                    + score
                                    + " | Promoter: "
                                    + promoter
                                    + " | Passive: "
                                    + passive
                                    + " | Detractor: "
                                    + detractor
                    );

                } catch (
                        StaleElementReferenceException exception) {

                    LoggerUtils.info(
                            "TNPS metric row was refreshed "
                                    + "while reading. Skipping that row."
                    );
                }
            }

        } catch (Exception exception) {

            /*
             * Logging only:
             * The scenario does not fail because of metric values.
             */
            LoggerUtils.error(
                    "Unable to log TNPS Overview details"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );
        }
    }

    private String readTextFromParent(
            WebElement parent,
            String className) {

        try {
            WebElement element =
                    parent.findElement(
                            valueInside(
                                    className
                            )
                    );

            String value =
                    element.getText()
                            .trim()
                            .replaceAll("\\s+", " ");

            return value.isBlank()
                    ? "Blank"
                    : value;

        } catch (Exception exception) {

            return "Not Available";
        }
    }

    private String readTextIfAvailable(
            By locator) {

        try {
            List<WebElement> elements =
                    DriverFactory.getDriver()
                            .findElements(
                                    locator
                            );

            for (WebElement element : elements) {

                if (element.isDisplayed()) {

                    String value =
                            element.getText()
                                    .trim()
                                    .replaceAll("\\s+", " ");

                    return value.isBlank()
                            ? "Blank"
                            : value;
                }
            }

        } catch (Exception exception) {

            LoggerUtils.info(
                    "Optional TNPS value was unavailable"
                            + " | Locator: "
                            + locator
            );
        }

        return "Not Available";
    }

    private String readSelectedOptionIfAvailable(
            By locator) {

        try {
            WebElement dropdown =
                    DriverFactory.getDriver()
                            .findElement(
                                    locator
                            );

            if (!dropdown.isDisplayed()) {
                return "Not Available";
            }

            return new org.openqa.selenium.support.ui.Select(
                    dropdown
            )
            .getFirstSelectedOption()
            .getText()
            .trim()
            .replaceAll("\\s+", " ");

        } catch (Exception exception) {

            return "Not Available";
        }
    }

    public void closeTnpsOverviewPopup() {

        LoggerUtils.info(
                "Closing TNPS Overview popup"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        /*
         * Confirm popup is still displayed before closing.
         */
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        tnpsOverviewPopup
                )
        );

        WebElement closeButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        tnpsPopupCloseButton
                )
        );

        LoggerUtils.info(
                "TNPS close button state"
                        + " | Displayed: "
                        + closeButton.isDisplayed()
                        + " | Enabled: "
                        + closeButton.isEnabled()
                        + " | Text: "
                        + closeButton.getText().trim()
        );

        scrollToElement(
                closeButton
        );

        try {
            closeButton.click();

            LoggerUtils.info(
                    "TNPS close button clicked using Selenium"
            );

        } catch (Exception clickException) {

            LoggerUtils.info(
                    "Normal TNPS close-button click failed"
                            + " | Reason: "
                            + clickException.getMessage()
                            + " | Trying JavaScript click"
            );

            /*
             * React may have refreshed the popup.
             * Re-locate the button before JavaScript click.
             */
            closeButton = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            tnpsPopupCloseButton
                    )
            );

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            closeButton
                    );

            LoggerUtils.info(
                    "TNPS close button clicked using JavaScript"
            );
        }

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        tnpsPopupOverlay
                )
        );

        LoggerUtils.info(
                "TNPS Overview popup and overlay closed successfully"
        );
    }
    private final By tnpsPopupOverlay = By.xpath(
            "//div[contains(@class,'tnps-popup-overlay')"
                    + " and @role='presentation']"
    );


    public boolean isTnpsOverviewPopupClosed() {

        try {
            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(10)
            );

            boolean popupClosed = wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(
                            tnpsOverviewPopup
                    )
            );

            boolean overlayClosed = wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(
                            tnpsPopupOverlay
                    )
            );

            boolean closed =
                    popupClosed
                            && overlayClosed;

            LoggerUtils.info(
                    "TNPS Overview popup closed validation"
                            + " | Popup closed: "
                            + popupClosed
                            + " | Overlay closed: "
                            + overlayClosed
                            + " | Result: "
                            + closed
            );

            return closed;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "TNPS Overview popup remained visible"
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }
}

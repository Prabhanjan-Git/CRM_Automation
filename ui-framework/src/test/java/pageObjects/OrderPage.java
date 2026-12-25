package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.DriverFactory;
import core.LoggerUtils;
import utils.ScenarioContext;
import core.Wait;

public class OrderPage {

    private final By orderTab = By.xpath(
            "//div[@title='Order'"
                    + " and @aria-controls='panel-order']"
    );

    private final By activeOrderTab = By.xpath(
            "//div[@title='Order'"
                    + " and @aria-controls='panel-order'"
                    + " and @aria-selected='true']"
    );

    private final By orderPanel =
            By.id("panel-order");

    /*
     * Order details view is identified using its
     * header and the Back button.
     */
    private final By orderDetailsView = By.xpath(
            "//header[contains(@class,'ov-header')]"
                    + "[.//h1[contains(@class,'ov-title')"
                    + " and starts-with(normalize-space(.),'Order:')]]"
    );

    private final By orderDetailsBackButton = By.xpath(
            "//header[contains(@class,'ov-header')]"
                    + "[.//h1[contains(@class,'ov-title')"
                    + " and starts-with(normalize-space(.),'Order:')]]"
                    + "//button[@type='button'"
                    + " and contains(@class,'ov-back-btn')"
                    + " and contains(normalize-space(.),'Back')]"
    );

    private final By orderDetailsOrderId = By.xpath(
            "//*[contains(@class,'ov-tree-row--root')]"
                    + "//*[contains(@class,'ov-tree-id-text')"
                    + " and contains(normalize-space(.),'Order Id')]"
    );

    private final By orderDetailsStatus = By.xpath(
            "//*[contains(@class,'ov-tree-row--root')]"
                    + "//*[contains(@class,'ov-tree-status-pill')]"
    );

    private final By orderDetailsMsisdn =
            orderDetailValue("MSISDN");

    private final By orderDetailsChannel =
            orderDetailValue("Channel");

    private final By orderDetailsCircle =
            orderDetailValue("Circle");

    private final By orderDetailsReason =
            orderDetailValue("Reason");

    private By orderIdButton(
            String orderId) {

        return By.xpath(
                "//div[@id='panel-order']"
                        + "//button[contains(@class,'orderid-link')"
                        + " and normalize-space()='"
                        + orderId
                        + "']"
        );
    }

    private By orderDetailHeader(
            String orderId) {

        return By.xpath(
                "//header[contains(@class,'ov-header')]"
                        + "//h1[contains(@class,'ov-title')"
                        + " and normalize-space()='Order: "
                        + orderId
                        + "']"
        );
    }

    private By orderDetailValue(
            String fieldName) {

        return By.xpath(
                "//div[contains(@class,'ov-grid')]"
                        + "//div[contains(@class,'ov-field')]"
                        + "[.//div[contains(@class,'ov-field-k')"
                        + " and normalize-space()='"
                        + fieldName
                        + "']]"
                        + "//div[contains(@class,'ov-field-v')][1]"
        );
    }

    public void openOrderTab() {

        LoggerUtils.info(
                "Opening Order tab"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement tab = wait.until(
                ExpectedConditions.elementToBeClickable(
                        orderTab
                )
        );

        scrollToElement(tab);
        safeClick(tab);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        activeOrderTab
                )
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        orderPanel
                )
        );

        LoggerUtils.info(
                "Order tab opened successfully"
        );
    }

    public boolean isCreatedIrPurgeOrderDisplayed() {

        try {
            String expectedOrderId =
                    ScenarioContext.getOrderId();

            LoggerUtils.info(
                    "Validating created IR Purge order "
                            + "in Order tab"
            );

            WebDriverWait wait = new WebDriverWait(
                    DriverFactory.getDriver(),
                    Duration.ofSeconds(30)
            );

            WebElement orderButton = wait.until(
                    ExpectedConditions
                            .visibilityOfElementLocated(
                                    orderIdButton(
                                            expectedOrderId
                                    )
                            )
            );

            String displayedOrderId =
                    orderButton.getText()
                            .trim();

            boolean displayed =
                    orderButton.isDisplayed();

            boolean idMatches =
                    expectedOrderId.equalsIgnoreCase(
                            displayedOrderId
                    );

            LoggerUtils.info(
                    "IR Purge Order-tab validation"
                            + " | Matching order displayed: "
                            + displayed
                            + " | Order ID matched: "
                            + idMatches
            );

            return displayed
                    && idMatches;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Created IR Purge order was not found"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public void openCreatedIrPurgeOrderDetails() {

        String expectedOrderId =
                ScenarioContext.getOrderId();

        LoggerUtils.info(
                "Opening created IR Purge order details"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        WebElement orderButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        orderIdButton(
                                expectedOrderId
                        )
                )
        );

        scrollToElement(orderButton);
        safeClick(orderButton);

        /*
         * Validate that details for the correct captured
         * Order ID were opened.
         */
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        orderDetailsView
                )
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        orderDetailHeader(
                                expectedOrderId
                        )
                )
        );

        LoggerUtils.info(
                "Created IR Purge order details opened"
                        + " | Correct Order ID displayed: true"
        );
    }

    public boolean validateCreatedIrPurgeOrderDetails() {

        try {
            String expectedOrderId =
                    ScenarioContext.getOrderId();

            String expectedMsisdn =
                    ScenarioContext.getSearchedMsisdn();

            LoggerUtils.info(
                    "Validating created IR Purge order details"
            );

            String actualOrderIdText =
                    Wait.waitForVisibility(
                            orderDetailsOrderId
                    )
                    .getText()
                    .trim()
                    .replaceAll("\\s+", " ");

            String actualStatus =
                    Wait.waitForVisibility(
                            orderDetailsStatus
                    )
                    .getText()
                    .trim()
                    .replaceAll("\\s+", " ");

            String actualMsisdn =
                    Wait.waitForVisibility(
                            orderDetailsMsisdn
                    )
                    .getText()
                    .trim();

            String actualChannel =
                    Wait.waitForVisibility(
                            orderDetailsChannel
                    )
                    .getText()
                    .trim()
                    .replaceAll("\\s+", " ");

            String actualReason =
                    Wait.waitForVisibility(
                            orderDetailsReason
                    )
                    .getText()
                    .trim()
                    .replaceAll("\\s+", " ");

            boolean orderIdMatches =
                    actualOrderIdText.contains(
                            expectedOrderId
                    );

            /*
             * A newly submitted OM order may initially be
             * Acknowledged before becoming Completed.
             */
            boolean validStatus =
                    "Acknowledged".equalsIgnoreCase(
                            actualStatus
                    )
                    || "Completed".equalsIgnoreCase(
                            actualStatus
                    );

            boolean msisdnMatches =
                    expectedMsisdn.equals(
                            actualMsisdn
                    );

            boolean channelMatches =
                    "CRM".equalsIgnoreCase(
                            actualChannel
                    );

            /*
             * For a Completed order, expect the completed reason.
             * For an Acknowledged order, only require an available
             * reason because processing is still underway.
             */
            boolean reasonMatches;

            if ("Completed".equalsIgnoreCase(
                    actualStatus)) {

                reasonMatches =
                        "Order Completed".equalsIgnoreCase(
                                actualReason
                        );

            } else {

                reasonMatches =
                        actualReason != null
                                && !actualReason.isBlank()
                                && !"—".equals(
                                        actualReason
                                );
            }

            LoggerUtils.info(
                    "IR Purge order-detail validation"
                            + " | Actual Order ID text: "
                            + actualOrderIdText
                            + " | Actual status: "
                            + actualStatus
                            + " | Actual MSISDN: "
                            + actualMsisdn
                            + " | Actual channel: "
                            + actualChannel
                            + " | Actual reason: "
                            + actualReason
                            + " | Order ID matched: "
                            + orderIdMatches
                            + " | Valid status: "
                            + validStatus
                            + " | MSISDN matched: "
                            + msisdnMatches
                            + " | Channel CRM: "
                            + channelMatches
                            + " | Reason valid: "
                            + reasonMatches
            );

            return orderIdMatches
                    && validStatus
                    && msisdnMatches
                    && channelMatches
                    && reasonMatches;

        } catch (Exception exception) {

            LoggerUtils.error(
                    "IR Purge order-detail validation failed"
                            + " | Exception: "
                            + exception.getClass()
                                    .getSimpleName()
                            + " | Reason: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public void closeCreatedIrPurgeOrderDetails() {

        LoggerUtils.info(
                "Closing created IR Purge order details"
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(15)
        );

        WebElement backButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        orderDetailsBackButton
                )
        );

        scrollToElement(backButton);

        try {
            backButton.click();

            LoggerUtils.info(
                    "Order details Back button clicked "
                            + "using Selenium"
            );

        } catch (Exception clickException) {

            LoggerUtils.info(
                    "Normal Back-button click failed. "
                            + "Trying JavaScript click."
            );

            backButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            orderDetailsBackButton
                    )
            );

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            backButton
                    );
        }

        /*
         * Confirm that the details view is closed
         * and the Order listing is visible again.
         */
        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        orderDetailsView
                )
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        orderPanel
                )
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        activeOrderTab
                )
        );

        LoggerUtils.info(
                "Created IR Purge order details closed"
                        + " and Order tab displayed again"
        );
    }

    /*
     * Use your existing implementations if these methods
     * are inherited from a BasePage.
     */
    private void scrollToElement(
            WebElement element) {

        ((JavascriptExecutor)
                DriverFactory.getDriver())
                .executeScript(
                        "arguments[0].scrollIntoView("
                                + "{block:'center',inline:'nearest'}"
                                + ");",
                        element
                );
    }

    private void safeClick(
            WebElement element) {

        try {
            element.click();

        } catch (Exception exception) {

            ((JavascriptExecutor)
                    DriverFactory.getDriver())
                    .executeScript(
                            "arguments[0].click();",
                            element
                    );
        }
    }
}

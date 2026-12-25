package validation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import core.Assertion;
import core.Wait;

public class OrderViewValidator {

    /*
     * ==========================================================
     * HEADER
     * ==========================================================
     */

    private static final By ORDER_TITLE =
            By.cssSelector(".ov-title");

    private static final By BACK_BUTTON =
            By.cssSelector(".ov-back-btn");

    /*
     * ==========================================================
     * ORDER DETAILS
     * ==========================================================
     */

    private static final By ORDER_TYPE =
            By.xpath("//div[text()='Order Type']/following-sibling::div");

    private static final By SUB_TYPE =
            By.xpath("//div[text()='Sub Type']/following-sibling::div");

    private static final By SUB_SUB_TYPE =
            By.xpath("//div[text()='Sub Sub Type']/following-sibling::div");

    private static final By MSISDN =
            By.xpath("//div[text()='MSISDN']/following-sibling::div");

    private static final By CHANNEL =
            By.xpath("//div[text()='Channel']/following-sibling::div");

    private static final By CIRCLE =
            By.xpath("//div[text()='Circle']/following-sibling::div");

    private static final By REASON =
            By.xpath("//div[text()='Reason']/following-sibling::div");

    /*
     * ==========================================================
     * ORDER ATTRIBUTES
     * ==========================================================
     */

    private static final By ATTRIBUTE_FIELDS =
            By.cssSelector(".ov-card .ov-grid .ov-field");

    /*
     * ==========================================================
     * ORDER HIERARCHY
     * ==========================================================
     */

    private static final By ORDER_HIERARCHY_ID =
            By.cssSelector(".ov-tree-id-text");

    private static final By ORDER_STATUS =
            By.cssSelector(".ov-tree-status-pill");

    /*
     * ==========================================================
     * SNAPSHOT
     * ==========================================================
     */

    private static final By CREATED_ON =
            By.xpath("//div[text()='Created On']/following-sibling::div");

    private static final By CREATED_BY =
            By.xpath("//div[text()='Created By']/following-sibling::div");

    private static final By CURRENT_QUEUE =
            By.xpath("//div[text()='Current Queue']/following-sibling::div");

    private static final By CURRENT_OWNER =
            By.xpath("//div[text()='Current Owner']/following-sibling::div");

    private static final By SOURCE =
            By.xpath("//div[text()='Source']/following-sibling::div");

    private static final By ACCOUNT =
            By.xpath("//div[text()='Account']/following-sibling::div");

    /*
     * ==========================================================
     * ACTIVITY
     * ==========================================================
     */

    private static final By ACTIVITY_ROWS =
            By.cssSelector(".ov-table tbody tr");

    /*
     * ==========================================================
     * REMARKS
     * ==========================================================
     */

    private static final By REMARKS_SECTION =
            By.cssSelector(".ov-remarks");

    /*
     * ==========================================================
     * MAIN VALIDATION
     * ==========================================================
     */

    public static void validateOrderScreen() {

        validateHeader();

        validateOrderDetails();

        validateOrderAttributes();

        validateOrderHierarchy();

        validateSnapshot();

        validateActivityTable();

        validateRemarksSection();
    }

    /*
     * ==========================================================
     * HEADER
     * ==========================================================
     */

    private static void validateHeader() {

        Assertion.assertTrue(
                Wait.isElementPresent(ORDER_TITLE),
                "Order title should be displayed");

        Assertion.assertTrue(
                Wait.isElementPresent(BACK_BUTTON),
                "Back button should be displayed");

        String title =
                Wait.waitForVisibility(ORDER_TITLE)
                        .getText()
                        .trim();

        Assertion.assertTrue(
                title.contains("DELO"),
                "Order title should contain DELO order number");
    }

    /*
     * ==========================================================
     * ORDER DETAILS
     * ==========================================================
     */

    private static void validateOrderDetails() {

        validateNotBlank(
                ORDER_TYPE,
                "Order Type");

        validateNotBlank(
                SUB_TYPE,
                "Sub Type");

        validateNotBlank(
                SUB_SUB_TYPE,
                "Sub Sub Type");

        String msisdn =
                Wait.waitForVisibility(MSISDN)
                        .getText()
                        .trim();

        Assertion.assertTrue(
                msisdn.matches("\\d{10}"),
                "MSISDN should be 10 digits");

        validateNotBlank(
                CHANNEL,
                "Channel");

        validateNotBlank(
                CIRCLE,
                "Circle");

        validateNotBlank(
                REASON,
                "Reason");
    }

    /*
     * ==========================================================
     * ORDER ATTRIBUTES
     * ==========================================================
     */

    private static void validateOrderAttributes() {

        List<WebElement> attributes =
                Wait.waitForVisibilityOfList(
                        ATTRIBUTE_FIELDS);

        Assertion.assertTrue(
                attributes.size() > 0,
                "Order Attribute section should contain records");

        for (WebElement field : attributes) {

            try {

                String label =
                        field.findElement(
                                By.className("ov-field-k"))
                                .getText()
                                .trim();

                String value =
                        field.findElement(
                                By.className("ov-field-v"))
                                .getText()
                                .trim();

                Assertion.assertFalse(
                        label.isBlank(),
                        "Attribute Name should not be empty");

                Assertion.assertNotNull(
                        value,
                        "Attribute Value should not be null");

            } catch (Exception ignored) {
            }
        }
    }

    /*
     * ==========================================================
     * ORDER HIERARCHY
     * ==========================================================
     */

    private static void validateOrderHierarchy() {

        validateNotBlank(
                ORDER_HIERARCHY_ID,
                "Hierarchy Order Id");

        validateNotBlank(
                ORDER_STATUS,
                "Order Status");
    }

    /*
     * ==========================================================
     * SNAPSHOT
     * ==========================================================
     */

    private static void validateSnapshot() {

        validateNotBlank(
                CREATED_ON,
                "Created On");

        validateNotBlank(
                CREATED_BY,
                "Created By");

        validateNotBlank(
                SOURCE,
                "Source");

        validateNotBlank(
                ACCOUNT,
                "Account");

        Assertion.assertTrue(
                Wait.isElementPresent(CURRENT_QUEUE),
                "Current Queue should be present");

        Assertion.assertTrue(
                Wait.isElementPresent(CURRENT_OWNER),
                "Current Owner should be present");
    }

    /*
     * ==========================================================
     * ACTIVITY TABLE
     * ==========================================================
     */

    private static void validateActivityTable() {

        List<WebElement> rows =
                Wait.waitForVisibilityOfList(
                        ACTIVITY_ROWS);

        Assertion.assertTrue(
                rows.size() > 0,
                "Activity table should contain data");

        for (WebElement row : rows) {

            List<WebElement> columns =
                    row.findElements(By.tagName("td"));

            Assertion.assertEquals(
                    columns.size(),
                    7,
                    "Activity row should contain 7 columns");

            for (WebElement column : columns) {

                String value =
                        column.getText().trim();

                Assertion.assertFalse(
                        value.isBlank(),
                        "Table value should not be blank");
            }
        }
    }

    /*
     * ==========================================================
     * REMARKS SECTION
     * ==========================================================
     */

    private static void validateRemarksSection() {

        Assertion.assertTrue(
                Wait.isElementPresent(REMARKS_SECTION),
                "Remarks section should be present");
    }

    /*
     * ==========================================================
     * COMMON VALIDATOR
     * ==========================================================
     */

    private static void validateNotBlank(
            By locator,
            String fieldName) {

        String value =
                Wait.waitForVisibility(locator)
                        .getText()
                        .trim();

        Assertion.assertNotNull(
                value,
                fieldName + " should not be null");

        Assertion.assertFalse(
                value.isBlank(),
                fieldName + " should not be blank");
    }
}

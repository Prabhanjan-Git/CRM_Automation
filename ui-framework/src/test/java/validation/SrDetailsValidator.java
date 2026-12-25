package validation;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import core.Assertion;
import core.Wait;

public class SrDetailsValidator {

    /*
     * ===========================
     * SR HEADER
     * ===========================
     */

    private static final By SR_NUMBER =
            By.cssSelector(".srv5-main-srno");

    private static final By CUSTOMER_NAME =
            By.xpath("//span[contains(.,'Customer Name')]/strong");

    private static final By MSISDN =
            By.xpath("//span[contains(.,'MSISDN')]/strong");

    private static final By STATUS =
            By.cssSelector(".srv5-status-value");

    private static final By PRIORITY =
            By.cssSelector(".srv5-priority-value");

    private static final By SEVERITY =
            By.cssSelector(".srv5-severity-value");

    /*
     * ===========================
     * SR DETAILS
     * ===========================
     */

    private static final By CATEGORY =
            By.xpath("//div[text()='Category']/following-sibling::div");

    private static final By TYPE =
            By.xpath("//div[text()='Type']/following-sibling::div");

    private static final By SUB_TYPE =
            By.xpath("//div[text()='Sub-Type']/following-sibling::div");

    private static final By SUB_SUB_TYPE =
            By.xpath("//div[text()='Sub-SubType']/following-sibling::div");

    /*
     * ===========================
     * ATTRIBUTES
     * ===========================
     */

    private static final By ATTRIBUTE_FIELDS =
            By.cssSelector(".srv5-attribute-field");

    /*
     * ===========================
     * SR INFO
     * ===========================
     */

    private static final By CREATED_DATE =
            By.xpath("//div[text()='Created Date']/following-sibling::div");

    private static final By CREATED_BY =
            By.xpath("//div[text()='Created By User Name']/following-sibling::div");

    private static final By SOURCE =
            By.xpath("//div[text()='Source']/following-sibling::div");

    /*
     * ===========================
     * ACTIVITY LOG
     * ===========================
     */

    private static final By ACTIVITY_ROWS =
            By.cssSelector(".srv5-history-table tbody tr");

    /*
     * ===========================
     * PUBLIC VALIDATION
     * ===========================
     */

    public static void validateSrScreen() {

        validateHeader();

        validateSrDetails();

        validateAttributes();

        validateSrInfo();

        validateActivityLog();
    }

    /*
     * ===========================
     * HEADER VALIDATION
     * ===========================
     */

    private static void validateHeader() {

        String srNumber =
                Wait.waitForVisibility(SR_NUMBER).getText().trim();

        Assertion.assertTrue(
                srNumber.startsWith("DELS"),
                "SR Number should start with DELS");

        validateNotBlank(
                CUSTOMER_NAME,
                "Customer Name");

        String msisdn =
                Wait.waitForVisibility(MSISDN)
                        .getText()
                        .trim();

        Assertion.assertTrue(
                msisdn.matches("\\d{10}"),
                "MSISDN should be 10 digits");

        validateNotBlank(
                STATUS,
                "Status");

        validateNotBlank(
                PRIORITY,
                "Priority");

        validateNotBlank(
                SEVERITY,
                "Severity");
    }

    /*
     * ===========================
     * SR DETAILS
     * ===========================
     */

    private static void validateSrDetails() {

        validateNotBlank(
                CATEGORY,
                "Category");

        validateNotBlank(
                TYPE,
                "Type");

        validateNotBlank(
                SUB_TYPE,
                "Sub Type");

        validateNotBlank(
                SUB_SUB_TYPE,
                "Sub Sub Type");
    }

    /*
     * ===========================
     * ATTRIBUTE SECTION
     * ===========================
     */

    private static void validateAttributes() {

        List<WebElement> attributes =
                Wait.waitForVisibilityOfList(
                        ATTRIBUTE_FIELDS);

        Assertion.assertTrue(
                attributes.size() > 0,
                "Attributes should be available");

        for (WebElement attribute : attributes) {

            String label =
                    attribute.findElement(
                            By.className("srv5-field-label"))
                            .getText()
                            .trim();

            String value =
                    attribute.findElement(
                            By.className("srv5-field-value"))
                            .getText()
                            .trim();

            Assertion.assertFalse(
                    label.isEmpty(),
                    "Attribute Label should not be empty");

            Assertion.assertFalse(
                    value.isEmpty(),
                    "Attribute Value should not be empty");
        }
    }

    /*
     * ===========================
     * SR INFO
     * ===========================
     */

    private static void validateSrInfo() {

        validateNotBlank(
                CREATED_DATE,
                "Created Date");

        validateNotBlank(
                CREATED_BY,
                "Created By");

        validateNotBlank(
                SOURCE,
                "Source");
    }

    /*
     * ===========================
     * ACTIVITY LOG
     * ===========================
     */

    private static void validateActivityLog() {

        List<WebElement> rows =
                Wait.waitForVisibilityOfList(
                        ACTIVITY_ROWS);

        Assertion.assertTrue(
                rows.size() > 0,
                "Activity Log should contain records");

        for (WebElement row : rows) {

            String event =
                    row.findElement(
                            By.xpath("./td[1]"))
                            .getText()
                            .trim();

            String details =
                    row.findElement(
                            By.xpath("./td[2]"))
                            .getText()
                            .trim();

            String actionedBy =
                    row.findElement(
                            By.xpath("./td[3]"))
                            .getText()
                            .trim();

            String actionedOn =
                    row.findElement(
                            By.xpath("./td[4]"))
                            .getText()
                            .trim();

            Assertion.assertFalse(
                    event.isEmpty(),
                    "Event should not be blank");

            Assertion.assertFalse(
                    details.isEmpty(),
                    "Event Details should not be blank");

            Assertion.assertFalse(
                    actionedBy.isEmpty(),
                    "Actioned By should not be blank");

            Assertion.assertFalse(
                    actionedOn.isEmpty(),
                    "Actioned On should not be blank");
        }
    }

    /*
     * ===========================
     * COMMON METHOD
     * ===========================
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
                value.isEmpty(),
                fieldName + " should not be empty");
    }
}

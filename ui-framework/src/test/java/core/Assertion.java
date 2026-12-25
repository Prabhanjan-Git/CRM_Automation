package core;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import model.Result;
import utils.LoggerUtils;

public class Assertion {

    /**
     * Validates that the given condition evaluates to true.
     *
     * @param condition
     *        condition to validate
     * @param message
     *        validation message used for logging and assertion failure
     */
    public static void assertTrue(boolean condition, String message) {

        if (condition) {
            LoggerUtils.info("Assertion Passed: " + message);
        } else {
            LoggerUtils.error("Assertion Failed: " + message);
        }

        Assert.assertTrue(condition, message);
    }

    /**
     * Validates that the given condition evaluates to false.
     *
     * @param condition
     *        condition to validate
     * @param message
     *        validation message used for logging and assertion failure
     */
    public static void assertFalse(boolean condition, String message) {

        if (!condition) {
            LoggerUtils.info("Assertion Passed: " + message);
        } else {
            LoggerUtils.error("Assertion Failed: " + message);
        }

        Assert.assertFalse(condition, message);
    }

    /**
     * Validates that actual and expected values are equal.
     *
     * @param actual
     *        actual value
     * @param expected
     *        expected value
     * @param message
     *        validation message used for logging and assertion failure
     */
    public static void assertEquals(
            String actual,
            String expected,
            String message) {

        if (expected == null ? actual == null : expected.equals(actual)) {
            LoggerUtils.info("Assertion Passed: " + message);
        } else {
            LoggerUtils.error(
                    "Assertion Failed: "
                            + message
                            + " | Actual=[" + actual + "]"
                            + " | Expected=[" + expected + "]");
        }

        Assert.assertEquals(actual, expected, message);
    }

    /**
     * Validates that actual and expected values are equal.
     *
     * @param actual
     *        actual value
     * @param expected
     *        expected value
     * @param message
     *        validation message used for logging and assertion failure
     */
    public static void assertEquals(
            Object actual,
            Object expected,
            String message) {

        if (expected == null ? actual == null : expected.equals(actual)) {
            LoggerUtils.info("Assertion Passed: " + message);
        } else {
            LoggerUtils.error(
                    "Assertion Failed: "
                            + message
                            + " | Actual=[" + actual + "]"
                            + " | Expected=[" + expected + "]");
        }

        Assert.assertEquals(actual, expected, message);
    }

    /**
     * Performs a soft assertion on two string values.
     *
     * @param actual
     *        actual value
     * @param expected
     *        expected value
     * @param message
     *        validation message used for logging and assertion failure
     */
    public static void softAssertEquals(
            String actual,
            String expected,
            String message) {

        SoftAssert softAssert = new SoftAssert();

        if (expected == null ? actual == null : expected.equals(actual)) {
            LoggerUtils.info("Soft Assertion Passed: " + message);
        } else {
            LoggerUtils.error(
                    "Soft Assertion Failed: "
                            + message
                            + " | Actual=[" + actual + "]"
                            + " | Expected=[" + expected + "]");
        }

        softAssert.assertEquals(actual, expected, message);
    }

    /**
     * Validates that the provided object is not null.
     *
     * @param object
     *        object to validate
     * @param message
     *        validation message used for logging and assertion failure
     */
    public static void assertNotNull(
            Object object,
            String message) {

        if (object != null) {
            LoggerUtils.info("Assertion Passed: " + message);
        } else {
            LoggerUtils.error("Assertion Failed: " + message);
        }

        Assert.assertNotNull(object, message);
    }

    /**
     * Validates a successful result response.
     *
     * @param result
     *        result object to validate
     */
    public static void validateResultSuccess(Result result) {

        assertTrue(
                result.getStatus(),
                "Result status validated successfully");

        assertNotNull(
                result.getValue(),
                "Result value generated successfully");

        LoggerUtils.info(
                "Validation Passed. ID: " + result.getValue());
    }

    /**
     * Validates duplicate-check response.
     *
     * @param result
     *        result object to validate
     */
    public static void validateDuplicate(Result result) {

        assertTrue(
                result.getStatus(),
                "Duplicate validation completed successfully");

        LoggerUtils.info(
                "Duplicate validation passed");
    }

    private Assertion() {
        // Utility class
    }
}

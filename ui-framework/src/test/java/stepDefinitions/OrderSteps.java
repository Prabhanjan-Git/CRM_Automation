package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.OrderPage;
import java.time.Duration;

import db.OmOrderVerifier;
import model.OmOrderRecord;
import utils.ScenarioContext;
import core.LoggerUtils;

public class OrderSteps {

    private final OrderPage orderPage =
            new OrderPage();

    @When("User opens Order tab")
    public void user_opens_order_tab() {

        orderPage.openOrderTab();
    }

    @Then("Created IR Purge order should be displayed in Order tab")
    public void created_ir_purge_order_should_be_displayed() {

        Assert.assertTrue(
                orderPage
                        .isCreatedIrPurgeOrderDisplayed(),
                "Created IR Purge order was not displayed "
                        + "in the Order tab"
        );
    }

    @When("User opens created IR Purge order details")
    public void user_opens_created_ir_purge_order_details() {

        orderPage
                .openCreatedIrPurgeOrderDetails();
    }

    @Then("Created IR Purge order details should be correct")
    public void created_ir_purge_order_details_should_be_correct() {

        Assert.assertTrue(
                orderPage
                        .validateCreatedIrPurgeOrderDetails(),
                "Created IR Purge order details "
                        + "did not match the expected values"
        );
    }

    @Then("User closes created IR Purge order details")
    public void user_closes_created_ir_purge_order_details() {

        orderPage
                .closeCreatedIrPurgeOrderDetails();
    }
    @Then("Created IR Purge Order ID should exist in OM order table")
    public void created_ir_purge_order_id_should_exist_in_om_order_table() {

        String expectedOrderId =
                ScenarioContext.getOrderId();

        OmOrderRecord order =
                OmOrderVerifier.waitForOrder(
                        expectedOrderId,
                        Duration.ofSeconds(60),
                        Duration.ofSeconds(3)
                );

        Assert.assertNotNull(
                order,
                "Created IR Purge order was not found "
                        + "in ordermanagement.om_ord"
        );

        Assert.assertEquals(
                order.getOrderId(),
                expectedOrderId,
                "OM Order ID in database did not match "
                        + "the Order ID captured from CRM"
        );
    }
    @Then("Created IR Purge order database audit fields should be available")
    public void created_ir_purge_order_database_audit_fields_should_be_available() {

        String expectedOrderId =
                ScenarioContext.getOrderId();

        String expectedMsisdn =
                ScenarioContext.getSearchedMsisdn();

        OmOrderRecord order =
                OmOrderVerifier.waitForOrder(
                        expectedOrderId,
                        Duration.ofSeconds(60),
                        Duration.ofSeconds(3)
                );

        Assert.assertEquals(
                order.getOrderId(),
                expectedOrderId,
                "Database Order ID did not match "
                        + "the generated OM Order ID"
        );

        Assert.assertEquals(
                order.getMsisdn(),
                expectedMsisdn,
                "Database MSISDN did not match "
                        + "the searched customer"
        );

        Assert.assertNotNull(
                order.getCreatedOn(),
                "Created On was not populated "
                        + "for the OM order"
        );

        Assert.assertTrue(
                order.getCreatedBy() != null
                        && !order.getCreatedBy().isBlank(),
                "Created By was not populated "
                        + "for the OM order"
        );

        Assert.assertTrue(
                order.getStatus() != null
                        && !order.getStatus().isBlank(),
                "Order status was not populated "
                        + "in ordermanagement.om_ord"
        );

        LoggerUtils.info(
                "OM order audit validation passed"
                        + " | Order ID matched: true"
                        + " | MSISDN matched: true"
                        + " | Created On available: true"
                        + " | Created By available: true"
                        + " | Status available: true"
        );
    }
    @Then("Created IR Purge order database attributes should be correct")
    public void created_ir_purge_order_database_attributes_should_be_correct() {

        String expectedOrderId =
                ScenarioContext.getOrderId();

        OmOrderRecord order =
                OmOrderVerifier.waitForOrder(
                        expectedOrderId,
                        Duration.ofSeconds(60),
                        Duration.ofSeconds(3)
                );

        boolean completedStatus =
                "Completed".equalsIgnoreCase(
                        order.getStatus()
                );

        boolean channelAvailable =
                order.getChannelId() != null
                        && !order.getChannelId().isBlank();

        boolean correlationAvailable =
                order.getCorrelationId() != null
                        && !order.getCorrelationId().isBlank();

        Assert.assertTrue(
                completedStatus,
                "IR Purge order database status was not Completed"
                        + " | Actual status: "
                        + order.getStatus()
        );

        Assert.assertTrue(
                channelAvailable,
                "Channel ID was unavailable "
                        + "for the IR Purge order"
        );

        Assert.assertTrue(
                correlationAvailable,
                "Correlation ID was unavailable "
                        + "for the IR Purge order"
        );

        LoggerUtils.info(
                "IR Purge database order-attribute validation passed"
                        + " | Completed status: "
                        + completedStatus
                        + " | Channel available: "
                        + channelAvailable
                        + " | Correlation ID available: "
                        + correlationAvailable
        );
    }

}

package stepdefinitions;

import org.junit.Assert;

import clients.GetResourceClient;
import core.AuthTokenManager;
import core.GetResourceContext;
import core.ResponseBuilder;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import io.restassured.response.Response;
import utils.LoggerUtils;

public class GetResourceSteps {

    private final GetResourceClient getResourceClient =
            new GetResourceClient();

    @Given("IMS authentication is successful")
    public void imsAuthenticationIsSuccessful() {

        String accessToken =
                AuthTokenManager.getAccessToken();

        Assert.assertNotNull(
                "IMS OAuth access token is null",
                accessToken
        );

        Assert.assertFalse(
                "IMS OAuth access token is blank",
                accessToken.trim().isEmpty()
        );

        LoggerUtils.info(
                "IMS authentication validated"
                        + " | Access token available: true"
        );
    }

    @When("user invokes IMS GetResource using {string} for type {string} and resource value {string}")
    public void invokeGetResource(
            String payloadFile,
            String resourceType,
            String resourceValue) {

        Allure.epic("IMS API");
        Allure.feature("GetResource");

        getResourceClient.getResource(
                payloadFile,
                resourceType,
                resourceValue
        );
    }

    @Then("GetResource HTTP status should be {int}")
    public void verifyHttpStatus(
            int expectedStatusCode) {

        Response response =
                ResponseBuilder.getResponse();

        Assert.assertEquals(
                "Unexpected GetResource HTTP status."
                        + "\nResponse:\n"
                        + response.asPrettyString(),
                expectedStatusCode,
                response.getStatusCode()
        );
    }

    @Then("GetResource response should not be empty")
    public void verifyResponseNotEmpty() {

        String responseBody =
                ResponseBuilder.getResponse()
                        .asString();

        Assert.assertNotNull(
                "GetResource response is null",
                responseBody
        );

        Assert.assertFalse(
                "GetResource response is empty",
                responseBody.trim().isEmpty()
        );
    }

    @Then("GetResource response transaction ID should match the request")
    public void verifyTransactionId() {

        String expectedTransactionId =
                GetResourceContext
                        .getTransactionId();

        String actualTransactionId =
                ResponseBuilder.getResponse()
                        .jsonPath()
                        .getString(
                                "transactionId"
                        );

        Assert.assertNotNull(
                "GetResource response transactionId is null",
                actualTransactionId
        );

        Assert.assertEquals(
                "GetResource response transactionId "
                        + "does not match the request",
                expectedTransactionId,
                actualTransactionId
        );
    }

    @Then("GetResource response type should be {string}")
    public void verifyResourceType(
            String expectedType) {

        String actualType =
                ResponseBuilder.getResponse()
                        .jsonPath()
                        .getString("'@type'");

        Assert.assertNotNull(
                "GetResource response @type is null",
                actualType
        );

        Assert.assertEquals(
                "Unexpected GetResource response @type",
                expectedType,
                actualType
        );
    }

    @Then("GetResource resource ID should not be empty")
    public void verifyResourceId() {

        String resourceId =
                ResponseBuilder.getResponse()
                        .jsonPath()
                        .getString("resourceId");

        Assert.assertNotNull(
                "GetResource resourceId is null",
                resourceId
        );

        Assert.assertFalse(
                "GetResource resourceId is empty",
                resourceId.trim().isEmpty()
        );
    }

    @Then("GetResource resource status should not be empty")
    public void verifyResourceStatus() {

        String resourceStatus =
                ResponseBuilder.getResponse()
                        .jsonPath()
                        .getString("resourceStatus");

        Assert.assertNotNull(
                "GetResource resourceStatus is null",
                resourceStatus
        );

        Assert.assertFalse(
                "GetResource resourceStatus is empty",
                resourceStatus.trim().isEmpty()
        );
    }

    @Then("GetResource usage state should not be empty")
    public void verifyUsageState() {

        String usageState =
                ResponseBuilder.getResponse()
                        .jsonPath()
                        .getString("usageState");

        Assert.assertNotNull(
                "GetResource usageState is null",
                usageState
        );

        Assert.assertFalse(
                "GetResource usageState is empty",
                usageState.trim().isEmpty()
        );
    }

    @Then("GetResource response time should be less than {long} milliseconds")
    public void verifyResponseTime(
            long maximumTime) {

        long actualTime =
                ResponseBuilder.getResponse()
                        .getTime();

        Assert.assertTrue(
                "Expected GetResource response below "
                        + maximumTime
                        + " ms, but actual was "
                        + actualTime
                        + " ms",
                actualTime < maximumTime
        );
    }
}

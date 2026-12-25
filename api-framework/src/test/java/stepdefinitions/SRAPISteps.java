package stepdefinitions;

import clients.SRClient;
import core.ResponseBuilder;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.Assert;

public class SRAPISteps {

    private final SRClient srClient = new SRClient();

    @When("SR details are fetched using {string} and SR number {string}")
    public void sr_details_are_fetched_using_and_sr_number(
            String payloadFile,
            String srNumber) {

        srClient.getSRDetails(
                payloadFile,
                srNumber
        );
    }

//    @Then("the latest API HTTP status should be {int}")
//    public void the_latest_api_http_status_should_be(
//            int expectedStatusCode) {
//
//        Response response =
//                ResponseBuilder.getResponse();
//
//        Assert.assertEquals(
//                "Unexpected HTTP status.\nResponse:\n"
//                        + response.asPrettyString(),
//                expectedStatusCode,
//                response.getStatusCode()
//        );
//    }

    @Then("response field {string} should equal {string}")
    public void response_field_should_equal(
            String jsonPath,
            String expectedValue) {

        Response response =
                ResponseBuilder.getResponse();

        String actualValue =
                response.jsonPath()
                        .getString(jsonPath);

        Assert.assertEquals(
                "Value mismatch for path: "
                        + jsonPath,
                expectedValue,
                actualValue
        );
    }

    @Then("response field {string} should not be empty")
    public void response_field_should_not_be_empty(
            String jsonPath) {

        Response response =
                ResponseBuilder.getResponse();

        String actualValue =
                response.jsonPath()
                        .getString(jsonPath);

        Assert.assertNotNull(
                "Value is null for path: "
                        + jsonPath,
                actualValue
        );

        Assert.assertFalse(
                "Value is empty for path: "
                        + jsonPath,
                actualValue.trim().isEmpty()
        );
    }
}

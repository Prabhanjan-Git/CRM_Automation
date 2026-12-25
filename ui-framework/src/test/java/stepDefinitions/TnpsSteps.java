package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.TnpsPage;

public class TnpsSteps {

    private final TnpsPage tnpsPage =
            new TnpsPage();

    @Then("TNPS card should be displayed on the main page")
    public void tnps_card_should_be_displayed_on_the_main_page() {

        Assert.assertTrue(
                tnpsPage.isTnpsCardDisplayed(),
                "TNPS card was not displayed "
                        + "on the main page"
        );
    }

    @When("User opens TNPS View Details")
    public void user_opens_tnps_view_details() {

        tnpsPage.openTnpsViewDetails();
    }

    @Then("TNPS Overview popup should be displayed")
    public void tnps_overview_popup_should_be_displayed() {

        Assert.assertTrue(
                tnpsPage
                        .isTnpsOverviewPopupDisplayed(),
                "TNPS Overview popup was not displayed"
        );
    }

    @Then("TNPS overview metric details should be logged")
    public void tnps_overview_metric_details_should_be_logged() {

        /*
         * Logging only.
         * No assertion is performed against the values.
         */
        tnpsPage.logTnpsOverviewDetails();
    }

    @When("User closes TNPS Overview popup")
    public void user_closes_tnps_overview_popup() {

        tnpsPage.closeTnpsOverviewPopup();
    }

    @Then("TNPS Overview popup should be closed")
    public void tnps_overview_popup_should_be_closed() {

        Assert.assertTrue(
                tnpsPage
                        .isTnpsOverviewPopupClosed(),
                "TNPS Overview popup was not closed"
        );
    }
}

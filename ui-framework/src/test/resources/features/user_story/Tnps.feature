@login
@regression
@tnps
Feature: TNPS Dashboard

  @smoke @tnps_visibility @tnps_overview
  Scenario: Verify TNPS card and overview details are displayed on the main page
    Then TNPS card should be displayed on the main page
    When User opens TNPS View Details
    Then TNPS Overview popup should be displayed
    And TNPS overview metric details should be logged
    When User closes TNPS Overview popup
    Then TNPS Overview popup should be closed

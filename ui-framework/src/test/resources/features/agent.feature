Feature: Agent Landing Screen

  Scenario: Verify agent details shown on dashboard
    Then Agent details should be displayed


  @smoke
  Scenario: Verify User can able to search details by entering valid number
    When User search a number by entering valid number
    Then user can view the details

  Scenario: Bulk file upload
    When User clicks on admin page 2
    Then User click on Bulk and Bulk SR Creation
    And Click on Browse and upload the excel file

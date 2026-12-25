Feature: Sanity Testcases

  Scenario: To verify file uploaded is matching with file uploaded at scroller configuration
    Given User clicks on admin module
    Then User navigates to admin module
    And User navigates to Scroller Message Configuration
    Then User uploads Scroller file
    And User clicks on Upload button
    When is Modal is Displayed
    And User go to checker view and checks file
    Then Check uploaded file
    And User navigates to Checker view
    Then User search for uploaded file
    And User approves uploaded file
    Then User saves and success pop-up displays
    And User navigates to Scroller view
    Then User verifies message displayed

  Scenario: Verify Consent Management module and its options are  working properly, 1.ENQUIRY
    Given User clicks on admin module
    Then User navigates to admin module
    And User navigates to Consent Configuration
    When User fills Consent Configuration form
    Then is Consent created

  @Current
  Scenario: Verify Consent Management module and its options are  working properly, 1.REQUEST
    Given User clicks on admin module
    Then User navigates to admin module
    And User navigates to Consent Configuration
    When User fills Consent Configuration form for REQUEST
    Then is Consent created

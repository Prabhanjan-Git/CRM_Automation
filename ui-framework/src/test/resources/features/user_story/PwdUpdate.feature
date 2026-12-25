@login
@regression
@pwd_update
Feature: PWD Update Guided Journey

  @smoke @mcd_001 @document_upload
  Scenario: Verify upload section is shown on PWD Update SR form with configured document rules
    When User searches customer using test data "pwdUpdate.consumer_customer"
    Then Different Circle popup should be displayed and user clicks OK
    Then User is on customer 360 view

    When User searches for Update Profile guided journey using "upda"
    And User selects Update Profile from search suggestions
    Then Update Profile guided journey options should be displayed

    When User opens PWD Update guided journey
    And User answers Yes to all PWD Update security questions
    Then PWD Category Change request form should be displayed

    When User selects PwD Flag as "Y"
    And User selects Type of Disability as "deaf"
    And User enters Percentage of Disability as "45"
    And User enters the searched customer number as Calling Contact number

    Then PWD document upload section should be displayed
    And PWD document upload configuration should be logged

    When User chooses document "Valid.pdf" for PWD upload
    And User uploads the selected PWD document
    Then Uploaded PWD document "Valid.pdf" should be displayed
    And PWD Update Submit button should be enabled
    When User submits the PWD Update request

@api @ims @get_resource @regression
Feature: IMS GetResource API

  @smoke @positive @authentication
  Scenario: Verify IMS GetResource API is invoked after successful authentication
    Given IMS authentication is successful
    When user invokes IMS GetResource using "getResource.json" for type "MSISDN" and resource value "9878529179"
    Then GetResource HTTP status should be 200
    And GetResource response should not be empty
    And GetResource response transaction ID should match the request
    And GetResource response type should be "MSISDN"
    And GetResource resource ID should not be empty
    And GetResource resource status should not be empty
    And GetResource usage state should not be empty
    And GetResource response time should be less than 10000 milliseconds

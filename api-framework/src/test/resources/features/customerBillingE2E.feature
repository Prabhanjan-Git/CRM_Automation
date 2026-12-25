@api @crm @customerBillingE2E
Feature: Customer and Billing Account end-to-end workflow

  @smoke @positive
  Scenario: Create a customer and create a billing account for that customer
    When a customer is created using "createCustomer.json"
    Then the latest API HTTP status should be 201
    And the created customer ID should be captured
    When a billing account is created for the customer using "createBillingAccount.json"
    Then the latest API HTTP status should be 200
    And the latest API response time should be below 10000 milliseconds

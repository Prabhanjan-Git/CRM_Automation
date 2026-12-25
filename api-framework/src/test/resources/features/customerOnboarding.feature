@customerOnboardingV2
Feature: Customer Onboarding

  Scenario: Create customer onboarding successfully

    When customer onboarding is created using "createCustomerOnboardingV2.json"

    Then the latest API HTTP status should be 200

    And the latest API response time should be below 30000 milliseconds

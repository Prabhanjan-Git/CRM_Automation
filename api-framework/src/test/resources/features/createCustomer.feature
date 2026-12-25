@api @crm @createCustomer @customerSegmentation
Feature: Validates customer type and customer subtype through the
  createCustomer API. CRM UI and database validations are
  excluded from the current automation scope.

  @smoke @positive
  Scenario: Create a customer successfully
    When user creates a customer using "createCustomer.json"
    Then create customer HTTP status should be 201
    And create customer response time should be less than 10000 milliseconds

  @positive @customerType @TC_SEG_POS_001
  Scenario: Create customer with valid customer type I
    When customer is created using "createCustomer.json" with customer type "I" and subtype "SOL"
    Then create customer API should be successful
    And created customer ID should be available

  @negative @customerType @TC_SEG_POS_002
  Scenario: Reject invalid customer type AAABBB
    When customer is created using "createCustomer.json" with customer type "AAABBB" and subtype "SOL"
    Then create customer API should reject the request
    And segmentation business error code should not be empty
    And segmentation error description should not be empty
    And segmentation error should mention invalid input

  @positive @customerSubType @test1
  Scenario Outline: Create customer with a valid customer subtype
    When customer is created using "createCustomer.json" with customer type "I" and subtype "<customerSubType>"
    Then create customer API should be successful
    And created customer ID should be available
    When a billing account is created for the customer using "createBillingAccount.json"
    Then the latest API HTTP status should be 200
    When a subscriber is added using "addSubscriber.json"
    Then the latest API HTTP status should be 200
    And the latest API response time should be below 10000 milliseconds

    Examples:
      | testCaseId     | customerSubType |
      | TC_SEG_POS_003 | IDII            |
      | TC_SEG_POS_004 | E               |
      | TC_SEG_POS_005 | I               |
      | TC_SEG_POS_006 | A               |
      | TC_SEG_POS_007 | E               |

  @negative @customerSubType @TC_SEG_POS_008
  Scenario: Reject blank customer subtype
    When customer is created using "createCustomer.json" with customer type "I" and subtype ""
    Then create customer API should reject the request
    And segmentation business error code should not be empty
    And segmentation error description should not be empty

  @negative @customerSubType @TC_SEG_POS_009
  Scenario: Reject invalid customer subtype AAABBB
    When customer is created using "createCustomer.json" with customer type "I" and subtype "AAABBB"
    Then create customer API should reject the request
    And segmentation business error code should not be empty
    And segmentation error description should not be empty
    And segmentation error should mention invalid input

  @regression @TC_SEG_POS_016 @TC_SEG_POS_017 @TC_SEG_POS_018 @TC_SEG_POS_019 @TC_SEG_POS_020
  Scenario Outline: Create customer with a valid customer subtype
    When customer is created using "createCustomer.json" with Service Class "<serviceClass>"
    Then create customer API should be successful
    And created customer ID should be available
    When a billing account is created for the customer using "createBillingAccount.json"
    Then the latest API HTTP status should be 200
    When a subscriber is added using "addSubscriber.json"
    Then the latest API HTTP status should be 200

    Examples:
      | testCaseId     | serviceClass |
      | TC_SEG_POS_016 | B            |
      | TC_SEG_POS_017 | G            |
      | TC_SEG_POS_018 | D            |
      | TC_SEG_POS_019 | P            |
      | TC_SEG_POS_020 | T            |
      | TC_SEG_POS_021 | JK           |

  @regression @marketingSegmentType @TC_SEG_POS_050 @TC_SEG_POS_051 @TC_SEG_POS_052 @TC_SEG_POS_053 @TC_SEG_POS_054
  Scenario Outline: Create Customer with valid or invalid Marketing Segment Type
    When customer is created using "createCustomer.json" with Marketing Segment Type "<marketingSegmentType>"
    Then the latest API HTTP status should be 201

    Examples:
      | testCaseId     | marketingSegmentType |
      | TC_SEG_POS_050 | E1                   |
      | TC_SEG_POS_051 | E2                   |
      | TC_SEG_POS_052 | E3                   |
      | TC_SEG_POS_053 | AAABBB               |
      | TC_SEG_POS_054 |                      |

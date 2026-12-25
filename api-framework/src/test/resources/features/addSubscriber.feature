@api @crm
Feature: Customer billing and subscriber E2E workflow

  @smoke @positive @customerBillingSubscriberE2E
  Scenario: Create customer, billing account and subscriber
    When a customer is created using "createCustomer.json"
    Then the latest API HTTP status should be 201
    And the created customer ID should be captured
    When a billing account is created for the customer using "createBillingAccount.json"
    Then the latest API HTTP status should be 200
    When a subscriber is added using "addSubscriber.json"
    Then the latest API HTTP status should be 200
    And the latest API response time should be below 10000 milliseconds

  @regression @subscriberType @positive @TC_SEG_POS_012 @TC_SEG_POS_013 @TC_SEG_POS_015
  Scenario: Create Subscriber with valid/invalid subsrciber type
    When a customer is created using "createCustomer.json"
    Then the latest API HTTP status should be 201
    And the created customer ID should be captured
    When a billing account is created for the customer using "createBillingAccount.json"
    Then the latest API HTTP status should be 200
    When subscriber is created using "addSubscriber.json" with subscriberType "<suscriberType>"
    Then the latest API HTTP status should be 200

    Examples:
      | testCaseId     | suscriberType |
      | TC_SEG_POS_012 | S             |
      | TC_SEG_POS_013 | ICS           |

  @sanity @regression @subscriberType @TC_SEG_POS_015
  Scenario: Create Subscriber with valid/invalid subsrciber type
    When a customer is created using "createCustomer.json"
    Then the latest API HTTP status should be 201
    And the created customer ID should be captured
    When a billing account is created for the customer using "createBillingAccount.json"
    Then the latest API HTTP status should be 200
    When subscriber is created using "addSubscriber.json" with subscriberType "<suscriberType>"
    Then the latest API HTTP status should be 400

    Examples:
      | testCaseId     | suscriberType |
      | TC_SEG_POS_015 |               |

  @regression @treatmentClass @TC_SEG_POS_24 @TC_SEG_POS_025 @TC_SEG_POS_026 @TC_SEG_POS_027 @TC_SEG_POS_028 @TC_SEG_POS_029 @TC_SEG_POS_030 @TC_SEG_POS_031
  Scenario: Create Subscriber with valid/invalid Treatement Class
    When a customer is created using "createCustomer.json"
    Then the latest API HTTP status should be 201
    And the created customer ID should be captured
    When a billing account is created for the customer using "createBillingAccount.json"
    Then the latest API HTTP status should be 200
    When subscriber is created using "addSubscriber.json" with Treatement class "<treatmentClass>"
    Then the latest API HTTP status should be 200

    Examples:
      | testCaseId     | treatmentClass |
      | TC_SEG_POS_024 | HNI            |
      | TC_SEG_POS_025 | VIP            |
      | TC_SEG_POS_026 | E              |
      | TC_SEG_POS_027 | FNT            |
      | TC_SEG_POS_028 | FNE            |
      | TC_SEG_POS_029 | N              |
      | TC_SEG_POS_030 | test           |
      | TC_SEG_POS_031 |                |

  @regression @priorityClass @TC_SEG_POS_032 @TC_SEG_POS_033 @TC_SEG_POS_034 @TC_SEG_POS_035 @TC_SEG_POS_036 @TC_SEG_POS_037 @TC_SEG_POS_038 @TC_SEG_POS_039 @TC_SEG_POS_040 @TC_SEG_POS_041 @TC_SEG_POS_042 @TC_SEG_POS_043
  Scenario Outline: Create Subscriber with valid/invalid Priority Class
    When a customer is created using "createCustomer.json"
    Then the latest API HTTP status should be 201
    And the created customer ID should be captured
    When a billing account is created for the customer using "createBillingAccount.json"
    Then the latest API HTTP status should be 200
    When subscriber is created using "addSubscriber.json" with Priority class "<priorityClass>"
    Then the latest API HTTP status should be 200

    Examples:
      | testCaseId     | priorityClass |
      | TC_SEG_POS_032 | IPSC          |
      | TC_SEG_POS_033 | IPPY          |
      | TC_SEG_POS_034 | IPHV          |
      | TC_SEG_POS_035 | IPFB          |
      | TC_SEG_POS_036 | IRII          |
      | TC_SEG_POS_037 | AAABBB        |
      | TC_SEG_POS_038 | AAABBB        |
      | TC_SEG_POS_039 | IHII          |
      | TC_SEG_POS_040 | AAABBB        |
      | TC_SEG_POS_041 | IPII          |
      | TC_SEG_POS_042 | AAABBB        |
      | TC_SEG_POS_043 |               |

 # @regression @creditLimitType @TC_SEG_POS_044 @TC_SEG_POS_045 @TC_SEG_POS_046 @TC_SEG_POS_047 @TC_SEG_POS_048 @TC_SEG_POS_049
  #Scenario Outline: Create Subscriber with valid or invalid Credit Limit Type
   # When a customer is created using "createCustomer.json"
    #Then the latest API HTTP status should be 201
    #jAnd the created customer ID should be captured
    #When a billing account is created for the customer using "createBillingAccount.json"
    #Then the latest API HTTP status should be 200
    #When subscriber is created using "addSubscriber.json" with Credit Limit Type "<creditLimitType>"
    #Then the latest API HTTP status should be 200

   # Examples:
 #     | testCaseId     | creditLimitType |
  #    | TC_SEG_POS_044 | PE              |
   #   | TC_SEG_POS_045 | P               |
    #  | TC_SEG_POS_046 | TE              |
     # | TC_SEG_POS_047 | F               |
      #| TC_SEG_POS_048 | AAABBB          |
      #| TC_SEG_POS_049 |                 |

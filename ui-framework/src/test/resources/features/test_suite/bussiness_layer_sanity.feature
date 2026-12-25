Feature: Sanity Suite

  @smoke @sanity @token
  Scenario: (8)Verify that the user is able to access and obtain a token
    And User enters a number and search it
    And User is on customer 360 view
    When User click on Token Button
    And Click on Get New Token
    Then Token number should display

  @smoke @sanity @enterprise_sr_history @sr_history_validation @sr_activity_log
  Scenario: Verify Enterprise Request SR creation, history, and activity log
    And User enters a number and search it
    And User is on customer 360 view
    And User opens Call Wrap up from Quick Links
    Then User Click on Add SR Button
    When User enters SR details with type "Enterprise", sub type "Request" and sub sub type "En Sb"
    And User Submit Details
    Then User Confirms the SR Creation
    And SR is Created
    When User opens SR History from Quick Links
    Then Created SR should be displayed in SR History
    When User opens created SR details
    Then SR Activity Log should display event details


  @smoke @sanity @enterprise_complaint_sr_creation
  Scenario: Verify that user is able to raise a new Enterprise Complaint SR
    And User enters a number and search it
    And User is on customer 360 view
    And User opens Call Wrap up from Quick Links
    Then User Click on Add SR Button
    When User enters SR details with type "Enterprise", sub type "Complaint" and sub sub type "En Sb comp"
    And User Submit Details
    Then User Confirms the SR Creation
    And SR is Created


  @smoke @sanity @interaction_sr_linkage @interaction_validation
  @sr_history_validation @sr_activity_log @mood_validation
  @TC_INT_POS_004 @TC_INT_POS_014 @TC_INT_POS_020 @TC_INT_POS_040
  Scenario: Verify Enterprise Request SR is linked with the current customer interaction
    And User enters a number and search it
    And User is on customer 360 view

    # Capture the latest interaction
    When User opens Interaction tab
    Then Interaction table should be displayed
    And Latest interaction record should be displayed
    And Latest interaction basic details should be valid
    And Latest interaction should be created within 10 minutes
    And Latest interaction should have user id
    And Latest interaction agent name should match logged in agent
    And Latest interaction id is captured for SR validation

    # Select customer mood and create Enterprise Request SR
    When User opens Call Wrap up from Quick Links
    And User selects customer mood as "Happy"
    Then Selected customer mood should be "Happy"

    When User Click on Add SR Button
    And User enters SR details with type "Enterprise", sub type "Request" and sub sub type "En Sb"
    And User Submit Details
    And User Confirms the SR Creation
    Then SR is Created

    # Validate SR History
    When User opens SR History from Quick Links
    Then Created SR should be displayed in SR History

    # Validate interaction linkage, customer mood, and Activity Log
    When User opens created SR details
    Then SR details interaction id should match captured interaction id
    #Following will be available when developed to display mood in SR details
    #And SR details customer mood should match selected customer mood
    Then SR details customer mood is checked when available
    And SR Activity Log should display event details


  @smoke @sanity @enterprise_sr_creation
  Scenario: Verify that user is able to raise a new Enterprise Request SR
    And User enters a number and search it
    And User is on customer 360 view
    And User opens Call Wrap up from Quick Links
    Then User Click on Add SR Button
    When User enters SR details with type "Enterprise", sub type "Request" and sub sub type "En Sb"
    And User Submit Details
    Then User Confirms the SR Creation
    And SR is Created


  @smoke @sanity @interaction @interaction_creation @interaction_validation
  Scenario: Verify interaction is automatically created when valid MSISDN is searched
    And User enters a number and search it
    And User is on customer 360 view
    When User opens Interaction tab
    Then Interaction table should be displayed
    And Latest interaction record should be displayed
    And Latest interaction basic details should be valid
    And Latest interaction should be created within 10 minutes
    And Latest interaction should have user id


  @smoke @sanity @sim_hlr @sim_details @puk_view @authentication
  @Smoke_TC01_PIN_PUK_View_Tab_Availability
  @Sanity_TC04_PIN_PUK_Positive_Security_Passed_View
  Scenario: Verify PIN PUK view option is available for an active customer after successful authentication
    When User searches customer using number "8716947509"
    Then User is on customer 360 view
    When User opens SIM and HLR tab
    And User opens SIM Details
    Then PUK1 View option should be displayed
    When User selects View for PUK1
    And User answers Yes to all SIM authentication questions
    Then PUK1 number should be displayed


  @positive @sanity @smoke @noLogin @TC_LOGIN_POS_001 @AO-REG-020
  @AO-REG-037 @AO-REG-103 @AO-REG-107 @AO-REG-202 @AO-REG-237
  Scenario: Verify an active Non-VIL user can log in with valid credentials
    Given user is on the CRM login page
    When user enters valid active user ID and password
    Then security question page should be displayed
    And a security question should be displayed
    When user enters the correct security answer
    Then user should be redirected to the CRM home page
    And Agent details should be displayed


  @smoke @sanity @regression @CustomerCommunicationAndNotification @CN-REG-046 @CN-REG-047 @CN-REG-057
  Scenario Outline: Verify that an authorized agent can access Customer Communication and view customer SMS/Email communication history
    Given User is on Customer360 Dashboard
    And User Access Communication Tab
    Then User access navigate to "<COMMUNICATION_MODE>"

    Examples:
      | Testcase ID      | COMMUNICATION_MODE |
      | TC_AGENT_OBN_001 | WHATSAPP           |
      | TC_AGENT_OBN_001 | SMS                |
      | TC_AGENT_OBN_001 | EMAIL              |

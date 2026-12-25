Feature: CRM Regression test suite


  @regression @CN-REG-002
  Scenario Outline: Verify template is fetched using Template ID and mode of communication
    Given User navigates to Notification Maker View
    And User is On Notification maker view
    Then User Search "<template_id>"

    Examples:
      | template_id |
      | temp_mrk    |


  @regression @CN-REG-010 @customerNotification
  Scenario Outline: Verify restricted HNI/VVIP communication visibility
    When User searches customer using "<MSISDN>"
    And User opens Customer Communication section
    Then Valid Agent can view communication of customer for "<MSISDN>"

    Examples:
      | MSISDN     |
      | 9878529179 |
      | 9496095942 |


  @smoke @customerCommunication @dateFilter @CN-REG-008 @regression
  Scenario: Filter customer communication records from three days ago to today
    Given User is on Customer360 Dashboard
    When user clicks the communication filter icon
    And user selects communication date range from 3 days ago to today
    Then the selected communication date range should be displayed correctly


  @smoke @interaction_creation @interaction_validation @regression
  @TC_INTERACTION_08 @TC_INT_POS_001 @TC_INT_POS_004 @TC_INT_POS_014
  Scenario: Verify interaction is automatically created for a valid MSISDN
    And User enters a number and search it
    And User is on customer 360 view
    When User opens Interaction tab
    Then Interaction table should be displayed
    And Latest interaction record should be displayed
    And Latest interaction basic details should be valid
    And Latest interaction should be created within 10 minutes
    And Latest interaction should have user id
    And Latest interaction agent name should match logged in agent


  @smoke @regression @mandatory_tagging_validation @TC_INT_NEG_002
  Scenario: Verify interaction submission is blocked without mandatory tagging
    And User enters a number and search it
    And User is on customer 360 view
    When User opens Call Wrap up from Quick Links
    And User attempts to submit interaction without mandatory tagging
    And User confirms ending the interaction
    Then Interaction submission should be blocked due to missing mandatory tagging


  @smoke @regression @mood_validation @happy_mood @sr_history_validation
  @TC_INT_POS_040
  Scenario: Verify Happy customer mood is retained in the created SR
    And User enters a number and search it
    And User is on customer 360 view

    # Select customer mood and create Enterprise Request SR
    When User opens Call Wrap up from Quick Links
    And User selects customer mood as "Happy"
    Then Selected customer mood should be "Happy"

    When User Click on Add SR Button
    And User enters SR details with type "Enterprise", sub type "Request" and sub sub type "En Sb"
    And User Submit Details
    And User Confirms the SR Creation
    Then SR is Created

    # Validate created SR in SR History
    When User opens SR History from Quick Links
    Then Created SR should be displayed in SR History

    When User opens created SR details
    #Following will be available when developed to display mood in SR details
    #And SR details customer mood should match selected customer mood
    Then SR details customer mood is checked when available


  @smoke @regression @sanity @interaction_sr_linkage @interaction_validation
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


  @smoke @regression @tagged_interaction_closure
  @interaction_sr_linkage @mandatory_tagging_validation
  @TC_INT_POS_003 @TC_INT_POS_020 @TC_INT_POS_036
  @TC_INT_POS_040 @TC_INT_NEG_002
  Scenario: Verify interaction can be ended after mandatory SR tagging
    And User enters a number and search it
    And User is on customer 360 view

    # Capture the interaction that will be tagged and ended
    When User opens Interaction tab
    Then Interaction table should be displayed
    And Latest interaction record should be displayed
    And Latest interaction basic details should be valid
    And Latest interaction should be created within 10 minutes
    And Latest interaction id is captured for SR validation

    # Verify interaction cannot end before mandatory tagging
    When User opens Call Wrap up from Quick Links
    And User attempts to submit interaction without mandatory tagging
    And User confirms ending the interaction
    Then Interaction submission should be blocked due to missing mandatory tagging

    # Create an SR to complete mandatory interaction tagging
    When User opens Call Wrap up from Quick Links
    And User selects customer mood as "Happy"
    Then Selected customer mood should be "Happy"

    When User Click on Add SR Button
    And User enters SR details with type "Enterprise", sub type "Request" and sub sub type "En Sb"
    And User Submit Details
    And User Confirms the SR Creation
    Then SR is Created

    # Validate the created SR before closing the interaction
    When User opens SR History from Quick Links
    Then Created SR should be displayed in SR History

    When User opens created SR details
    Then SR details interaction id should match captured interaction id
    #Following will be available when developed to display mood in SR details
    #And SR details customer mood should match selected customer mood
    Then SR details customer mood is checked when available
    And SR Activity Log should display event details

    # Close SR details and end the tagged interaction
    When User closes created SR details
    And User opens Call Wrap up from Quick Links
    And User submits the tagged interaction
    And User confirms ending the interaction
    Then User should be redirected to home page

    # Reopen Customer 360 and validate the captured interaction
    When User enters a number and search it
    And User is on customer 360 view
    And User opens Interaction tab
    Then Captured interaction should be ended successfully


  @smoke @regression @sanity @sim_hlr @sim_details @puk_view @authentication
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


  @smoke @sanity @regression @CustomerCommunicationAndNotification @TC_CUST_NTF_008 @CN-REG-016
  Scenario Outline: Verify notification is triggered and sent using configured customer preference, template and channel.
    Given User is on Customer360 Dashboard
    And User Access Communication Tab
    Then User access navigate to "SEND SMS"
    And User search template "temp_mrk"
    And Open Push SMS template
    When User enter template details and send sms
    Then template is populated in SMS tab


  @regression @sanity @CustomerCommunicationAndNotification @CN-REG-003 @CN-REG-018 @CN-REG-042
  Scenario: Verify dynamic parameters are populated in template
    Given User is on Customer360 Dashboard
    And User Access Communication Tab
    Then User access navigate to "SEND SMS"
    And User search template "OTP-SMS-EVENT"
    And Open Push SMS template
    Then dynamic parameter "OTP" with placeholder "%placeholder1%" should be displayed
    When user enters "876543" in dynamic parameter "OTP"
    Then SMS preview should contain "876543"
    And SMS preview should not contain "%placeholder1%"

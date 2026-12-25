Feature: CRM Smoke Testing

  @smoke @sanity @token
  Scenario: (8)Verify that the user is able to access and obtain a token
    And User enters a number and search it
    And User is on customer 360 view
    When User click on Token Button
    And Click on Get New Token
    Then Token number should display

  @smoke @customer_communication
  Scenario Outline: Verify customer communication history
    When User searches customer using "<MSISDN>"
    And User opens Customer Communication section
    Then SMS communication history should be displayed
    And Email communication history should be displayed

    Examples:
      | MSISDN     |
      | 9878529179 |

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

  @smoke @sr_configuration @nflc_configuration @checker_approval
  Scenario: Configure Enterprise Request SR as NFLC and approve it from checker view
    Given User clicks on admin module
    When User opens SR Configuration from Admin module
    And User opens SR Configuration setup page
    And User selects SR Category as "REQUEST"
    And User selects SR Type as "Enterprise"
    And User selects SR Sub Type as "Request"
    And User selects SR Sub Sub Type as "En Sb"
    And User selects FLC type as "NFLC"
    And User selects Is FLC Applicable as "No"
    And User enters Duplicate Check DFF Number as "1"
    And User adds NFLC details with state "Gujarat", primary queue "GUJ_SUCCESS_QUEUE", TAT "10", applicable value "No" and outcome "Closed"
    And User submits SR Configuration
    Then SR Configuration should be sent for approval successfully
    When User opens SR Configuration Checker View
    And User approves the recently created SR Configuration for category "REQUEST", type "Enterprise", sub type "Request" and sub sub type "En Sb"
    Then SR Configuration approval should be saved successfully

  @smoke @notification @TC_CUST_NTF_008
  Scenario: Verify notification trigger using configured template and channel
    Given User navigates to Notification Configuration screen
    When User creates notification template
    And User configures SMS WhatsApp and Email channels
    And User submits notification configuration
    Then Notification configuration should be saved successfully
    And Notification should be triggered for configured channels

  @smoke @sr_configuration @flc_configuration @checker_approval
  Scenario: Configure Enterprise Request SR as FLC and approve it from checker view
    Given User clicks on admin module
    When User opens SR Configuration from Admin module
    And User opens SR Configuration setup page
    And User selects SR Category as "REQUEST"
    And User selects SR Type as "Enterprise"
    And User selects SR Sub Type as "Request"
    And User selects SR Sub Sub Type as "En Sb"
    And User selects FLC type as "FLC"
    And User enters Duplicate Check DFF Number as "1"
    And User submits SR Configuration
    Then SR Configuration should be sent for approval successfully
    When User opens SR Configuration Checker View
    And User approves the recently created SR Configuration for category "REQUEST", type "Enterprise", sub type "Request" and sub sub type "En Sb"
    Then SR Configuration approval should be saved successfully

  @smoke @TC_AGENT_OBN_001 @CustomerCommunication
  Scenario Outline: Verify that an authorized agent can access Customer Communication and view customer SMS/Email communication history
    Given User is on Customer360 Dashboard
    And User Access Communication Tab
    Then User access navigate to "<COMMUNICATION_MODE>"

    Examples:
      | Testcase ID      | COMMUNICATION_MODE |
      | TC_AGENT_OBN_001 | WHATSAPP           |
      | TC_AGENT_OBN_001 | SMS                |
      | TC_AGENT_OBN_001 | EMAIL              |

  @smoke @TC_CUST_NTF_008 @CustomerNotification
  Scenario Outline: Verify notification is triggered and sent using configured customer preference, template and channel.
    Given User is on Customer360 Dashboard
    And User Access Communication Tab
    Then User access navigate to "SEND SMS"
    And User search template "temp_mrk"
    And Open Push SMS template
    When User enter template details and send sms
    Then template is populated in SMS tab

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

  @smoke @customerNotification @CN-REG-002
  Scenario: Verify template is fetched using Template ID and mode of communication
    Given User navigates to Notification Maker View
    And User is On Notification maker view
    Then User Search "<template_id>"

    Examples:
      | template_id |
      | temp_mrk    |

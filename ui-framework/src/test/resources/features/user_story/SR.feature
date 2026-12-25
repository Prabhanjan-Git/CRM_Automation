@login
@regression
@ServiceRequest
Feature: SR Feature Suites


  @xyz @smoke @mood_validation @happy_mood
  @TC_INT_POS_040
  Scenario: Verify Happy customer mood can be selected during Enterprise Request SR creation
    When User searches customer using test data "serviceRequest.happy_mood_customer"
    And User is on customer 360 view

    # Select and validate customer mood
    When User opens Call Wrap up from Quick Links
    And User selects customer mood as "Happy"
    Then Selected customer mood should be "Happy"

    # Create Enterprise Request SR
    When User Click on Add SR Button
    And User enters SR details with type "Enterprise", sub type "Request" and sub sub type "En Sb"
    And User Submit Details
    And User Confirms the SR Creation
    Then SR is Created


  @smoke @sanity
  @interaction_sr_linkage @interaction_validation
  @TC_INT_POS_004 @TC_INT_POS_014 @TC_INT_POS_020
  @demo
  Scenario: Verify Enterprise Request SR is linked with the current customer interaction
    When User searches customer using test data "serviceRequest.interaction_linkage_customer"
    And User is on customer 360 view

    # Capture the current interaction
    When User opens Interaction tab
    Then Interaction table should be displayed
    And Latest interaction record should be displayed
    And Latest interaction basic details should be valid
    And Latest interaction should be created within 10 minutes
    And Latest interaction should have user id
    And Latest interaction agent name should match logged in agent
    And Latest interaction id is captured for SR validation

    # Create Enterprise Request SR
    When User opens Call Wrap up from Quick Links
    And User selects customer mood as "Happy"
    Then Selected customer mood should be "Happy"

    When User Click on Add SR Button
    And User enters SR details with type "Enterprise", sub type "Request" and sub sub type "En Sb"
    And User Submit Details
    And User Confirms the SR Creation
    Then SR is Created

    # Validate interaction linkage
    When User opens SR History from Quick Links
    Then Created SR should be displayed in SR History

    When User opens created SR details
    Then SR details interaction id should match captured interaction id


  #Ensure Mandatory interaction tagging flag is on in database before running this test case
  @smoke @tagged_interaction_closure
  @mandatory_tagging_validation
  @TC_INT_POS_003 @TC_INT_POS_036 @TC_INT_NEG_002
  Scenario: Verify interaction can be ended after mandatory SR tagging
    When User searches customer using test data "serviceRequest.mandatory_tagging_customer"
    And User is on customer 360 view

    # Capture the interaction that will be closed
    When User opens Interaction tab
    Then Interaction table should be displayed
    And Latest interaction record should be displayed
    And Latest interaction basic details should be valid
    And Latest interaction should be created within 10 minutes
    And Latest interaction id is captured for SR validation

    # Confirm interaction closure is blocked without tagging
    When User opens Call Wrap up from Quick Links
    And User attempts to submit interaction without mandatory tagging
    And User confirms ending the interaction
    Then Interaction submission should be blocked due to missing mandatory tagging

    # Create an SR to satisfy mandatory tagging
    When User opens Call Wrap up from Quick Links
    And User selects customer mood as "Happy"
    Then Selected customer mood should be "Happy"

    When User Click on Add SR Button
    And User enters SR details with type "Enterprise", sub type "Request" and sub sub type "En Sb"
    And User Submit Details
    And User Confirms the SR Creation
    Then SR is Created

    # End the tagged interaction
    When User opens Call Wrap up from Quick Links
    And User submits the tagged interaction
    And User confirms ending the interaction
    Then User should be redirected to home page

    # Reopen Customer 360 and validate interaction closure
    When User searches the previously searched customer again
    And User is on customer 360 view
    And User opens Interaction tab
    Then Captured interaction should be ended successfully


  @smoke @sanity @enterprise_complaint_sr_creation
  Scenario: Verify Enterprise Complaint SR can be created successfully
    When User searches customer using test data "serviceRequest.enterprise_complaint_customer"
    And User is on customer 360 view
    And User opens Call Wrap up from Quick Links

    Then User Click on Add SR Button

    When User enters SR details with type "Enterprise", sub type "Complaint" and sub sub type "En Sb comp"
    And User Submit Details
    Then User Confirms the SR Creation
    And SR is Created


  @smoke @sr_configuration
  @nflc_configuration @checker_approval
  Scenario: Configure Enterprise Request SR as NFLC and approve it from Checker View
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
    And User adds NFLC details with state "Gujarat", primary queue "GUJ_SUCCESS_QUEUE", TAT "10", applicable value "No", outcome "Closed", allowed SLA extra hours "1" and maximum extension count "1"
    And User submits SR Configuration
    Then SR Configuration should be sent for approval successfully

    When User opens SR Configuration Checker View
    And User approves the recently created SR Configuration for category "REQUEST", type "Enterprise", sub type "Request" and sub sub type "En Sb"
    Then SR Configuration approval should be saved successfully


  @smoke @sr_configuration
  @flc_configuration @checker_approval
  Scenario: Configure Enterprise Request SR as FLC and approve it from Checker View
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


  @smoke @sanity @enterprise_sr_history
  @sr_history_validation @sr_details_validation @sr_activity_log
  Scenario: Verify Enterprise Request SR creation, history, details, and activity log
    When User searches customer using test data "serviceRequest.enterprise_request_customer"
    And User is on customer 360 view
    And User opens Call Wrap up from Quick Links

    Then User Click on Add SR Button

    When User enters SR details with type "Enterprise", sub type "Request" and sub sub type "En Sb"
    And User Submit Details
    Then User Confirms the SR Creation
    And SR is Created

    # Validate created SR in History
    When User opens SR History from Quick Links
    Then Created SR should be displayed in SR History
    And Created SR closure type should be "FLC"

    # Validate created SR details
    When User opens created SR details
    Then SR details should display type "Enterprise", sub type "Request" and sub sub type "En Sb"
    And SR status should be "Closed - Success"
    And SR source should be "CRM"
    And SR manual indicator should be displayed
    And SR Activity Log should display event details


  @negative @validation
  @sr @enquiry @mandatory_dff
  @ATC-SR-002
  Scenario: Verify enquiry SR submission is blocked when mandatory Sub-Sub-Type is blank
    When User searches customer using test data "serviceRequest.mandatory_dff_customer"
    And User is on customer 360 view

    When User opens Call Wrap up from Quick Links
    And User Click on Add SR Button
    And User enters enquiry SR details without mandatory Sub-Sub-Type
    And User attempts to submit SR with missing mandatory details
    Then SR submission should be blocked
    And mandatory Sub-Sub-Type validation should be displayed
    And Add SR modal should remain open


  @regression @integration
  @sr @enquiry @notification
  @ATC-SR-004
  Scenario: Verify SMS notification event is generated after Enquiry SR creation
    When User searches customer using test data "serviceRequest.enquiry_notification_customer"
    Then User is on customer 360 view

    # Create Enquiry SR
    When User opens Call Wrap up from Quick Links
    And User Click on Add SR Button
    And User enters SR details with type "Enterprise", sub type "Enquiry" and sub sub type "En Sb Enq"
    And User Submit Details
    And User Confirms the SR Creation
    Then SR is Created

	# Causing some issues with sms in database
    # Validate notification event in SIT database
    Then SMS notification audit should be created for the searched customer
    And SMS notification content should contain the created SR number
    And SMS notification outcome should match the SIT expectation


  @smoke @regression @integration
  @sr @complaint @sr_creation
  @interaction_sr_linkage @sr_history_validation
  @notification @ATC-SR-009
  Scenario: Verify Complaint SR creation, interaction linkage, and acknowledgement notification
    When User searches customer using test data "serviceRequest.complaint_notification_customer"
    Then User is on customer 360 view

    # Capture the interaction generated for this customer journey
    When User opens Interaction tab
    Then Interaction table should be displayed
    And Latest interaction record should be displayed
    And Latest interaction basic details should be valid
    And Latest interaction should be created within 10 minutes
    And Latest interaction should have user id
    And Latest interaction agent name should match logged in agent
    And Latest interaction id is captured for SR validation

    # Create Enterprise Complaint SR
    When User opens Call Wrap up from Quick Links
    And User Click on Add SR Button
    And User enters SR details with type "Enterprise", sub type "Complaint" and sub sub type "En Sb comp"
    And User Submit Details
    And User Confirms the SR Creation
    Then SR is Created

    # Validate Complaint SR persistence
    When User opens SR History from Quick Links
    Then Created SR should be displayed in SR History

    # Validate Complaint classification and interaction linkage
    When User opens created SR details
    Then SR details should display type "Enterprise", sub type "Complaint" and sub sub type "En Sb comp"
    And SR details interaction id should match captured interaction id

    # Validate acknowledgement notification in SIT
    Then SMS notification audit should be created for the searched customer
    And SMS notification content should contain the created SR number
    And SMS notification outcome should match the SIT expectation


  @smoke @sr_configuration
  @nflc_configuration @complaint_configuration @checker_approval
  Scenario: Configure Enterprise Complaint SR as NFLC and approve it from Checker View
    Given User clicks on admin module
    When User opens SR Configuration from Admin module
    And User opens SR Configuration setup page
    And User selects SR Category as "COMPLAINT"
    And User selects SR Type as "Enterprise"
    And User selects SR Sub Type as "Complaint"
    And User selects SR Sub Sub Type as "En Sb comp"
    And User selects FLC type as "NFLC"
    And User selects Is FLC Applicable as "No"
    And User enters Duplicate Check DFF Number as "1"
    And User adds NFLC details with state "Gujarat", primary queue "GUJ_SUCCESS_QUEUE", TAT "10", applicable value "No", outcome "Closed", allowed SLA extra hours "1" and maximum extension count "1"
    And User submits SR Configuration
    Then SR Configuration should be sent for approval successfully

    When User opens SR Configuration Checker View
    And User approves the recently created SR Configuration for category "COMPLAINT", type "Enterprise", sub type "Complaint" and sub sub type "En Sb comp"
    Then SR Configuration approval should be saved successfully


  @smoke @sr_configuration
  @flc_configuration @complaint_configuration @checker_approval
  Scenario: Configure Enterprise Complaint SR as FLC and approve it from Checker View
    Given User clicks on admin module
    When User opens SR Configuration from Admin module
    And User opens SR Configuration setup page
    And User selects SR Category as "COMPLAINT"
    And User selects SR Type as "Enterprise"
    And User selects SR Sub Type as "Complaint"
    And User selects SR Sub Sub Type as "En Sb comp"
    And User selects FLC type as "FLC"
    And User enters Duplicate Check DFF Number as "1"
    And User submits SR Configuration
    Then SR Configuration should be sent for approval successfully

    When User opens SR Configuration Checker View
    And User approves the recently created SR Configuration for category "COMPLAINT", type "Enterprise", sub type "Complaint" and sub sub type "En Sb comp"
    Then SR Configuration approval should be saved successfully

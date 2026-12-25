@login
@PinPuk
Feature: Pinpuk feature file


  @xyz @smoke @regression @sim_hlr @sim_details @puk_view @authentication
  Scenario: Verify One PIN PUK view option is available for an active customer after successful authentication
    When User searches customer using test data "pinPuk.single_puk_customer"
    Then User is on customer 360 view

    When User opens SIM and HLR tab
    And User opens SIM Details
    Then PUK1 View option should be displayed

    When User selects View for PUK1
    And User answers Yes to all SIM authentication questions
    Then PUK1 number should be displayed


  @xyz @demo @smoke @regression @sim_hlr @sim_details @all_pin_puk_view @authentication
  Scenario: Verify All PIN and PUK values are available for an active customer after successful authentication
    When User searches customer using test data "pinPuk.all_pin_puk_customer"
    Then User is on customer 360 view

	When User opens SIM and HLR tab
    And User opens SIM Details
    Then PUK1 View option should be displayed

    When User selects View for PUK1
    And User answers Yes to all SIM authentication questions
    Then all PIN and PUK numbers should be displayed


  @smoke @regression @sim_hlr @hlr @ir_purge
  @order_validation
  Scenario: Verify IR Purge OM Order ID is generated and stored in CRM Order details
    When User searches customer using test data "pinPuk.ir_purge_customer"
    Then User is on customer 360 view

    When User opens SIM and HLR tab
    And User opens HLR tab
    Then IR Purge button should be visible and enabled

    When User selects IR Purge
    And User submits the IR Purge order
    Then IR Purge order success message should be displayed
    And IR Purge Order ID should be captured
    And User closes the IR Purge confirmation popup

    When User opens Order tab
    Then Created IR Purge order should be displayed in Order tab

    When User opens created IR Purge order details
    Then Created IR Purge order details should be correct
    And User closes created IR Purge order details


  @smoke @regression @sim_hlr
  @pin_puk_sr @sr_history_validation
  Scenario: Verify PIN and PUK Service Request can be created and displayed in SR History
    When User searches customer using test data "pinPuk.service_request_customer"
    Then User is on customer 360 view

    When User opens Call Wrap up from Quick Links
    And User Click on Add SR Button
    And User enters PIN PUK SR details with enquiry type "Info related to PIN" and calling contact number from test data "pinPuk.calling_contact_number"
    And User Submit Details
    And User Confirms the SR Creation
    Then SR is Created

    When User opens SR History from Quick Links
    Then Created SR should be displayed in SR History

    When User opens created SR details
    And User closes created SR details


  @smoke @regression @sim_hlr @sim_details
  @all_pin_puk_view @authentication
  @pin_puk_sr @sr_history_validation
  Scenario: Verify all PIN PUK values and create a related Service Request
    When User searches customer using test data "pinPuk.service_request_customer"
    Then User is on customer 360 view

    # Authenticate the customer and reveal all PIN/PUK values
    When User opens SIM and HLR tab
    And User opens SIM Details
    Then PUK1 View option should be displayed

    When User selects View for PUK1
    And User answers Yes to all SIM authentication questions
    Then all PIN and PUK numbers should be displayed

    # Create a PIN/PUK-related Service Request
    When User opens Call Wrap up from Quick Links
    And User Click on Add SR Button
    And User enters PIN PUK SR details with enquiry type "Info related to PIN" and searched customer as calling contact number
    And User Submit Details
    And User Confirms the SR Creation
    Then SR is Created

    # Validate the created Service Request
    When User opens Service Request tab
    Then Created SR should be displayed in Service Request tab

    When User opens created SR details from Service Request tab
    And User closes created SR details

    # Validate Communication SMS
    When User Access Communication Tab
    Then PIN PUK communication SMS should be displayed for the searched customer
    And PIN PUK communication SMS should have an Order or SR number

	#getting blocked to check due to visa form not populating
  @smoke @regression @visa_extension @authentication
  @service_request_validation
  Scenario: Verify Visa Extension request can be submitted and displayed in Service Request and Orders
    When User searches customer using test data "pinPuk.visa_extension_customer"
    Then User is on customer 360 view
	Then Different Circle popup should be displayed and user clicks OK
    When User searches for guided journey "VISA Extension"
    And User selects VISA Extension from search suggestions
    And User opens VISA Extension guided journey
    Then VISA Extension authentication popup should be displayed

    When User answers Yes to available VISA Extension authentication questions
    Then VISA Extension request form should be displayed

    When User selects Expat document type as "VISA"
    And User selects New VISA Type as "Foreign National - Expat"
    And User selects a New VISA Expiry Date after the Old VISA Expiry Date
    And User enters New VISA Number "9876543210"
    And User uploads VISA document "Visa_Extension.pdf"
    And User uploads Passport document "Visa_Extension.pdf"
    Then VISA Extension Continue button should be enabled

    When User continues the VISA Extension request
    Then VISA Extension confirmation details should be correct

    When User submits the VISA Extension request
    Then VISA Extension SR should be submitted successfully
    And User closes the VISA Extension success popup

    When User opens Service Request and Orders tab
    Then Created VISA Extension SR should be displayed

    When User opens created VISA Extension SR details
    Then VISA Extension SR details should be correct
    And User closes created SR details

  @Cust_Search_Non_Existing
  Scenario: Verify an error is displayed for a non-existing customer
    When User searches customer using test data "cust_type.non_existing_customer"
    Then User Gets an Error Response

	#need customer
  @smoke @regression @sim_hlr @sim_details
  @puk_view @authentication @vvip_hni
  Scenario: Verify authorized VVIP HNI agent can access PIN PUK journey for VVIP HNI customer
    When User searches customer using test data "pinPuk.vvip_hni_customer"
    Then User is on customer 360 view

    When User opens SIM and HLR tab
    And User opens SIM Details
    Then PUK1 View option should be displayed

	And User records PIN PUK communication validation start time
    When User selects View for PUK1
    And User answers Yes to all SIM authentication questions
    Then PUK1 number should be displayed


  @regression @negative @sim_hlr @sim_details
  @authentication_failure @pin_puk_sms_validation
  Scenario: Verify PIN PUK SMS is not triggered when customer authentication fails
    When User searches customer using test data "pinPuk.authentication_failure_customer"
    Then User is on customer 360 view

    When User opens SIM and HLR tab
    And User opens SIM Details
    Then PUK1 View option should be displayed

    When User records PIN PUK communication validation start time
    And User selects View for PUK1
    And User answers No to available SIM authentication questions
    Then SIM authentication failure message should be displayed
    And PIN and PUK values should not be displayed

    When User closes SIM authentication failure popup
    And User Access Communication Tab
    Then PIN PUK communication SMS should not be displayed for the searched customer


  @smoke @regression @sim_hlr @sim_details
  @all_pin_puk_view @authentication
  @ims_get_resource
  Scenario: Verify IMS GetResource API is invoked after successful PIN PUK authentication
    When User searches customer using test data "pinPuk.ims_success_customer"
    Then User is on customer 360 view

    When User opens SIM and HLR tab
    And User opens SIM Details
    Then PUK1 View option should be displayed

    When User starts monitoring IMS details network calls
    And User selects View for PUK1
    And User answers Yes to all SIM authentication questions
    Then all PIN and PUK numbers should be displayed

    And IMS details API should be invoked for the searched customer
    And IMS details API response should contain PIN and PUK information


  @smoke @regression @sim_hlr @sim_details
  @authentication @pin_puk_auto_sr
  Scenario: Verify PIN PUK journey creates an Enquiry SR for tracking
    When User searches customer using test data "pinPuk.auto_sr_customer"
    Then User is on customer 360 view

    # Authenticate customer and reveal PIN/PUK values
    When User opens SIM and HLR tab
    And User opens SIM Details
    Then PUK1 View option should be displayed

    When User selects View for PUK1
    And User answers Yes to all SIM authentication questions
    Then all PIN and PUK numbers should be displayed

    # Create PIN/PUK Enquiry SR
    When User clicks Create Enquiry SR from SIM Details
    Then PIN PUK Enquiry SR form should display type "Services", sub type "SIM" and sub sub type "Pin and Puk"

    When User selects PIN PUK enquiry type as "Info related to PIN"
    And User enters PIN PUK calling contact number from test data "pinPuk.calling_contact_number"
    Then PIN PUK Enquiry Submit button should be enabled

    When User submits the PIN PUK Enquiry SR
    Then PIN PUK Enquiry SR should be submitted successfully
    And User closes PIN PUK Enquiry SR success popup

    # Reuse existing Service Request validations
    When User opens Service Request tab
    Then Created SR should be displayed in Service Request tab

    When User opens created SR details from Service Request tab
    And User closes created SR details


  @regression @negative @sim_hlr @sim_details
  @authentication @ims_get_resource @invalid_ims_details
  Scenario: Verify IMS GetResource 404 invalid-detail response is handled
    When User searches customer using test data "pinPuk.ims_invalid_detail_customer"
    Then User is on customer 360 view

    When User opens SIM and HLR tab
    And User opens SIM Details
    Then PUK1 View option should be displayed

    When User configures IMS details API to return invalid-detail response
    And User selects View for PUK1
    And User answers Yes to SIM authentication questions for IMS failure validation

    Then IMS details API request should be invoked for the searched customer
    And IMS details API should return HTTP status 404
    And IMS invalid-detail response should be captured

    And IMS invalid-detail error should be displayed
    And PIN and PUK values should not be displayed
    And User closes IMS invalid-detail error popup


  @regression @negative @sim_hlr @sim_details
  @authentication_failure @ims_get_resource
  Scenario: Verify IMS GetResource API is not invoked when customer authentication fails
    When User searches customer using test data "pinPuk.authentication_failure_customer"
    Then User is on customer 360 view

    When User opens SIM and HLR tab
    And User opens SIM Details
    Then PUK1 View option should be displayed

    # Begin monitoring before the action that could trigger IMS
    When User starts monitoring IMS details network calls
    And User selects View for PUK1
    And User answers No to available SIM authentication questions

    # Validate authentication and IMS protection
    Then SIM authentication failure message should be displayed
    And PIN and PUK values should not be displayed
    And IMS details API should not be invoked

    When User closes SIM authentication failure popup


  @regression @negative @sim_hlr @sim_details
  @authentication @handset_sim_lost
  Scenario: Verify PIN PUK fetch and view are blocked when an open Handset or SIM Lost order exists
    When User searches customer using test data "pinPuk.handset_sim_lost_customer"
    Then User is on customer 360 view

    When User opens SIM and HLR tab
    And User opens SIM Details
    Then PUK1 View option should be displayed

    When User selects View for PUK1
    And User answers Yes to SIM authentication questions for blocked PIN PUK validation

    Then PIN PUK should be blocked due to an open Handset or SIM Lost order
    And PIN and PUK values should not be displayed
    And User closes Handset or SIM Lost PIN PUK error popup


  @regression @negative @sim_hlr @sim_details
  @authentication @ims_get_resource @ims_internal_server_error
  Scenario: Verify IMS GetResource 500 internal server error is handled
    When User searches customer using test data "pinPuk.ims_server_error_customer"
    Then User is on customer 360 view

    When User opens SIM and HLR tab
    And User opens SIM Details
    Then PUK1 View option should be displayed

    When User configures IMS details API to return internal server error
    And User selects View for PUK1
    And User answers Yes to SIM authentication questions for IMS failure validation

    Then IMS server-error request should be invoked for the searched customer
    And IMS details API should return HTTP status 500
    And IMS server-error response should be captured

    And IMS server-error message should be displayed
    And PIN and PUK values should not be displayed
    And User closes IMS server-error popup


  @smoke @regression @sim_hlr @hlr @ir_purge
  @order_validation @database_validation
  Scenario: Verify IR Purge OM Order ID is generated and stored in CRM Order details
    When User searches customer using test data "pinPuk.ir_purge_customer"
    Then User is on customer 360 view

    When User opens SIM and HLR tab
    And User opens HLR tab
    Then IR Purge button should be visible and enabled

    When User selects IR Purge
    And User submits the IR Purge order
    Then IR Purge order success message should be displayed
    And IR Purge Order ID should be captured
    And User closes the IR Purge confirmation popup

    # UI validation
    When User opens Order tab
    Then Created IR Purge order should be displayed in Order tab

    When User opens created IR Purge order details
    Then Created IR Purge order details should be correct
    And User closes created IR Purge order details

    # Database validation
    Then Created IR Purge Order ID should exist in OM order table
    And Created IR Purge order database audit fields should be available
    And Created IR Purge order database attributes should be correct

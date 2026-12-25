@login
@regression
@network
Feature: Network Guided Journey

  @smoke @hlr_precheck @hlr_status
  Scenario: Verify HLR Status displays the correct green indicator
    When User searches customer using test data "network.hlr_status_customer"
    Then Different Circle popup should be displayed and user clicks OK
    Then User is on customer 360 view

    When User searches for Network guided journey using "voice"
    And User selects Voice from guided journey search suggestions
    Then Network journey should be displayed in guided journey options

    When User opens Network guided journey
    Then HLR Status should be displayed in Network pre-checks
    And "HLR Status" should display a "GREEN" indicator


  @smoke @regression @network
  @duplicate_sr @same_network_issue
  Scenario: Verify duplicate SR visibility for Frontline Agent when same network problem is repeated
    When User searches customer using test data "network.hlr_status_customer"
    Then Different Circle popup should be displayed and user clicks OK
    Then User is on customer 360 view

    # Create first Network Complaint SR
    When User searches for Network guided journey using "voice"
    And User selects Voice from guided journey search suggestions
    Then Network journey should be displayed in guided journey options

    When User opens Network guided journey
    And User continues from Network pre-checks
    Then Network Complaint form should be displayed

    When User enters Network Symbol as "test"
    And User submits Network Complaint
    Then Network Complaint should be submitted successfully
    And Network Complaint SR number should be captured
    And User closes Network Complaint success popup
    And User returns from Guided Journey using Home

    # Reopen the same customer
    When User searches customer using test data "network.hlr_status_customer"
    Then Different Circle popup should be displayed and user clicks OK
    Then User is on customer 360 view

    # Repeat the same Network Complaint
    When User searches for Network guided journey using "voice"
    And User selects Voice from guided journey search suggestions
    Then Network journey should be displayed in guided journey options

    When User opens Network guided journey
    And User continues from Network pre-checks
    Then Network Complaint form should be displayed

    When User enters Network Symbol as "test"
    And User submits Network Complaint
    Then Network Complaint should be submitted successfully
    And Network Complaint SR number should be captured
    And User closes Network Complaint success popup
    And User returns from Guided Journey using Home

    # Validate both SRs
    When User searches customer using test data "network.hlr_status_customer"
    Then Different Circle popup should be displayed and user clicks OK
    Then User is on customer 360 view

    When User opens SR History for Network Complaint validation
    Then Both created Network Complaint SRs should be displayed in SR History


  @smoke @regression @network
  @ntms_precheck @technology_compatibility
  Scenario: Verify NTMS 4G and 5G compatibility indicators are displayed correctly
    When User searches customer using test data "network.hlr_status_customer"
    Then Different Circle popup should be displayed and user clicks OK
    Then User is on customer 360 view

    When User searches for Network guided journey using "voice"
    And User selects Voice from guided journey search suggestions
    Then Network journey should be displayed in guided journey options

    When User opens Network guided journey
    Then Network Validation section should be displayed
    And "4G Status" should be displayed in Network pre-checks
    And "4G Status" should display a "GREEN" indicator
    And "5G Status" should be displayed in Network pre-checks
    And "5G Status" should display a "GREEN" indicator


  @smoke @regression @network
  @data_quota @payg_allowed @complaint_validation
  Scenario: Verify complaint is raised when data quota is exhausted and PayG is allowed
    When User searches customer using test data "network.payg_allowed_customer"
    Then Different Circle popup should be displayed and user clicks OK
    Then User is on customer 360 view

    When User searches for Network guided journey using "voice"
    And User selects Voice from guided journey search suggestions
    Then Network journey should be displayed in guided journey options

    When User opens Network guided journey
    Then Data Quota and PayG Status section should be displayed
    And "Data Quota Exhausted" indicator state should be logged
    And "PayG Allowed" indicator state should be logged

    When User continues from Network pre-checks
    Then Network Complaint form should be displayed

    When User enters Network Symbol as "test"
    And User submits Network Complaint
    Then Network Complaint should be submitted successfully
    And Network Complaint SR number should be captured
    And User closes Network Complaint success popup
    And User returns from Guided Journey using Home

    When User searches customer using test data "network.payg_allowed_customer"
    Then Different Circle popup should be displayed and user clicks OK
    Then User is on customer 360 view

    When User opens SR History for Network Complaint validation
    Then Latest created Network SR should be displayed in SR History

    When User opens latest created Network SR details
    Then Created Network SR category should be "COMPLAINT"

  #need payg not allowed customer
  @smoke @regression @network
  @data_quota @payg_not_allowed @enquiry_validation
  Scenario: Verify enquiry is raised when data quota is exhausted and PayG is not allowed
    When User searches customer using test data "network.payg_not_allowed_customer"
    Then Different Circle popup should be displayed and user clicks OK
    Then User is on customer 360 view

    When User searches for Network guided journey using "voice"
    And User selects Voice from guided journey search suggestions
    Then Network journey should be displayed in guided journey options

    When User opens Network guided journey
    Then Data Quota and PayG Status section should be displayed
    And "Data Quota Exhausted" indicator state should be logged
    And "PayG Allowed" indicator state should be logged

    When User continues from Network pre-checks
    Then Network Enquiry form should be displayed

    When User submits Network Enquiry
    Then Network Enquiry should be submitted successfully
    And Network SR number should be captured
    And User closes Network SR success popup
    And User returns from Guided Journey using Home

    When User searches customer using test data "network.payg_not_allowed_customer"
    Then Different Circle popup should be displayed and user clicks OK
    Then User is on customer 360 view

    When User opens SR History for Network validation
    Then Latest created Network SR should be displayed in SR History

    When User opens latest created Network SR details
    Then Created Network SR category should be "ENQUIRY"

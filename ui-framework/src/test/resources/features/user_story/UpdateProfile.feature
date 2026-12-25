@login @updateProfile @UPD-REG-001
Feature: Customer Update Profile


  Scenario Outline: Search subscriber and open Update Profile screen
    When the user searches for the subscriber "cust_type.suspended"
    Then Different Circle popup should be displayed and user clicks OK
    Then Customer360 Dashboard should be displayed for "<subscriberNumber>"
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed


      
      
      
      #===========================================================================
      # 						FILE UPLOAD VALIDATION
      #===========================================================================


  Scenario: Verify Name Change document upload validations
    Given the user searches for the subscriber "cust_type.suspended"
    Then Different Circle popup should be displayed and user clicks OK
    Then Customer360 Dashboard should be displayed for "suspended.cust_type"
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "Name Change"
    Then Customer verification popup should be displayed
    And User answers 3 mandatory verification questions as "Yes"
    Then Name Change form should be displayed
    And User updates first name to "TestFirstName"
    And enter mandatory details
    
    And User uploads Name change document "Corrupted.pdf"
    And User click on upload button
    Then Corrupted document validation message should be displayed
    And User removes uploaded document
    
    And User uploads Name change document "Restricted.SpecialCharacter_v2.docx"
    And User click on upload button

    Then Restricted special characters validation message should be displayed
    And User removes uploaded document
    
    And User uploads Name change document "largefilesize.pdf"
    And User click on upload button
    Then File size validation message should be displayed "largefilesize.pdf"
    And User removes uploaded document
    
    And User uploads Name change document "Invalid.xlsx"
    And User click on upload button
    Then Unsupported document format validation message should be displayed
    And User removes uploaded document
    
    And User uploads Name change document "Valid.pdf"
    And User click on upload button
    Then Document should be uploaded successfully
    And Upload should be disabled after reaching document limit
    
    
          #===========================================================================
      # 						Name Validation
      #===========================================================================

	
  Scenario: Verify Name Change document upload validations
    Given the user searches for the subscriber "updateProfile.success"
    Then Different Circle popup should be displayed and user clicks OK
    Then Customer360 Dashboard should be displayed for "updateProfile.success"
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "Name Change"
    Then Customer verification popup should be displayed
    And User answers 3 mandatory verification questions as "Yes"
    Then Name Change form should be displayed
    And User updates first name to "@@"
    And enter mandatory details
    And enter mandatory details
    And User uploads Name change document "Valid.pdf"
    And User click on upload button
	Then submit button should be disabled    

    
    
    
      #===========================================================================
      # 						Name Change: Success 
      #===========================================================================

  @mnbvcxz @login
  Scenario: Verify user can successfully submit Name Change request by updating only First Name
    Given the user searches for the subscriber "updateProfile.success"
    Then Different Circle popup should be displayed and user clicks OK
    Then Customer360 Dashboard should be displayed for "updateProfile.success"
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "Name Change"
    Then Customer verification popup should be displayed
    And User answers 3 mandatory verification questions as "Yes"
    Then Name Change form should be displayed
    And User updates first name to "TestSAM"
    And enter mandatory details
    And User uploads Name change document "Valid.pdf"
    And User click on upload button
    Then Document should be uploaded successfully
    And User submits name change request
    Then Name Change SR should be created successfully "Related_Name Change"
    
    
    When User Navigate to "Queue"
    And User goto "GUJ_IBCC_WAIVER_QUEUE_LEVEL_1kffefffneefefef"
    And User self assigns the created SR
   	Then SR should self-assigned successfully
    When user clicks on Assigned tab
    Then user should be on Assigned tab
    When user approves the assigned SR
    Then outcome should be submitted successfully
    When User Navigate to "Customer"
    And User Access Communication Tab
    
    
      #===========================================================================
      # 						Name Change: Reject from the agent 
      #===========================================================================

  @mnbvcxz @login
  Scenario: Verify user can successfully submit Name Change request by updating only First Name
    Given the user searches for the subscriber "updateProfile.success"
    Then Different Circle popup should be displayed and user clicks OK
    Then Customer360 Dashboard should be displayed for "updateProfile.success"
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "Name Change"
    Then Customer verification popup should be displayed
    And User answers 3 mandatory verification questions as "Yes"
    Then Name Change form should be displayed
    And User updates first name to "TestSAM"
    And enter mandatory details
    And User uploads Name change document "Valid.pdf"
    And User click on upload button
    Then Document should be uploaded successfully
    And User submits name change request
    Then Name Change SR should be created successfully "Related_Name Change"
    
    
    When User Navigate to "Queue"
    And User goto "GUJ_IBCC_WAIVER_QUEUE_LEVEL_1kffefffneefefef"
    And User self assigns the created SR
   	Then SR should self-assigned successfully
    When user clicks on Assigned tab
    Then user should be on Assigned tab
    When user reject the assigned SR
    Then outcome should be submitted successfully
    When User Navigate to "Customer"
    And User Access Communication Tab
    
    
    
          #===========================================================================
      # 						Name Change: CANCEL from the agent 
      #===========================================================================

  @mnbvcxz @login
  Scenario: Verify user can successfully submit Name Change request by updating only First Name and agent cancel the request
    Given the user searches for the subscriber "updateProfile.success"
    Then Different Circle popup should be displayed and user clicks OK
    Then Customer360 Dashboard should be displayed for "updateProfile.success"
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "Name Change"
    Then Customer verification popup should be displayed
    And User answers 3 mandatory verification questions as "Yes"
    Then Name Change form should be displayed
    And User updates first name to "TestSAM"
    And enter mandatory details
    And User uploads Name change document "Valid.pdf"
    And User click on upload button
    Then Document should be uploaded successfully
    And User submits name change request
    Then Name Change SR should be created successfully "Related_Name Change"
    
    
    When User Navigate to "Queue"
    And User goto "GUJ_IBCC_WAIVER_QUEUE_LEVEL_1kffefffneefefef"
    And user select and cancel the SR
	Then SR cancellation should be successful

    
    
      #===========================================================================
      # 						Name Change: DUPLICATE SR / ALREADY PRESENT
      #===========================================================================

  @mnbvcxz @login
  Scenario: Verify user can duplicate request order 
    Given the user searches for the subscriber "updateProfile.pwdDraft"
    Then Different Circle popup should be displayed and user clicks OK
    Then Customer360 Dashboard should be displayed for "updateProfile.pwdDraft"
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "Name Change"
    And User answers 3 mandatory verification questions as "Yes"
    Then Name Change form should be displayed
    And User updates first name to "TestSAM"
    And enter mandatory details
    And User uploads Name change document "Valid.pdf"
    And User click on upload button
    Then Document should be uploaded successfully
    And User submits name change request
    
    Then Duplicate SR message should be displayed
    
   # When User Navigate to "Queue"
   # And User goto "Mumbai_Complain_Queue"
   # And User self assigns the created SR
   # Then SR should self-assigned successfully

   # When user clicks on Assigned tab
   # Then user should be on Assigned tab
   # When user approves the assigned SR
   # Then outcome should be submitted successfully
    
    


      #===========================================================================
      # 					INVALID CUSTOMER TYPE
      #===========================================================================


  Scenario Outline: Verify Name Change is blocked for restricted customer types
    When the user searches for the subscriber "<msisdn>"
    Then Different Circle popup should be displayed and user clicks OK
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "Name Change"
    Then Customer verification popup should be displayed
    And User answers 3 mandatory verification questions as "Yes"
    Then Name Change form should be displayed
    And User updates first name to "TestFirstName"
    And enter mandatory details
    And User uploads Name change document "Valid.pdf"
    And User click on upload button
    Then Document should be uploaded successfully
    And User submits name change request
    Then an appropriate error message should be displayed

    Examples:
      | customerType | msisdn                                |
      | Inactive     | cust_type.suspended_inactive_customer |
      | foreigner    | cust_type.foreign_customer            |
      
      
      
      #===========================================================================
      # 					NAME RECTIFICATION
      #===========================================================================
  Scenario: Verify Name Rectification Screen is visible
    Given the user searches for the subscriber "updateProfile.success"
    Then Different Circle popup should be displayed and user clicks OK
    Then Customer360 Dashboard should be displayed for "updateProfile.success"
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "Name Rectification"
    Then Customer verification popup should be displayed
    And User answers 3 mandatory verification questions as "Yes"
    Then Customer details should be auto populated in Name Rectification screen
	And No change validation message should be displayed
	Then Submit button should be disabled
	
	# ===================== Success Name Rectification ===================================
	Scenario: Successfully First Name Rectification

    Given the user searches for the subscriber "updateProfile.success"
    Then Different Circle popup should be displayed and user clicks OK
    Then Customer360 Dashboard should be displayed for "updateProfile.success"
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "Name Rectification"
    Then Customer verification popup should be displayed
    And User answers 3 mandatory verification questions as "Yes"
    When Enter a valid first name and submit the request
    Then Name Rectification SR should be created successfully
    When the user refreshes the page
    Given the user searches for the subscriber "updateProfile.success"
    Then Different Circle popup should be displayed and user clicks OK
    Then Customer360 Dashboard should be displayed for "updateProfile.success"
	Then the updated customer name should be displayed in Customer360
    
	
	
	# =============================== NAME RECTIFICATION VALIDATION =============================
	
	Scenario: Verify invalid character validation in Name Rectification

    Given the user searches for the subscriber "updateProfile.success"
    Then Different Circle popup should be displayed and user clicks OK
    Then Customer360 Dashboard should be displayed for "updateProfile.success"
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "Name Rectification"
    Then Customer verification popup should be displayed
    And User answers 3 mandatory verification questions as "Yes"

    Then Submit button should be disabled for invalid First Name
    Then Submit button should be disabled for invalid Middle Name
    Then Submit button should be disabled for invalid Last Name
    
    
    # ------------------------- customer validation inactive/foreginer-------------------------------------------------------
    
     Scenario Outline: Verify Name Rectification is not allowed for inactive and foreigner customer
    When the user searches for the subscriber "<msisdn>"
    Then Different Circle popup should be displayed and user clicks OK
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "Name Rectification"
    Then Customer verification popup should be displayed
    And User answers 3 mandatory verification questions as "Yes"
    When Enter a valid first name and submit the request
    Then validation message "<error_msg>" should be displayed
    

    Examples:
      | customerType | msisdn                                | error_msg										   |
      | Inactive     | cust_type.suspended_inactive_customer | Only active customers are allowed to raise this SR. |
      | foreigner    | cust_type.foreign_customer            | Only Indian customers are allowed to raise this SR. |
      
      
      
      
      
      # ==============================================================================
  #   ================================ PWD =====================================================
  # ====================================================================================
  
  
  
#  ================================= SUCCESS PWD =======================================================
 Scenario Outline: Verify PWD success
    When the user searches for the subscriber "updateProfile.success"
    Then Different Circle popup should be displayed and user clicks OK
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "PWD Update"
    And User answers 3 mandatory verification questions as "Yes"
    Then PWD Category Change screen should be displayed
    When User selects PWD Flag as "Y"
    And User selects Type of Disability as "blind"
    And User enters Disability Percentage as "80"
    And User enters Calling Contact Number as "updateProfile.pwd"
    And User uploads PWD document "Valid.pdf"
	And User click on upload button

    Then Submit button should be enabled

    When User submits PWD Category Change request

    Then PWD Category Change SR should be created successfully "Details_PwD Category Change"
    
    When User Navigate to "Queue"
    And User goto "GUJ_IBCC_WAIVER_QUEUE_LEVEL_1kffefffneefefef"
    And User self assigns the created SR
    Then SR should self-assigned successfully
    When user clicks on Assigned tab
    Then user should be on Assigned tab
    When user approves the assigned SR
    Then outcome should be submitted successfully
    When User Navigate to "Customer"
    And User Access Communication Tab
    Then SR Creation and Completion Notification should be displayed
    And User Access Activity History
    Then User user should able to see the disablity percentage
    
    
    
    
    
    #  ================================= Reject PWD SR =======================================================
 Scenario Outline: Verify PWD success
    When the user searches for the subscriber "updateProfile.success"
    Then Different Circle popup should be displayed and user clicks OK
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "PWD Update"
    And User answers 3 mandatory verification questions as "Yes"
    Then PWD Category Change screen should be displayed
    When User selects PWD Flag as "Y"
    And User selects Type of Disability as "blind"
    And User enters Disability Percentage as "80"
    And User enters Calling Contact Number as "updateProfile.pwd"
    And User uploads PWD document "Valid.pdf"
	And User click on upload button

    Then Submit button should be enabled

    When User submits PWD Category Change request

    Then PWD Category Change SR should be created successfully "Details_PwD Category Change"
    
    When User Navigate to "Queue"
    And User goto "GUJ_IBCC_WAIVER_QUEUE_LEVEL_1kffefffneefefef"
    And User self assigns the created SR
    Then SR should self-assigned successfully
    When user clicks on Assigned tab
    Then user should be on Assigned tab
    When user reject the assigned SR
    Then outcome should be submitted successfully
    When User Navigate to "Customer"
    And User Access Communication Tab
    
    
    
    
   Scenario Outline: Validate error message when a draft PWD Category Change request already exists
    When the user searches for the subscriber "updateProfile.pwdDraft"
    Then Different Circle popup should be displayed and user clicks OK
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "PWD Update"
#    And User answers 3 mandatory verification questions as "Yes"
    Then PWD Category Change screen should be displayed
    When User selects PWD Flag as "Y"
    And User selects Type of Disability as "blind"
    And User enters Disability Percentage as "80"
    And User enters Calling Contact Number as "updateProfile.pwd"
    And User uploads PWD document "Valid.pdf"
	And User click on upload button

    Then Submit button should be enabled

    When User submits PWD Category Change request

    Then Draft request in process error message should be displayed
    And OK button should be displayed on the popup
    
    
    # unauthorize cust
    @PWDCategoryChange
	Scenario: Validate service request creation restriction for current subscriber status
	When the user searches for the subscriber "updateProfile.pwd"

    Then Different Circle popup should be displayed and user clicks OK
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "PWD Update"
 #   And User answers 3 mandatory verification questions as "Yes"
    Then PWD Category Change screen should be displayed

    When User selects PWD Flag as "Y"
    And User selects Type of Disability as "blind"
    And User enters Disability Percentage as "80"
    And User enters Calling Contact Number as "updateProfile.pwd"
    And User uploads PWD document "Valid.pdf"
	And User click on upload button

    Then Submit button should be enabled

    When User submits PWD Category Change request
    Then Service request creation not allowed message should be displayed
    And OK button should be displayed
    
   
    
    Scenario: Verify attachment mandatory configuration blocks PWD request submission

    When the user searches for the subscriber "updateProfile.pwd"
    Then Different Circle popup should be displayed and user clicks OK

    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"

    Then Update Profile screen should be displayed

    When User selects update profile query "PWD Update"
   # And User answers 3 mandatory verification questions as "Yes"

    Then PWD Category Change screen should be displayed

    When User selects PWD Flag as "Y"
    And User selects Type of Disability as "blind"
    And User enters Disability Percentage as "80"
    And User enters Calling Contact Number as "updateProfile.pwd"

    Then Submit button should be disabled
    
    
    
    Scenario: Verify PWD update fails when disability percentage is below threshold

    When the user searches for the subscriber "updateProfile.pwd"
    Then Different Circle popup should be displayed and user clicks OK

    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed

    When User selects update profile query "PWD Update"
   # And User answers 3 mandatory verification questions as "Yes"

    Then PWD Category Change screen should be displayed

    When User selects PWD Flag as "Y"
    And User selects Type of Disability as "blind"
    And User enters Disability Percentage as "20"
    And User enters Calling Contact Number as "updateProfile.pwd"
    And User uploads PWD document "Valid.pdf"
    And User click on upload button
	When User submits PWD Category Change request
	Then Disability percentage validation message should be displayed

    
    
    
    
    
    
    
    
    
    

    
    
    
    
    
  # ==============================================================================
  #   ================================ Address Change =====================================================
  # ====================================================================================
 
 
 
# ====================================================================================
# Address Change - Success Flow
# ====================================================================================

Scenario: Verify Address Change SR is created successfully
    When the user searches for the subscriber "updateProfile.success"
    Then Different Circle popup should be displayed and user clicks OK
    When User searches customer action "Update Profile"
    And User selects customer action "Update Profile"
    Then Update Profile screen should be displayed
    When User selects update profile query "Address Change"
    And User answers 3 mandatory verification questions as "Yes"
    
    Then Address Change screen should be displayed

    When User selects Type of Change as "Modify"
    And User selects Address Type as "Billing"
    And User enters New Address Line 1 as "kjhgfds"
    And User enters New Address Line 2 as "ikjuhygtrf"
    And User enters New Address Landmark as "iuygfd"
    And User enters New Address Pincode as "361001"
    Then State and City should be auto populated

    When User enters Country as "India"
    And User enters Area as "Thane West"
    And User selects POA Type as "Y"
    And User uploads POA document "Valid.pdf"
    And User click on upload button

    Then Submit button should be enabled

    When User submits Address Change request

    Then Address Change SR should be created successfully
    
    
    
    # ====================================================================================
# Address Change Mandatory Field Validation
# ====================================================================================

Scenario: Verify mandatory field validation on Address Change screen

    Given User is on Address Change screen

    When User clicks Submit button without entering mandatory details

    Then validation message should be displayed for:
      | Type of Change        |
      | Address Type         |
      | New Address Line 1   |
      | New Address Line 2   |
      | New Address Landmark |
      | New Address Pincode  |
      | Country              |
      | POA Type             |
      | Upload Documents     |

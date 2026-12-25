@AgentOnboarding
Feature: CRM Login validation

    # ==================================================
    # ============ Login Validation ====================
     # ==================================================
  @xyz @AgentOnboarding @negative @regression @TC_LOGIN_NEG_001 @noLogin @AO-REG-021
  Scenario: Verify login fails for incorrect user ID and password
    Given user is on the CRM login page
    When user enters incorrect user ID and password
    Then login failure message should be displayed "Invalid Credentials"
    And user should remain on the CRM login page

  @xyz @AgentOnboarding @negative @regression @TC_LOGIN_NEG_002 @noLogin @AO-REG-085 @AO-REG-008
  Scenario: Verify security question and answer validation during login
    Given user is on the CRM login page
    When user enters valid login credentials
    Then security question page should be displayed
    When user enters an incorrect security answer
    Then login failure message should be displayed "Incorrect answer"

      @negative @regression @noLogin @TC_LOGIN_NEG_003 @AO-REG-026 @AO-REG-050
  Scenario: Verify login fails when valid user ID is entered with incorrect password
    Given user is on the CRM login page
    When user enters valid user ID with incorrect password
    Then login failure message should be displayed "Invalid Credentials"
    And security question page should not be displayed
    And user should remain on the CRM login page

  @negative @regression @noLogin @TC_LOGIN_NEG_004 @AO-REG-027
  Scenario: Verify login fails when incorrect user ID is entered with valid-format password
    Given user is on the CRM login page
    When user enters incorrect user ID with a valid-format password
    Then login failure message should be displayed "Invalid Credentials"
    And security question page should not be displayed
    And user should remain on the CRM login page



    # without database validation
   @AgentOnboarding @regression @login @AO-REG-016
  Scenario: Verify profile fields are derived automatically
  Given: User is Logged in on CRM Portal
    Then Agent details should be displayed


    # with database validation
  @positive @regression @sanity @smoke @noLogin @TC_LOGIN_POS_001 @AO-REG-020 @AO-REG-037 @AO-REG-103 @AO-REG-107 @AO-REG-202 @AO-REG-237
  Scenario: Verify an active Non-VIL user can log in with valid credentials
    Given user is on the CRM login page
    When user enters valid active user ID and password
    Then security question page should be displayed
    And a security question should be displayed
    When user enters the correct security answer
    Then user should be redirected to the CRM home page
    And Agent details should be displayed


# security btn is disbaled
  @positive @regression @noLogin @security_question @TC_LOGIN_POS_002
  Scenario: Verify security question controls before answer submission
    Given user is on the CRM login page
    When user enters valid active user ID and password
    Then security question page should be displayed
    And security question should be read-only
    And security answer field should be blank
    And security answer Submit button should be disabled




# Blank

  @negative @regression @validation @noLogin @TC_LOGIN_NEG_006 @AO-REG-094 @AO-REG-056 @AO-REG-203
  Scenario: Verify Login button is disabled when User ID and Password are blank
    Given user is on the CRM login page
    When user leaves User ID blank
    And user leaves Password blank
    Then Login button should be disabled
    And user should remain on the CRM login page

  @negative @regression @validation @noLogin @TC_LOGIN_NEG_007 @AO-REG-095 @AO-REG-097
  Scenario: Verify Login button is disabled when User ID is blank
    Given user is on the CRM login page
    When user leaves User ID blank
    And user enters a valid-format password
    Then Login button should be disabled
    And User ID field should be marked as required

  @negative @regression @validation @noLogin @TC_LOGIN_NEG_008 @AO-REG-096 @AO-REG-047
  Scenario: Verify Login button is disabled when Password is blank
    Given user is on the CRM login page
    When user enters a valid-format user ID
    And user leaves Password blank
    Then Login button should be disabled
    And Password field should be marked as required

  @negative @regression @validation @noLogin @TC_LOGIN_NEG_009
  Scenario: Verify spaces-only values are not accepted as login credentials
    Given user is on the CRM login page
    When user enters spaces in User ID
    And user enters spaces in Password
    And user attempts to submit spaces-only login credentials
    Then spaces-only login credentials should not be accepted
    And user should remain on the CRM login page

  @negative @regression @security_question @noLogin @TC_LOGIN_NEG_016 @AO-REG-089
  Scenario: Verify spaces-only security answer is not accepted
    Given user is on the CRM login page
    When user enters valid login credentials
    Then security question page should be displayed
    When user enters spaces in the security answer
    And user attempts to submit the security answer
    Then security answer should not be accepted
    And user should remain on the security question page

  @negative @e2euserapiui @regression @security_question @security @TC_LOGIN_NEG_017 @AO-REG-090
  Scenario Outline: Verify special-character security answers are handled safely
    Given User is created through API
    Then User Get User ID and Password from DB
    When User logs in with temp password
    And User resets password
    Then User should redirect to login page
    And User sets invalid security questions "<answer>"
    Then security answer validation error should be displayed
   And user should remain on the CRM login page

    Examples:
      | answer                    |
      | @@@###                    |


  # Requires The exact error-message locator should be based on the actual HTML shown after attempting login with one of those controlled accounts.
  @negative @regression @account_status @noLogin @TC_LOGIN_NEG_014 @AO-REG-110 @AO-REG-204 @AO-REG-205 @AO-REG-206 @AO-REG-238
  Scenario Outline: Verify login is rejected for a non-active user account
    Given user is on the CRM login page
    When user enters credentials for a "<accountStatus>" user
    And user submits the login form
    Then login failure message should be displayed "<error>"
    And security question page should not be displayed
    And user should remain on the CRM login page
    Examples:
      | accountStatus | error |
      | disabled      | Account is disabled. Please contact support. |
      | locked        | Your account is locked due to multiple incorrect password attempts. Please try again later or contact support. |




  @negative @regression @security_question @attempt_limit @noLogin @TC_LOGIN_NEG_018 @AO-REG-181 @AO-REG-195
  Scenario: Verify security-answer attempt counter increases after an incorrect answer
    Given user is on the CRM login page
    When user enters valid login credentials
    Then security question page should be displayed
    When user enters security answer "@@@"
    And security answer attempt count should be "0/5"
    When user submits one incorrect security answer
    Then security answer validation error should be displayed
    And security answer attempt count should be "1/5"



# <<<<<<<<<<<<<-------------------- WIP
# requires specefic user id for checking limit
  @negative @regression @security_question @attempt_limit2 @noLogin @dedicated_user_required @TC_LOGIN_NEG_019 @AO-REG-182 @AO-REG-196
  Scenario: Verify security-answer attempt limit is enforced
    Given user is on the CRM login page
    Then unblock the user using api
    When user enters credentials for the security attempt-limit user
    Then security question page should be displayed
    When user reaches the configured security-answer attempt limit with incorrect answers
    Then further security-answer submission should be blocked
    And attempt-limit message should be displayed
    And user should not be redirected to the CRM home page
#										------------------------------->

# ========================================================================
# Global Search - MSISDN Search
# ========================================================================
@regression @Search @login
Scenario: Verify Global Search MSISDN Search functionality
    When User searches fields "dashboardSearch.msisdn"
    Then User is on "Customer360" page


# ========================================================================
# Global Search - SIM Search
# ========================================================================
@regression @Search @login
Scenario: Verify Global Search SIM Search functionality
    When User searches fields "dashboardSearch.simNumber"
    Then User is on "Customer360" page


# ========================================================================
# Global Search - Alternate Number Search
# ========================================================================
@regression @Search @login
Scenario: Verify Global Search Alternate Number Search functionality
    When User searches fields "dashboardSearch.alt_msisdn"
    Then User is on "Customer360" page


# ========================================================================
# Global Search - Email Search
# ========================================================================
@regression @Search @login
Scenario: Verify Global Search Email Search functionality
    When User searches fields "dashboardSearch.emailId"
    Then User is on "Customer360" page


# ========================================================================
# Global Search - CIF Search
# ========================================================================
@regression @Search @login
Scenario: Verify Global Search CIF Search functionality
    When User searches fields "dashboardSearch.cifId"
    Then User is on "Customer360" page


# ========================================================================
# Global Search - CAF Search
# ========================================================================
@regression @Search @login
Scenario: Verify Global Search CAF Search functionality
    When User searches fields "dashboardSearch.cafId"
    Then User is on "Customer360" page


# ========================================================================
# Global Search - Subscriber Search
# ========================================================================
@regression @Search @login
Scenario: Verify Global Search Subscriber ID Search functionality
    When User searches fields "dashboardSearch.subscriberId"
    Then User is on "Customer360" page


# ========================================================================
# Global Search - Customer ID Search
# ========================================================================
@regression @Search @login
Scenario: Verify Global Search Customer ID Search functionality
    When User searches fields "dashboardSearch.customerId"
    Then User is on "Customer360" page


# ========================================================================
# Global Search - Company Name Search
# ========================================================================
@regression @Search @login
Scenario: Verify Global Search Company Name Search functionality
    When User searches fields "dashboardSearch.companyName"
    Then User is on "Customer360" page


# ========================================================================
# Global Search - Invoice Number Search
# ========================================================================
@regression @Search @login
Scenario: Verify Global Search Invoice Number Search functionality
    When User searches fields "dashboardSearch.invoiceNumber"
    Then User is on "Customer360" page


# ========================================================================
# Global Search - IMEI Search
# ========================================================================
@regression @Search @login
Scenario: Verify Global Search IMEI Search functionality
    When User searches fields "dashboardSearch.imei"
    Then User is on "Customer360" page


# ========================================================================
# Global Search - UPC Search
# ========================================================================
@regression @Search @login
Scenario: Verify Global Search UPC Search functionality
    When User searches fields "dashboardSearch.upc"
    Then User is on "Customer360" page


# ========================================================================
# Global Search - Billing Account Search
# ========================================================================
@regression @Search @login
Scenario: Verify Global Search Billing Account ID Search functionality
    When User searches fields "dashboardSearch.baID"
    Then User is on "Customer360" page


# ========================================================================
# Global Search - Service Request Search
# ========================================================================
@regression @Search @login
Scenario: Verify Global Search SR Search functionality
    When User searches fields "dashboardSearch.serviceRequest"
    Then User is on "SR" page


# ========================================================================
# Global Search - Order Search
# ========================================================================
@regression @Search @login
Scenario: Verify Global Search Order Search functionality
    When User searches fields "dashboardSearch.orderId"
    Then User is on "Order" page





  @smoke  @regression @login @AgentOnboarding @AO-REG-120 @AO-REG-126 @AO-REG-135 @AO-REG-045
  Scenario Outline: Verify dashboard show error for invalid fields
    When User searches fields "<fields>"
 #   And Error Msg should display

    Examples:
      | fields              |
      | 555555555           |
      | MUM-O00000000917    |
      | VI91901200121812220 |
      | test@tcs.com21      |
      |                     |



    # ==================================================
    # ====   ADVANCE SEARCH ============================
    # ==================================================


    # VALID

    @smoke @sanity @regression @advSearch @login @AgentOnboarding
    Scenario Outline: Verify Advance Search for Alternate number
    Given User click on Advance Search
    When User searches advance field "<field>" with value "<value>"
    Then Different Circle popup should be displayed and user clicks OK
    And User opens Desired Page for "<value>"

    Examples:
    | field        | value            			     |
    | ALT_MOBILE   | dashboardSearch.alt_msisdn      |

    @smoke @sanity @regression @advSearch @login @regression @AgentOnboarding
    Scenario Outline: Verify Advance Search for MSISDN number
    Given User click on Advance Search
    When User searches advance field "<field>" with value "<value>"
    Then Different Circle popup should be displayed and user clicks OK
    And User redirect to cust Page "<value>"
    Examples:
    | field        | value            			     |
    | MSISDN       | dashboardSearch.msisdn          |


    # INVALID Alternate mobile number and MSISDN
  @smoke @login @advSearch @regression @AgentOnboarding @negative @AO-REG-138 @AO-REG-119
  Scenario Outline: Verify Advance Search alt and msisdn with invalid value and erorr msg should display
    Given User click on Advance Search
    When User searches advance field "<field>" with value "<value>"
    Then Respective error message should be displayed "<value>"

    Examples:
    | field        | value            					   |
    | ALT_MOBILE   | dashboardSearch.invalid_msisdn        |
    | MSISDN       | dashboardSearch.invalid_msisdn        |


  # INVALID ADV Search
  @smoke @login @advSearch @regression @AgentOnboarding @negative @AO-REG-138
Scenario: Verify invalid Advance Search using Registered Email
  Given User click on Advance Search
  When User searches advance field "REG_EMAIL" with value "dashboardSearch.invalid_email"
  Then Result not found message should be displayed for "REG_EMAIL"

@smoke @login @advSearch @regression @AgentOnboarding @negative @AO-REG-138
Scenario: Verify invalid Advance Search using Enterprise Code
  Given User click on Advance Search
  When User searches advance field "ENTERPRISE_CODE" with value "dashboardSearch.invalid_ent_code"
  Then Result not found message should be displayed for "ENTERPRISE_CODE"

@smoke @login @advSearch @regression @AgentOnboarding @negative @AO-REG-138
Scenario: Verify invalid Advance Search using Billing Account Number
  Given User click on Advance Search
  When User searches advance field "BAN" with value "dashboardSearch.invalid_ban"
  Then Result not found message should be displayed for "BAN"

@smoke @login @advSearch @regression @AgentOnboarding @negative @AO-REG-138
Scenario: Verify invalid Advance Search using Customer ID
  Given User click on Advance Search
  When User searches advance field "CUSTOMER_ID" with value "dashboardSearch.invalid_customer_id"
  Then Result not found message should be displayed for "CUSTOMER_ID"

@smoke @login @advSearch @regression @AgentOnboarding @negative @AO-REG-138
Scenario: Verify invalid Advance Search using SIM Number
  Given User click on Advance Search
  When User searches advance field "SIM" with value "dashboardSearch.invalid_sim"
  Then Result not found message should be displayed for "SIM"

@smoke @login @advSearch @regression @AgentOnboarding @negative @AO-REG-138
Scenario: Verify invalid Advance Search using SR Order Number
  Given User click on Advance Search
  When User searches advance field "SR_ORDER" with value "dashboardSearch.invalid_sr_order"
  Then Result not found message should be displayed for "SR_ORDER"

@smoke @login @regression @AgentOnboarding @negative @AO-REG-138
Scenario: Verify invalid Advance Search using Invoice Number
  Given User click on Advance Search
  When User searches advance field "INVOICE" with value "dashboardSearch.invalid_invoice"
  Then Result not found message should be displayed for "INVOICE"

@smoke @login @advSearch @regression @AgentOnboarding @negative @AO-REG-138
Scenario: Verify invalid Advance Search using Lead ID
  Given User click on Advance Search
  When User searches advance field "LEAD_ID" with value "dashboardSearch.invalid_lead_id"
  Then Result not found message should be displayed for "LEAD_ID"

@smoke @login @advSearch @regression @AgentOnboarding @negative @AO-REG-138
Scenario: Verify invalid Advance Search using Interaction ID
  Given User click on Advance Search
  When User searches advance field "INTERACTION_ID" with value "dashboardSearch.invalid_interaction"
  Then Result not found message should be displayed for "INTERACTION_ID"

# ---------------------------------------------------------------------------------------------------

# ============================================================
# 	Agent Creation
# =============================================================


    #======================== KBA =============================
  @regression @createUserByApi @AO-REG-089 @e2euserapiui @AO-REG-043 @AO-REG-190 @AO-REG-191 @AO-REG-087 @AO-REG-088 @AO-REG-182 @AO-REG-083 @AO-REG-186 @AO-REG-187 @AO-REG-189
  Scenario: AUT_001 Agent Onboarding End To End KBA USER
    Given User is created through API
    Then User Get User ID and Password from DB
    When User logs in with temp password
    And User resets password
    Then User should redirect to login page
    And User sets security questions
    Then Dashboard should be displayed


    #======================== OTP ===============================
    @demo @regression @e2euserotpuser
      Scenario: Agent Onboarding End To End OTP USER
    Given OTP User is created through API
    Then User Get User ID and Password from DB
    When User logs in with temp password
    And User resets password
    Then User should redirect to login page
    When User enters valid OTP for user
    And User clicks Submit OTP
    Then Dashboard should be displayed


    @demo @regression @e2eOtpattempt @AO-REG-077 @AO-REG-076 @AO-REG-079
      Scenario: Check user can enter only for Y configured times and then user should blocked
    Given OTP User is created through API
    Then User Get User ID and Password from DB
    When User logs in with temp password
    And User resets password
    Then User should redirect to login page
    When User enters invalid OTP
    And User clicks Submit OTP
    When User enters invalid OTP
    And User clicks Submit OTP
    When User enters invalid OTP
    And User clicks Submit OTP
    When User enters invalid OTP
    And User clicks Submit OTP
    When User enters invalid OTP
    And User clicks Submit OTP
    Then error msg should display
    And User should be redirected to Login page
    And User Select Non VIL USER
    When User clicks Forgot Password
    Then Forgot Password page should be displayed
    And User ID field should be displayed
    And Search button should be disabled initially
    When User enters valid User ID
    Then User is Disabled Msg should display




# ============================================================
# password validations
# =============================================================

  @demo @regression @passwordPolicy @AO-REG-191 @AO-REG-219 @AO-REG-190 @AO-REG-189 @AO-REG-044 @AO-REG-036
  Scenario: Validate all password policy validations
    Given User is created through API
    Then User Get User ID and Password from DB
    When User logs in with temp password
    Then Password Guidelines should be displayed
    When User enters new password of type "NO_UPPER"
    Then password reset should be rejected with "At least 1 uppercase letter"
    When User enters new password of type "NO_LOWER"
    Then password reset should be rejected with "At least 1 lowercase letter"
    When User enters new password of type "NO_NUMBER"
    Then password reset should be rejected with "At least 1 number"
    When User enters new password of type "NO_SPECIAL"
    Then password reset should be rejected with "At least 1 special character"
    When User enters new password of type "TOO_SHORT"
    Then password reset should be rejected with "At least 12 characters"

  @regression @passwordPolicy2 @AO-REG-191 @AO-REG-219 @AO-REG-190 @AO-REG-189 @AO-REG-044 @AO-REG-036
  Scenario: Validate VIL Password Validations
    Given User is created through API
    Then User Get User ID and Password from DB
    When User logs in with temp password
    Then Password Guidelines should be displayed
    When User enters new password with "CURRENT_YEAR"
    Then password reset should be rejected
    When User enters new password with "MONTH_NAME"
    Then password reset should be rejected
    When User enters new password with "ASCENDING_SEQUENCE"
    Then password reset should be rejected
    When User enters new password with "DESCENDING_SEQUENCE"
    Then password reset should be rejected
    When User enters new password with "GENERIC_PASSWORD"
    Then password reset should be rejected
    When User enters new password with "USERNAME_INCLUDED"
    Then password reset should be rejected
    When User enters new password with "LEADING_SPACE"
    Then password reset should be rejected
    When User enters new password with "TRAILING_SPACE"
    Then password reset should be rejected


# ===================================================================================
# Forgot Password
# ===================================================================================

  @demo @regression @smoke @noLogin @ForgotPassword @AO-REG-034 @AO-REG-086 @AO-REG-029
  Scenario: Verify user can navigate to Forgot Password after failed login
    Given User is on Login page
    When User enters invalid credentials "<username>"
    And User clicks Login
    Then Invalid Credentials message should be displayed
    When User clicks Forgot Password
    Then Forgot Password page should be displayed
    And User ID field should be displayed
    And Search button should be disabled initially
    When User enters valid User ID "<username>"
    And User clicks Search
    Then Security Question verification page should be displayed
    When User enters correct answer for security question 1
    And User enters correct answer for security question 2
    Then Password reset request should be created successfully
    And Password reset success message should be displayed
    And User should be redirected to Login page
    Then User Fetch Password From DB "<username>"
    When User login with user id and temp Password "<username>"
    Then User should redirect to change password
    And User create new password
    When User login with user id and new Password "<username>"
    Then security question page should be displayed
    When user enters security answer

    Examples:
      | username   		|
      | auto_kourtney14 |

  @regression @noLogin @AO-REG-034
  Scenario: Verify user cannot navigate to Forgot Password if Invaild user is entered
    Given User is on Login page
    When User enters invalid credentials "<username>"
    And User clicks Login
    Then Invalid Credentials message should be displayed
    When User clicks Forgot Password
    Then Forgot Password page should be displayed
    And User ID field should be displayed
    And Search button should be disabled initially
    When User enters valid User ID "<username>"
    Then Invalid user name message should display

    Examples:
      | username    |
      | auto_m76456 |

  @regression @noLogin @AO-REG-091
  Scenario: Verify user cannot navigate to Forgot Password if DISABLED User is Entered
    Given User is on Login page
    When User enters invalid credentials "<username>"
    When User clicks Forgot Password
    Then Forgot Password page should be displayed
    And User ID field should be displayed
    And Search button should be disabled initially
    When User enters valid User ID "<username>"
    Then Disabled user name message should display

    Examples:
      | username    |
      | auto_trey3f |
# ===================================================================================
# OTP Success
# ===================================================================================

  @regression @noLogin @AO-REG-035 @AO-REG-052 @AO-REG-053 @AO-REG-070 @AO-REG-071 @AO-REG-164 @AO-REG-169
  Scenario: Verify successful OTP validation
    Given User is on Validate OTP screen
    When User enters valid OTP
    And User clicks Submit OTP
    Then OTP should be validated successfully and User Logged in to CRM Portal



# ===================================================================================
# OTP Validation
# ===================================================================================

  @regression @otpValidation @noLogin @AO-REG-076 @AO-REG-163 @AO-REG-092
  Scenario: Verify Mask and Unmask functionality is working or not
    Given User is on Validate OTP screen
    When User enters valid OTP
    Then User check or Masked and Unmasked OTP



    @demo @otpValidation @otpValidationNewUser @regression @e2euserotpuser
      Scenario: OTP Validations for newly created user
    Given OTP User is created through API
    Then User Get User ID and Password from DB
    When User logs in with temp password
    And User resets password
        Then User should redirect to login page
            Given User is on Validate OTP screen

    When User enters invalid OTP
    And User clicks Verify
    Then Invalid OTP error should be displayed
    When User Enter Spaces in OTP
    Then Invalid OTP error should be displayed
    When User Enter Short OTP
    Then Invalid OTP error should be displayed




     @regression @otpValidation @noLogin @AO-REG-163 @AO-REG-072
      Scenario: Verify invalid OTP validation
    Given User is on Validate OTP screen
    When User enters invalid OTP
    And User clicks Verify
    Then Invalid OTP error should be displayed

  @regression @otpValidation @noLogin @OTP @ResendOTP @AO-REG-073 @AO-REG-166 @AO-REG-167 @AO-REG-168 @AO-REG-170 @AO-REG-172 @AO-REG-173 @AO-REG-174 @AO-REG-075 @AO-REG-074
  Scenario: Verify OTP timer, expiry and resend functionality
    Given User is on Validate OTP screen
    Then OTP timer should start automatically
    And OTP timer should be displayed beside Resend OTP button
    And Resend OTP button should be disabled until timer completion
    When User waits until OTP timer expires
    Then OTP Expired message should be displayed
    And Verify OTP button should be disabled after timer is completed
    And Resend OTP button should become enabled
    When User clicks Resend OTP button
    Then New OTP should be generated successfully
    Then OTP timer should start automatically
    And Resend OTP button should be disabled again
    And OTP timer should restart
    When User Re-enters new OTP
    And User clicks Submit OTP
    Then OTP should be validated successfully and User Logged in to CRM Portal





  # =======================================================================================
  # Agent Authentication
  # =======================================================================================
  @demo @regression @login @AO-REG-099 @logout
  Scenario: Validate logout terminates session and prevents back-button access
    Given User is logged into CRM application
    When User opens profile Menu
    And User selects "Log Out"
    Then User should be redirected to Login page
    When User presses browser back button
    Then User should not be able to access previously visited pages
    And User should remain on Login page

  @regression @AO-REG-210 @noLogin
  Scenario: Agent Authorization Validate HNI/VIP data masking for unauthorized agent
    Given user is on the CRM login page
    When user enters "<username>" and "<password>" for Store Agent
    Then user should be redirected to the CRM home page
    When User Search HNI/VIP customer "9876543210"
    Then Unauthorized access msg should display

    Examples:
      | username       | password       |
      | auto_Paulenec0 | 7mtm25b$$ZWH$r |

  # =======================================================================================
  # DASHBOARD
  # =======================================================================================
  @demo @regression @AO-REG-151 @AO-REG-152 @AO-REG-153 @AO-REG-161 @AO-REG-154 @AO-REG-155 @AO-REG-156 @login @Profile
  Scenario: Verify profile information
    Given User is logged into CRM
    When User opens profile Menu
    Then User name should match logged in user
    And Employee ID should be read only
    And Circle information should be displayed correctly
    And Assigned roles should be displayed correctly
    And Last login details should be displayed

  @demo @regression @AO-REG-157 @AO-REG-160 @login @Profile
  Scenario: Verify profile accessibility and persistence
    Given User is logged into CRM
    When User opens profile Menu
    And User stores profile details
    And User refreshes browser
    Then Profile page should load successfully

  @demo @regression @AO-REG-158 @login @Profile
  Scenario: Verify invalid profile URL access is restricted
    Given User is logged into CRM
    When User tries to access an invalid profile URL
    Then Error page should be displayed




    # KPI


  @smoke @AO-REG-122 @login @ab @Search
  Scenario: Verify Search functionality
    Given User is logged into CRM
    And User is on Dashboard
    And User navigates to "Transactions raised by Agent" tab
    When User searches SR grid using "9878529179"
    Then Matching records should be displayed
    Then Default rows per page should be "10"

    When User selects rows per page as "25"
    Then Maximum 25 records should be displayed

    When User clicks Next Page
    Then Next page records should be displayed

    When User clicks Previous Page
    Then Previous page records should be displayed

  @AO-REG-143 @AO-REG-142  @login @Sorting
  Scenario Outline: Verify SR grid sorting functionality
    Given User is logged into CRM
    And User is on Dashboard
    And User navigates to "Transactions raised by Agent" tab
    When User searches SR grid using "9878529179"
    Then Matching records should be displayed
    When User sorts grid by "<Column>"
    Then Records should be sorted in ascending order

    When User sorts grid by "<Column>"
    Then Records should be sorted in descending order

    Examples:
      | Column               |
      | MSISDN              |
      | Status              |
      | SR/Order Category   |
      | SR/Order Type       |



    # ====================================================================
    #			Audit Log
    #=======================================================================
    @login @AO-REG-059 @AO-REG-055
    @AO-REG-118 @AO-REG-100 @AO-REG-060 @AO-REG-062

    Scenario:  Verify audit log in db
    Given User is logged into CRM
    Then check audit log in db

    @noLogin
    Scenario: Agent Password management Verify user is redirected to CRM Login screen on clicking “Cancel” button
    Given user is on the CRM login page
    When user enters valid active user ID and password
    Then security question page should be displayed
    And a security question should be displayed
    When User clicks Login Btn
    Then user is on the CRM login page

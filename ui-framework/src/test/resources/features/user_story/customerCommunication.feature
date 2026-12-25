@CustomerCommunication @customerCommunication2 @login
Feature: Customer Communication and Notification test cases

   @smoke @regression @CustomerCommunicationAndNotification @TC_CUST_NTF_008 @CN-REG-041
  Scenario: Verify notification trigger using configured template and channel
    Given User navigates to Notification Configuration screen
    When User creates notification template
    And User configures SMS WhatsApp and Email channels
    And User selects valid notification date range
    And User submits notification configuration
    Then Notification configuration should be saved successfully
    And User Navigate To Notification Checker View
    Then User Approve and Save Template

   @smoke @sanity @regression @CustomerCommunicationAndNotification @TC_CUST_NTF_008 @CN-REG-016
  Scenario Outline: Verify notification is triggered and sent using configured customer preference, template and channel.
    Given User is on Customer360 Dashboard
    And User Access Communication Tab
    Then User access navigate to "SEND SMS"
    And User search template "temp_mrk"
    And Open Push SMS template
    When User enter template details and send sms
    Then template is populated in SMS tab

  @regression @CN-REG-02
  Scenario: Verify template is fetched using Template ID and mode of communication
    Given User navigates to Notification Maker View
    And User is On Notification maker view
    Then User Search "<template_id>"

    Examples:
      | template_id |
      | temp_mrk    |

  @regression @CN-REG-010 @customerNotification
  Scenario: Verify restricted HNI/VVIP communication visibility
    When User searches customer using "<MSISDN>"
    And User opens Customer Communication section
    Then Valid Agent can view communication of customer for "<MSISDN>"

    Examples:
      | MSISDN     |
      | 8411001663 |
      | 9496095942 |

  @regression @CustomerCommunicationAndNotification @CN-REG-008 @CN-REG-028
  Scenario: Filter customer communication records from three days ago to today
    Given User is on Customer360 Dashboard
    And User opens Customer Communication section
    When user clicks the communication filter icon
    And user selects communication date range from 3 days ago to today
    Then Validate Filtered Communication data

  @regression @CustomerCommunicationAndNotification
  @CN-REG-003 @CN-REG-018 @CN-REG-042
  @CN-REG-017
  @CN-REG-037
  Scenario: Verify dynamic parameters are populated and OTP is masked in SMS view
  	Given User is on Customer360 Dashboard
  	And User Access Communication Tab
  	Then User access navigate to "SEND SMS"
  	And User search template "OTP-SMS-EVENT"
  	And Open Push SMS template
  	Then dynamic parameter "OTP" with placeholder "%placeholder1%" should be displayed
  	When user enters "876543" in dynamic parameter "OTP"
  	Then SMS preview should contain "876543"
  	And SMS preview should not contain "%placeholder1%"
  	When user submits the Push SMS
  	Then Push SMS should be sent successfully
  	And User access navigate to "SMS"
  	Then OTP "876543" should be masked as "XXXXXX" in SMS view
  	
  
  @regression @CustomerCommunicationAndNotification
   @CN-REG-007 
   @CN-REG-024 
   @CN-REG-025 
   @CN-REG-026 
   @CN-REG-027
   @CN-REG-035
	@xyz
  Scenario Outline: Verify communication search by Sender ID Receipt ID Subject and Email Text
    Given User is on Customer360 Dashboard
    And User Access Communication Tab
    Then User access navigate to "<comm_mode>"
    When User searches Email Communication by "<field>" using "<searchValue>"
    Then only matching Email Communication records should be displayed for "<field>" using "<searchValue>"

    Examples:
   | comm_mode | field         | searchValue                       |
   | EMAIL     | Sender ID     | donotreply@vodafoneidea.com       |
   | EMAIL     | Receipt ID    | test@tcs.com                      |
   | EMAIL     | Subject       | low data alert                    |
   | EMAIL     | Email Text    | User account created successfully |
   | EMAIL     | negative case | this msg is not available         |
   
     @regression @CustomerCommunicationAndNotification
   @CN-REG-007 
   @CN-REG-024 
   @CN-REG-025 
   @CN-REG-026 
   @CN-REG-027
   @CN-REG-035

  Scenario Outline: Verify communication search by Invalid Sender ID Receipt ID Subject and Email Text
    Given User is on Customer360 Dashboard
    And User Access Communication Tab
    Then User access navigate to "<comm_mode>"
    When User searches Email Communication by "<field>" using "<searchValue>"
    Then "No Data Found" msg should display

    Examples:
   | comm_mode | field         | searchValue                       |
   | EMAIL     | negative case | this msg is not available         |
   
   
  @regression @CustomerCommunicationAndNotification
  @CN-REG-019
  @CN-REG-020
  @CN-REG-034
  @CN-REG-036
  Scenario Outline: Verify SMS search when no matching result is found
    Given User is on Customer360 Dashboard
    And User Access Communication Tab
    Then User access navigate to "<comm_mode>"
    When User searches SMS Communication by "<field>" using "<searchValue>"
    Then only matching SMS Communication records should be displayed for "<field>" using "<searchValue>"
    Examples:
   | comm_mode | field         | searchValue                       |
   | SMS       | negative case | this msg is not available         |
   | SMS       | Sender ID     | VG-ViCare-S         			   |
   | SMS       | Keyword       | OTP                               |

   


  @smoke @regression @CustomerCommunicationAndNotification @CN-REG-021
  Scenario: Filter customer communication records from three days ago to today
    Given User is on Customer360 Dashboard
    And User Access Communication Tab
    When user clicks the communication filter icon
    And user selects communication date range from 3 days ago to today
    Then the selected communication date range should be displayed correctly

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

  @smoke @regression @customer_communication
  Scenario Outline: Verify customer communication history
    When User searches customer using "<MSISDN>"
    And User opens Customer Communication section
    Then SMS communication history should be displayed
    And Email communication history should be displayed

    Examples:
      | MSISDN     |
      | 7474451212 | # IOIP++
      | 9878529179 | # IOIP Individual 
      
      
      
    @regression @CustomerCommunicationAndNotification
    @CN-REG-022
	@CN-REG-023
    @CN-REG-052
  	@CN-REG-032
	@CN-REG-033

  	Scenario: Verify Genesys Unify communication emails are available on CRM UI
  	 Given User is on Customer360 Dashboard
 	 And User opens Customer Communication section
  	 When User access navigate to "<comm_tab>"
   	 And User selects email category "<category>"
  	 Then Genesys Unify communication emails should be displayed
  	 
  	 Examples: 
  	 	| comm_tab | category 	   |
  	 	| EMAIL    | Unifyd Emails |
  	 	#| SMS	   | Billing SMS   |
  	 	#| SMS	   | CRM SMS       |
  	 	#| SMS	   | Alert SMS     |
  	 	
  	 	
  	@regression @CustomerCommunicationAndNotification
  	@CN-REG-032
	@CN-REG-033

  	Scenario: Verify that CRM Service SMS Dropdown visible
  	 Given User is on Customer360 Dashboard
 	 And User opens Customer Communication section
  	 When User access navigate to "<comm_tab>"
   	 And User selects email category "<category>"
  	 Then SMS should be displayed
  	 
  	 Examples: 
  	 	| comm_tab | category 	   |
  	 	| SMS	   | Billing SMS   |
  	 	| SMS	   | CRM SMS       |
  	 	| SMS	   | Alert SMS     |

Feature: Smoke Testing

  @smoke
  Scenario: (3)Verify agent details shown on dashboard
    Then Agent details should be displayed

  @smoke
  Scenario: (4)Verify that the user is able to search a invalid customer number
    And User enters a  invalid number and search it
    Then popup with correct error message will appear

  @smoke
  Scenario: (5)Verify that the Customer 360 view is displayed properly.
    And User enters a number and search it
    And User is on customer 360 view
    And User details are present
    And Widgets are present

  @smoke
  Scenario: (6)User is Navigating to Queue module
    Given User clicks on queue module
    Then User navigates to queue module

  @smoke
  Scenario: (7)User is Navigating to Admin module
    Given User clicks on admin module
    Then User navigates to admin module

  @smoke @token
  Scenario: (8)Verify that the user is able to access and obtain a token
  	And User enters a number and search it
  	And User is on customer 360 view
  	When User click on Token Button
  	And Click on Get New Token
  	Then Token number should display 

  @smoke
  Scenario: (9)Verify that the user is able to view and check all Service Requests.
    And User enters a number and search it
    And User is on customer 360 view
    And User clicks on SR button
    Then User verify SR Displayed

  Scenario: (10)Verify that the user is able to raise a new Service Request
    And User enters a number and search it
    And User is on customer 360 view
    And User clicks on SR logo
    Then User Click on Add SR Button
    When User Enters SR details
    And User Submit Details
    Then User Confirms the SR Creation
    And SR is Created

  Scenario: (11)Verify that the user is able to view the customer interaction history.
    And User enters a number and search it
    And User is on customer 360 view
    And User clicks on IR button
    Then User verify IR Displayed

  Scenario: (12)Verify the Bulk Upload functionality
    Given User clicks on admin module
    And User navigate to Bulk Lead Generation
    And User is on upload file page
    When User Upload file
    And File is ready to submit
    And User clicks on Upload button
    When is Modal is Displayed
    Then is file uploaded in process
    And Close the pop-up

  Scenario: (13)Verify the Alert Message configuration.
    Given User clicks on admin module
    And User navigates to Alert Message Configuration
    When User Upload AlertMsg file
    And File is ready to submit
    And User clicks on Upload button
    When is Modal is Displayed
    Then is file uploaded
    And Close the pop-up
    And User navigates to Checker view

  Scenario: (14)Verify the Create and Cancel Lead functionality
    When User navigate to Create Lead
    When User fills Create Lead form
    When User fills personal details
    When User fills address details
    When User fills other details
    When User submits the create lead form
    Then Lead creation popup should be displayed

  Scenario: (15)Verify the Empowerment Matrix
    Given User clicks on admin module
    Then User navigates to Empowerment Matrix Configuration
    When User Upload empowermentMatrix file
    And File is ready to submit
    And User clicks on upload button in emp matrix page
    When is Modal is Displayed
    Then is file uploaded
    And Close the pop-up

  Scenario: (16)Verify the list of menu working properly shown under the profile icon
    When User Click on profile button
    And User Click on Update KBA
    And Update KBA pop-up displayed
    And User close KBA popup
    When User Click on profile button
    And User clicks on Change Password
    Then Change password popup should display
    And Close the change password modal
    When User Click on profile button
    And User click on Switch Group
    And User Select group to switch
    Then User Postion is changed
    And User click on Switch Role and select the desired role
    Then User Role is changed
    When User Click on profile button
    And User click on logout
    Then User should Logout

  Scenario: (17)Verify that user able to open the order dashboard
    Given User clicks on admin module
    And User navigates to OM module

  Scenario: (18)Verify that user able to create the order from CRM portal(Screen)
    Given User is navigated to customer360
    And User clicks on SR logo
    And User clicks on Add Order
    When User fills order details
    And User Submit Order
    And User Confirm Order
    Then Order is created

  Scenario: (19) Verify that user able to create the order via bulk upload
    Given User clicks on admin module
    And User navigate to Bulk Order Creation
    And User is on upload file page
    When User Upload BOC file
    And File is ready to submit
    And User clicks on Upload button
    When is Modal is Displayed
    Then is file uploaded in process
    And Close the pop-up

  Scenario: (20) Verify that user restrict the duplicate order creation
    Given User is navigated to customer360
    And User clicks on SR logo
    And User clicks on Add Order
    When User fills duplicate order details
    And User Submit Order
    And User Confirm Order
    Then Duplicate Order is created

  Scenario: (21) Verify that user able to cancel the order
    Given User is navigated to customer360
    And User navigate to Order Tab
    Then Orders are displayed
    When User selects any order
    And User clicks on cancel button
    And User enters remark and submits
    And User confirms cancellation
    Then User should see cancellation result

  Scenario: (23)Verify that the Last 5 Orders section is displayed on the Agent Dashboard
    Given User is navigated to customer360
    And User navigate to Order Tab
    Then Orders are displayed

  Scenario: (24) Draft Order Creation from CRM Portal
    Given User is navigated to customer360
    And User clicks on SR logo
    And User clicks on Add Order
    When User fills order details
    And User Save Order
    Then Order is Saved as Draft

  @smoke
  Scenario: Verify customer communication history
    When User searches customer using "<MSISDN>"
    And User opens Customer Communication section
    Then SMS communication history should be displayed
    And Email communication history should be displayed

    Examples:
      | MSISDN     |
      | 9878529179 |
    #  
  @smoke @srcreation
  Scenario: Verify that user is able to raise a new Enterprise Request SR
    And User enters a number and search it
    And User is on customer 360 view
    And User opens Call Wrap up from Quick Links
    Then User Click on Add SR Button
    When User Enters SR details
    And User Submit Details
    Then User Confirms the SR Creation
    And SR is Created
    
  @smoke @interaction
  Scenario: Verify interaction is automatically created when valid MSISDN is searched
  	And User enters a number and search it
  	And User is on customer 360 view
  	When User opens Interaction tab
  	Then Interaction table should be displayed
  	And Latest interaction record should be displayed
  	And Latest interaction basic details should be valid
  	And Latest interaction should be created within 10 minutes
  	And Latest interaction agent username should match logged in user
  	
  	
  @smoke @srcreationandverification
  Scenario: Verify that user is able to raise a new Enterprise Request SR
    And User enters a number and search it
    And User is on customer 360 view
    And User opens Call Wrap up from Quick Links
    Then User Click on Add SR Button
    When User Enters SR details
    And User Submit Details
    Then User Confirms the SR Creation
    And SR is Created
    When User opens SR History from Quick Links
    Then Created SR should be displayed in SR History
    When User opens created SR details
    Then SR Activity Log should display event details
    
    
  @smoke @srconfiguration @checkerapproval
  Scenario: Configure Enterprise Request SR and approve it from checker view
    Given User clicks on admin module
    When User opens SR Configuration from Admin module
    And User opens SR Configuration setup page
    And User selects SR Category as "REQUEST"
    And User selects SR Type as "Enterprise"
    And User selects SR Sub Type as "Request"
    And User selects SR Sub Sub Type as "En Sb"
    And User selects FLC type as "NFLC"
    And User selects Is FLC Applicable as "No"
    And User adds NFLC details with state "Gujarat", primary queue "GUJ_SUCCESS_QUEUE", TAT "10", applicable value "No" and outcome "Closed"
    And User submits SR Configuration
    Then SR Configuration should be sent for approval successfully
    When User opens SR Configuration Checker View
    And User approves the recently created SR Configuration for category "REQUEST", type "Enterprise", sub type "Request" and sub sub type "En Sb"
    Then SR Configuration approval should be saved successfully

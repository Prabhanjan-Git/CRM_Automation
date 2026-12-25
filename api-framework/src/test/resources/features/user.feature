@api @um @createUser
Feature: Create User API
  The createUser API should create users using valid data
  and reject invalid, incomplete, duplicate, malformed,
  or unsupported requests.

  @smoke @positive @createNewUser
  Scenario: Create a user successfully
    When user creates a user using "createUser.json"
    Then status code should be 200
    And business status should be "SUCCESS"
    And response ID should not be empty
    And created user ID should not be empty
    And created username should match generated username
    And response time should be less than 5000 milliseconds

  @negative @authentication
  Scenario: Reject create user request with invalid authorization token
    When user creates a user using "createUser.json" with invalid authorization token
    Then status code should be between 400 and 499

  @negative @mandatoryFields
  Scenario Outline: Reject create user request when a mandatory field is missing
    When user creates a user using "createUser.json" without field "<fieldName>" under "<parentPath>"
    Then status code should be between 400 and 499
    And business status should be "FAILURE"
    And business error description should not be empty

    Examples:
      | parentPath  | fieldName       |
      | root        | applicationName |
      | userDetails | firstName       |
      | userDetails | lastName        |
      | userDetails | userName        |
      | userDetails | emailId         |
      | userDetails | msisdn          |
      | userDetails | primaryRole     |
      | userDetails | roles           |
      | userDetails | circles         |

  @negative @formatValidation
  Scenario: Reject create user request with invalid email
    When user creates a user using "createUser.json" with field "userDetails.emailId" value "invalid-email"
    Then status code should be between 400 and 499
    And business status should be "FAILURE"
    And business error description should not be empty

  @negative @formatValidation
  Scenario Outline: Reject create user request with invalid mobile number
    When user creates a user using "createUser.json" with field "userDetails.msisdn" value "<mobileNumber>"
    Then status code should be between 400 and 499
    And business status should be "FAILURE"
    And business error description should not be empty

    Examples:
      | mobileNumber |
      | 12345        |
      | abcdefghij   |
      | 12345678901  |

  @negative @boundary
  Scenario: Reject create user request with oversized first name
    When user creates a user using "createUser.json" with oversized first name
    Then status code should be between 400 and 499
    And business status should be "FAILURE"
    And business error description should not be empty

  @negative @duplicate @regression @AO-REG-002
  Scenario: Reject duplicate username
    When user creates two users with the same username using "createUser.json"
    Then status code should be between 400 and 499
    And business status should be "FAILURE"
    And business error description should not be empty

  @regression @AgentOnBoarding @negative @formatValidation @AO-REG-003
  @AO-REG-239
  Scenario: Reject create user request with empty username
    When user creates a user using "createUser.json" with field "userDetails.userName" value ""
    Then status code should be between 400 and 499
    And business status should be "FAILURE"
    And business error description should not be empty

    Examples:
      | testCaseId | username                              |
      | AO_REG_003 | ""                                    |
      | AO_REG_003 | " "                                   |
      | AO_REG_003 | "ab"                                  |
      | AO_REG_003 | "thisusernameiswaytoolongforthefield" |
      | AO_REG_003 | "user name"                           |
      | AO_REG_003 | "@username"                           |
      | AO_REG_003 | "user#123"                            |
      | AO_REG_003 | "123456"                              |
      | AO_REG_003 | "_username"                           |
      | AO_REG_003 | "username_"                           |
      | AO_REG_003 | "user--name"                          |
      | AO_REG_003 | "äbcdef"                              |

  @positive @AO-REG-004
  Scenario: Create a user successfully
    When user creates a user using "createUser.json"
    Then status code should be 200
    And business status should be "SUCCESS"
    And response ID should not be empty
    And created user ID should not be empty
    And created username should match generated username
    Then Password should be in db

  @negative @malformedJson
  Scenario: Reject malformed create user JSON
    When user sends a malformed create user request
    Then status code should be between 400 and 499

  @negative @contentType
  Scenario: Reject create user request with unsupported content type
    When user creates a user using "createUser.json" with unsupported content type
    Then status code should be between 400 and 499

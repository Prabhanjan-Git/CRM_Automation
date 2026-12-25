@getSRDetails
Feature:  GET SR DETAILS


Scenario: Get SR details with valid SR number
  When SR details are fetched using "getSRDetails.json" and SR number "GUJS00000051987"
  Then the latest API HTTP status should be 200
  And response field "getSRdeatilsResponse.statusCode" should equal "SCSS_100"
  And response field "getSRdeatilsResponse.srNumber" should not be empty

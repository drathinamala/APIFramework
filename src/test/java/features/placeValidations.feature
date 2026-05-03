Feature: Validate Add Google APIS'

  Scenario Outline: Validate add place API with valid data
    Given Add Place Payload with "<name>" "<language>" "<address>"
    When user calls "AddPlaceAPI" with "POST" http request
    Then I should receive a response with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And verify place_id generated and maps to "<name>" using "GetPlaceAPI" response
    And delete place_id generated and delete the "<name>" using "DeletePlaceAPI" response
Examples:
    | name          | language | address         |
    | Jenmore Place | Spanish  | 257 Jenmore Ave |
    | Bremont Place | French   | 500 Bremont Ave |
    

    





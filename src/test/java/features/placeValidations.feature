Feature: Validating Place APIs

  Scenario Outline: Verify if place is added successfully by using AddPlaceAPI
    Given Add place payload with "<name>" "<language>" "<address>"
    When user calls "addPlaceApi" using "POST" http request
    Then the API call got success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And verify place_id created maps with "<name>" using "getPlaceApi"

    Examples:
      | name      | language | address           |
      | Demo Name | English  | Vashi Navi Mumbai |
   #   | New Name  | Marathi  | Goa Bardez        |
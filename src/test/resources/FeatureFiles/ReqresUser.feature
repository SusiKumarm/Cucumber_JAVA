@API
Feature: Reqres Single User API Validation

  @Smoke
  Scenario: Validate single user details
    Given I set the base URI for the Reqres API
    And I set query parameter "page" as "2"
    When I send a GET request to "/api/users/2"
    Then the response status code should be 200
    And the response should contain the user with first_name "Janet"

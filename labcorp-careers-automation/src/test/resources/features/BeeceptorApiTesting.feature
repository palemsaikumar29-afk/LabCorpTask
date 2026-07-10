@labcorp
Feature: API Request Validation for Beeceptor

  Scenario: Validate GET request fields and headers
    When I perform a GET request to the Beeceptor endpoint "https://echo.free.beeceptor.com/sample-request?author=beeceptor"
    Then the response should include and validate fields such as path, ip, and all headers

  Scenario: Validate POST request status
    When I perform a POST request with the order payload
    Then the order status should be "processing"
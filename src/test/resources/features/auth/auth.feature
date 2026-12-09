@auth
Feature: Customer authentication
  As a registered ShopEase customer
  I want to sign in securely
  So that only I can see my account

  @smoke @positive
  Scenario: Successful login returns tokens
    When I log in with username "emilys" and password "emilyspass"
    Then the response status code should be 200
    And the login response should contain an access token and a refresh token
    And the response field "username" should be "emilys"

  @negative
  Scenario: Wrong password is rejected
    When I log in with username "emilys" and password "wrong-password"
    Then the response status code should be 400
    And the response message should be "Invalid credentials"

  @negative
  Scenario: Missing password is rejected
    When I log in with username "emilys" and no password
    Then the response status code should be 400
    And the response message should be "Username and password required"

  @positive
  Scenario: Logged-in user can read their profile
    Given I am logged in as "emilys" with password "emilyspass"
    When I request my profile
    Then the response status code should be 200
    And the response field "username" should be "emilys"

  @negative
  Scenario: Profile without a token is unauthorised
    When I request my profile
    Then the response status code should be 401
    And the response message should be "Access Token is required"

  @negative
  Scenario: Profile with an invalid token is unauthorised
    Given I use the access token "not-a-real-token"
    When I request my profile
    Then the response status code should be 401
    And the response message should be "Invalid/Expired Token!"

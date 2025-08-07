Feature: Swag Labs Login Functionality
 
  Background:
    Given The user is on the Swag Labs login page
 
  Scenario: Successful login with valid credentials
    When The user enters username "standard_user"
    And The user enters password "secret_sauce"
    And The user clicks the login button
    Then The user should be redirected to the inventory page
 
  Scenario: Login attempt with locked out user
    When The user enters username "locked_out_user"
    And The user enters password "secret_sauce"
    And The user clicks the login button
    Then An error message should be displayed indicating the user is locked out
 
  Scenario: Login attempt with problem user
    When The user enters username "problem_user"
    And The user enters password "secret_sauce"
    And The user clicks the login button
    Then The user should be redirected to the inventory page with potential UI issues
 
  Scenario: Login attempt with performance glitch user
    When The user enters username "performance_glitch_user"
    And The user enters password "secret_sauce"
    And The user clicks the login button
    Then The user should be redirected to the inventory page with delayed loading
 
  Scenario: Login attempt with error user
    When The user enters username "error_user"
    And The user enters password "secret_sauce"
    And The user clicks the login button
    Then The user should be redirected to the inventory page with error elements
 
  Scenario: Login attempt with visual user
    When The user enters username "visual_user"
    And The user enters password "secret_sauce"
    And The user clicks the login button
    Then The user should be redirected to the inventory page with visual inconsistencies
 
  Scenario: Login attempt with invalid credentials
    When The user enters username "invalid_user"
    And The user enters password "wrong_password"
    And The user clicks the login button
    Then An error message should be displayed indicating invalid credentials
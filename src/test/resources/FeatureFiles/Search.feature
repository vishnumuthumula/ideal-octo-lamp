Feature: Search Functionality

Scenario: User Searches for a valid product
    Given User Opens the Application
    When user enters valid product "HP" into search box
    And user clicks on search  button
    Then User should be displayed with valid results in search results page

Scenario: User Searches for a invalid product
    Given User Opens the Application
    When user enters unlisted product "Honda" into search box
    And user clicks on search  button
    Then Search result page should be displayed with a valid message

Scenario: User Searches without a product
    Given User Opens the Application
    When user doesnt enter any product details
    And user clicks on search  button
    Then Search result page should be displayed with a valid message
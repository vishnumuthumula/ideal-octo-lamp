Feature: Login Functionality

Scenario Outline: Login With Valid Credentials
    Given User Navigates to login page
    When User enters valid email address <username>
    And User enters valid password <password>
    And User Clicks on Login Button
    Then User is successfully Logged in
    Examples:
    |username                |password  |
    |ciyac99347@jysnk.com    |qwerty1234|
    |xadal89069@emailkeep.com|qwerty1234|
    |9i8a7anemw@tanpony.com  |1234qwerty|

Scenario: Login With Invalid Credentials
    Given User Navigates to login page
    When User enters invalid email address
    And User enters invalid password "qwerty112234"
    And User Clicks on Login Button
    Then Valid Warning Message about invalid credentials Should Be displayed

Scenario: Login With valid Email, Invalid Password
    Given User Navigates to login page
    When User enters valid email address "ciyac99347@jysnk.com"
    And User enters invalid password "qwerty112234"
    And User Clicks on Login Button
    Then Valid Warning Message about invalid credentials Should Be displayed

Scenario: Login With invalid Email, valid Password
    Given User Navigates to login page
    When User enters invalid email address
    And User enters invalid password "qwerty1234"
    And User Clicks on Login Button
    Then Valid Warning Message about invalid credentials Should Be displayed

Scenario: Login Without Credentials
    Given User Navigates to login page
    When User doesn't enter any email
    And User doesn't enter any password
    And User Clicks on Login Button
    Then Valid Warning Message about invalid credentials Should Be displayed




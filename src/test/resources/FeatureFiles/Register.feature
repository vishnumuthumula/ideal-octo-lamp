Feature: Registration Functionality

Scenario: Regsiter With Only Mandatory Fields
    Given  User Navigates to Register Account Page
    When User Enters the details into below fields
    |firstName      |Bell               |
    |LastName       |Bottom             |
    |password       |1234qwerty         |
    |ConfirmPassword|1234qwerty         |
    |telephone      |1234567890         |
    And User selects privacy policy check box
    And User Click on continue button
    Then User account is created successfully

Scenario: Regsiter With All Fields
    Given  User Navigates to Register Account Page
    When User Enters the details into below fields
    |firstName      |Bell                  |
    |LastName       |Bottom                |
    |password       |1234qwerty            |
    |ConfirmPassword|1234qwerty            |
    |telephone      |1234567890            |
    And User selects Yes for Subscribe for NewsLetter Option
    And User selects privacy policy check box
    And User Click on continue button
    Then User account is created successfully

Scenario: Regsiter With Duplicate Email Address
    Given  User Navigates to Register Account Page
    When User Enters the details into below fields with duplicate email
    |firstName      |Bell               |
    |LastName       |Bottom             |
    |email          |123qwerty5@sdfd.com|
    |password       |1234qwerty         |
    |ConfirmPassword|1234qwerty         |
    |telephone      |1234567890         |
    And User selects privacy policy check box
    And User Click on continue button
    Then User should get a proper warning message about duplicate email.

Scenario: Regsiter Without providing any details
    Given User Navigates to Register Account Page
    When User doesn't enter any details
    And User Click on continue button
    Then User should get a proper warning message for every mandatory field.





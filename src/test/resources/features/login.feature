Feature: Login Validation

  Scenario Outline: Verify login with invalid credentials
    Given User navigates to Sauce Demo application
    When User logs in with username "<username>" and password "<password>"
    Then User should see error message containing "Epic sadface"

    Examples:
      | username       | password      |
      | invalid_user   | wrong_password|
      | locked_out_user| secret_sauce  |
      |                | secret_sauce  |
      | standard_user  |               |

@regression @login
Feature: WebdriverUniversity.com - Login Portal Page

  Background: Pre Conditions
    Given I navigate to the webdriveruniversity.com homepage
    When I click on the Login Portal button


  Scenario: Valid Login Access
    And I type a username
    And I type a correct password
    And I click on login button
    Then I should be presented with a successful login message in an alert box

  @smoke @ignore
  Scenario: Invalid Login Access
    And I type a username
    And I type an incorrect password
    And I click on login button
    Then I should be presented with a unsuccessful login message in an alert box
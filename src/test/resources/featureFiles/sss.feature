Feature: Login Feature
#Description

Background:
Given I am in the login page
@smoke
Scenario: Valid Scenario
    
    When I insert valid email
    When I insert valid Password
    When I click on login button
    Then I should be navigated to the Dashboard
 
Scenario: Invalid Scenario
  
    When I insert invalid email
    When I insert invalid Password
    When I click on login button
    Then I should see an error message
@smoke
Scenario Outline:
    When I insert invalid '<email>' and '<Password>'
  
    When I click on login button
    Then I should see an error message
  
Examples:
|email        |Password|
|john@do3e.com|2345ssdr|
|doe@do3e.com |3421ader|

@Total
Feature: verify a login functionality

  Background: 
    Given user navigate to url
    And user need to click loginbtn
    When user enter "kumar.naresh155@gmail.com" and "Nani@6652" on loginpage
    And user click a loginn btn

  @login @test
  Scenario: verify a homepage
    When click on settings button
    Then click a logout btn

  @new
  Scenario: create new page
    Then user able to see a home page

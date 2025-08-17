Feature: verify a login functionality

  Scenario: click a btn
    Given user navigate to url
    And user need to clic loginbtn
    When user enter a username  and password on loginpage
    And user click a loginn btn
    Then use able to see a home page and close it

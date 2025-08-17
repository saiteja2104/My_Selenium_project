Feature: verify a login functionality

  Scenario Outline: click a btn
    Given user navigate to url
    And user need to clic loginbtn
    # When user enter a "kumar.naresh155@gmail.com"  and "Nani@6652" on loginpage
    When user enter a <usernames> and <passwords> on loginpage
    And user click a loginn btn
    Then use able to see a home page and close it

    Examples: 
      | usernames                     | passwords    |
      | "kumar.naresh155@gmail.com"   | "Nani@6652"  |
      | "raviralasaiteja21@gmail.com" | "Saiteja@21" |

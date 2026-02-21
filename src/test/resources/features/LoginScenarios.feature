Feature: Login Scenarios

  @Smoke
  Scenario: Verifying user is directed to the dashboard page after logging in
    Given a user is on the login page "https://chroma.mexil.it/site/login"
    When the user enters username "general@teacher.com" in the username text box and enters password "123456" in the password text box
    And clicks on the Sign In button
    Then the user is directed to the dashboard page that has url "https://chroma.mexil.it/site/dashboard"

  @Smoke
  Scenario: Outro cenário reaproveitando código
    Given a user is on the login page "https://chroma.mexil.it/site/login"
    When the user enters username "general@teacher.com" in the username text box and enters password "123456" in the password text box
    And clicks on the Sign In button
    Then the user is directed to the dashboard page

  @DataDrivenTesting
  Scenario Outline: Verifying several users
    Given a user is on the login page "https://chroma.mexil.it/site/login"
    When the user enters username "<Several Usernames>" in the username text box and enters password "<password>" in the password text box
    And clicks on the Sign In button

    Examples:
      | Several Usernames       | password |
      | test@test.com           |   123456 |
      | chroma@test.com         |   789xyz |
      | tech@test.com Usernames |   321hjk |

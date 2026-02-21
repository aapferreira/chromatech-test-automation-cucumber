Feature: Other Scenarios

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

Feature: login

@smoke
Scenario: login with valid credentials

Given User is on the homepage
When User clicks the sign in
Then Login popup should appear
When User Login with the valid username "bboldner@test.intershop.de" and password "!InterShop00!"
Then User should be logged in
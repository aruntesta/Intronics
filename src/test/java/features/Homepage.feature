Feature: Homepage 

@smoke
  Scenario: Verify home page loads correctly
    Given User is on the homepage
    Then the home page should display the banner
    And the navigation menu should be visible
    And the logo should be visible
    And featured products should be displayed

Feature: search the products

Scenario: User searches for a product and verifies the results

Given User is on the homepage
When User searches the productName "Netgear WAGL102"
Then Search results should list the product
And The result should match with the given productName "Netgear WAGL102"
Feature: Ecommerce Flow

  Scenario: Successful login
    Given User launches application
    When User logs in with valid credentials
    Then User should see home page

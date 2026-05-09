@Search
Feature: Search
  As a user i want to search the product successfully

  Scenario: User search product
    Given User open the web pokemon
    When User click CTA "PokeDex"
    When User type "Pikachu"
    Then User click search button
    When User click item pikachu
    Then User scrolling down to show all the details
    When User click button Explore more pokemon
    Then User scrolling down to show all pokemon
    Then User validate button load more
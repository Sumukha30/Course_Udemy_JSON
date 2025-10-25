
@tag
Feature: Error validation
  I want to use this template for my feature file
	
  @Errorvalidation
  Scenario Outline: Incorrect Logins
  	Given I landed on Ecomerce Page
    When Logged with username <name> and password <password>
    Then "Incorrect email or password." Message is displayed.

    Examples: 
      |  name           |   password   |   
      |  ksy@gmail.com  |   Test@12345  |  

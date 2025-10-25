
@tag
Feature: Purchase the Order from Ecomerce website
  I want to use this template for my feature file

	Background:
	Given I landed on Ecomerce Page
	
  @Regression
  Scenario Outline: Positive test of Submit the order test
    Given Logged with username <name> and password <password>
    When i add product <ProductName> to cart
    And checkout <ProductName> and Submit the Order
    Then "Thankyou for the order." Message is displayed on confirmation page.

    Examples: 
      |  name           |   password   |   ProductName    |
      |  ksy@gmail.com  |   Test@123   |   ZARA COAT 3    |
     

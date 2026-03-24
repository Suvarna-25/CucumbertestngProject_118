Feature: Login Functionality
 @login
 Scenario: valid login functionality for Rscodelabs
 Given user is on the login page
 When enter valid credentials
 Then user should be redirected to the homepage

  @login2
  Scenario Outline: valid login functionality for Rscodelabs
   Given user is on the login page
   When user provides username '<username>' and password '<password>'
   Then user should be redirected to the homepage
   Examples:

    | username | password |
    | user1    |  pass1   |
    | user2    |  pass2   |
    | user3    |  pass3   |

 @OrderPlacement
 Scenario:valid order placement functionality for Rscodelabs
   Given user is on the login page
   When enter valid credentials
   Then user should be redirected to the homepage
   And user clicks on  EcommerceExperience header
   And user searches and adds "Portable bluetooth speaker" and "wireless bluetooth headphones" to the cart
   And user clicks to the cart button
   And user clicks proceed to checkout button
   And user fills the address details and place the order
   Then order should be placed Successfully
   And user prints the order id and order details
   And user closes the browser


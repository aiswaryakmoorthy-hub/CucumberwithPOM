Feature: Place Order

#Background:User Login
#Given User is on login Page 
#When User enters "standard_user" and "secret_sauce"
#Then User should be on Home Page


Scenario: User Login
Given User is on login Page 
When User enters "standard_user" and "secret_sauce"
Then User should be on Home Page

Scenario: Add Item to cart  
Given User should be on Home Page
When User add item to cart
Then item must be added

#Scenario: Checkout order
#Given User is on cart page 
#When  User do checkout
#Then Should navigate to Checkout page

Scenario: Delete an Item


Given Cart must have items 
When  User delete an item
Then Should delete item from cart
 





 
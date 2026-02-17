Feature: Checking Login & Logout Functionalities of Swag Labs

Scenario: EndToEnd Testing Swag Labs Functionalities

Given User Should Open Chrome Browser
When  User Should Enter Url in Broswer
When  User Should Navigate Home Page
And   Enter Username ans Password in Edit Box
And   Click on Login PushButton
Then  Message Display Swag Labs Successfully
Then  Place handover on Sauce Lab BackPack item and Click
Then  Click on Add To Cart PushButton 
Then  Click on Continue Shopping PushButton 
And  User Should Place handover on Sauce Labs Bike Light item
And  Click on Add To Cart PushButton
And  Click On Checkout
Then User Should Quit Swag Labs Application

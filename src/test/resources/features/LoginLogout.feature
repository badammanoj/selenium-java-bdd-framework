Feature: Login Logout Functionality


Scenario: Login with Valid Credentials
Given User navigates to Sauce demo Application
Then User enters Valid Username and Password 
Then User User logs out
Then User verifies if application is redirected to login page after successful logout
Feature: User Authentication

Scenario: Register a newuser
Given user is on the parabank registration page
When user enters all the valid details
And submits the form
Then user should be registred successfully "Your account was created successfully. You are now logged in."


 Scenario: Successful Login with valid credentials
Given user is on ParaBank login page
When User enters valid username and password
And click on login
Then user shouldbe redirected to the accounts overview page and Title is "ParaBank | Accounts Overview"
Feature: Account Management
Scenario: view account after login
Given user is logedin
When user navigates to account overview
Then all accountsshould be listed with balance

Scenario: Open a new savings account
Given user is loged in
When user requests to open anew "SAVINGS" account
Then a new account should be created successfully
 
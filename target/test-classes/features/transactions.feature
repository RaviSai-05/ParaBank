Feature: Find Transactions
Scenario: search transaction by ID
Given user is logedin
When user when search transaction with id "12345"
Then transaction details should be displayed

Scenario: search transaction by amount
Given user is logedin
When user searxchestransaction with amount 500
Then matching transaction should be displayed
Feature: Loan Request

Scenario: Succesful loan request
Given user is logged in
When user request loan of 5000 with downpayment of 1000
Then loan should be approved
And a new account should be created

Scenario: Loan request is denied

Given user is logedin
When user request loan with invalid details
Then loan should be denied
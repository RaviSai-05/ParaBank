Feature: Fund Transfer

Scenario: Successfully Fund Transfer between accounts
Given user is loggedin
And user has two accounts with balance
When user transfers 500 fron account "A" to account "B"
Then transfer should be successfully
And source account balance should be reduced by 500
And destination account should be reduced by 500

  Scenario:  fund transfer fails with insufficent balance
  Given user is loggedin
  And user has balance less than 10000
  When user tries to transfer 10000
  Then an error message should be displayed
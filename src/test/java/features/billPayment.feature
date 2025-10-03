Feature: Bill Payment

Scenario: Successful Bill payment
Given user is loggedin
When user navigates to bill page
And enters payee details "John Deo" "123 Main St" "123456789"
And enters amount 100
And selects account for bill payment
Then bill should be paid successfully
And transaction should appear in account history

Scenario: Bill payment fails with invalid account number
Given user is logged in
When user entes a invalid account number for payment
Then an error message should be displayed


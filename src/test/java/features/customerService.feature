Feature: Customer Service
Scenario: Submit contact form
When user navigates to Contact us page
Andenter message "Need help with account"
And submit the form
Then confirmation message should be displayed

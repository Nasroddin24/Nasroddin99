

Feature: Test Facebook Application

@RegisterPage
Scenario: Validate The Register Page Functionality
Given user open register page url browser
When user enter first name and last name
And user enter username and password
#And user select date, month and year
#And user select gender
Then user click on register button 
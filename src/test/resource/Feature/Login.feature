Feature:Bishakha has created one feature file

Scenario: Login functionality
    Given user navigates to LoginPage
    When I enter Username and Password
    Then login should be successful
    
 @LoginPass
Scenario: Successful Login with Valid Credentials
Given User is on Home Page
When User Navigate to LogIn Page
And User enters UserName and Password
Then Message displayed Login Successfully
 
 @LogoutPass
Scenario: Successful Logout
When User Logout from the Application
Then Message displayed Logout Successfully
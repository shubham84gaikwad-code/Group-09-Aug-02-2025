Feature: To verify trains tab.
Scenario: Verify user can book train tickets.

Given User hit the URL
And User click on close login popup
#And User login to application using below credentials
And User select on Trains option
And User close Ai popup
And User click on "Book Train Tickets" option
When User click and enter "Pune" as a source city and select matched city "Pune"
And User enter "Nagpur" as a destination city and select matched city "Nagpur" 
And User select the travel date 5 days from today
And User select the travel class 
Then User click on search button

Feature:To validate the pizza hut functionality
Scenario Outline:validate the pizza hut order flow	
Given User launch pizzahut application with "<URL>"
When User wait for auto location black pop up screen
Then User close the pop up screen
And User see pop up for delivery asking for enter location
Then User type address as "<Location>"
And User select first auto populate drop down option
When User navigate to details page
Then User validate vegetarian radio button flag is off
And User clicks on Pizzas menu bar option
When User select add button of any pizza from recommended
Then User see that the pizza is getting added under your basket
And User validate pizza price plus Tax is checkout price
Then User validate checkout button contains Item count
And User validate checkout button contains total price count
Then User clicks on drinks option
And User select pepsi option to add into the basket
Then User see two items are showing under checkout button
And User see total price is more than before
Then User remove the pizza item from basket
And see Price tag got removed from the checkout button
And User see one item showing in checkout button
Then User clicks on Checkout button
And User see the minimum order required pop up is getting displayed

Examples:
|URL|Location|
|https://pizzahut.co.in/|kodungaiyur chennai|

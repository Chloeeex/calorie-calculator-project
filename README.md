# The Calories Calculator
## An Application That Helps You To Eat Healthier

**This application is designed to help people who are trying to keep track of their eating schedule and calories intake in order to obtain a healthy diet.** It allows users to record what and how much they ate for each meal and will calculate the total calories of the meal. In addition, this application suggests the amount of calories taken daily based on the user's weight, height, and age. 

Another feature of this application is that it recommends a combination of ingredients with nutrition information when the general categories of food wanted is provided to the application. *For example, if the user wants a meal of one kind of red meat, two kinds of vegetable, one kind of fruit, the application will give combinations of ingredients recorded in the application with the amount of protein, fat, carbohydrate, and other nutrients in each combination.* The application will come with a list of food that are common, users can also add other food into the application. I’m interested in designing such a project because it will be helpful to me. I have a terrible eating style and it is threatening my health. When I tried to adjust my eating style I noticed that I have no idea how much I am eating, and I don’t have time to design a healthy meal. This application saves a lot of time and energy for me by recording what I have been eating and what I should eat.






## User Stories 
- As a user I want to be able to add my height, weight, and age to my profile
- As a user, I want to be able to add a food with its mass and nutrition information to my meal of the day
- As a user, I want to be able to remove a food from my meal of the day
- As a user, I want to be able to change information about a food in my meal of the day
- As a user, I want to be able to view the list of all food consumed a day
- As a user, I want to be able to specify number of types of ingredients that I want to get a suggested combination on
- As a user, I want to be able to save my calorie calculator (including profile and all food consumed and recorded) to file
- As a user, I want to be able to reload my calorie calculator from file






## Instruction for End User
 - You can add food to any meal by clicking name of the meal you want to add the food to on the left side of the calorie calculator window, and then click the "add" button on the left down corner of then window. You can put related information about the food in the pop up window, once you are done, click "ok" button. 
 - You can remove a food from any meal by clicking name of the meal you want to remove a food from on the left side of the window. In all food added to the meal, click the food you want to remove and then click the "remove" button on the down left corner.
 - You can view specific category of food in any meal by clicking filter button on left down corner of any tab of meal and choosing the category in the dropdown box of the pop up window, then click the "ok" button.
 - You can save the calorie calculator by clicking the "save" button on the home page of the application.
 - You can load the calorie calculator by clicking the "load" button on the home page of the application.
 - You can find the gif I put in the calorie calculator by visiting https://giphy.com/stickers/luna-cursed-crunchy-cat-meme-Wf9dyOrB0nGJn5FIYf.






## Event Logging Example
Wed Mar 26 21:31:06 PDT 2025 \
The food pepper is added to lunch!! \
Wed Mar 26 21:31:34 PDT 2025 \
The food apple is added to breakfast!! \
Wed Mar 26 21:32:07 PDT 2025 \
The food chicken is added to dinner!! \
Wed Mar 26 21:33:26 PDT 2025 \
The food banana is added to snacks!! \
Wed Mar 26 21:33:37 PDT 2025 \
The food chicken is removed from dinner!! \
Wed Mar 26 21:33:42 PDT 2025 \
The food banana is removed from snacks!! \
Wed Mar 26 21:33:46 PDT 2025 \
The food pepper is removed from lunch!! \
Wed Mar 26 21:33:50 PDT 2025 \
The food apple is removed from breakfast!!





## Refactor Suggestions
There were several places in this project that I could refactor to improve the design. First of all, I would like to refactor the FoodCollection class. The `isThereNo...` methods in the FoodCollection class had same implementation, just the food lists they operated on are different. I considered to have a `isThereNoFood` method that taks the food list as a parameter to reduce duplication. I would do similar thing to the `suggest...` methods as they also had almost the same implementation. Also, I wanted to improve cohesion of the MealTab class. In the MealTab class there were methods that do both changing the state of the calorie calculator and updating the GUI, I would refactor MealTab so those methods only update the GUI. In addition, the BreakfastTab, LunchTab, DinnerTab, and SnacksTab were individual classes that extended MealTab, but they did not have specific functionalities. I considered removing them and having instances of MealTab to be tabs for breakfast, lunch, dinner, and snacks instead.
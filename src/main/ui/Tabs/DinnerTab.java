package ui.tabs;

import ui.CalorieCalculatorGUI;

// the tab that displays all food added to dinner and allow addition and removel of a food from dinner
public class DinnerTab extends MealTab {

    // REQUIRES: CalorieCalculatorGUI controller that holds this tab
    // EFFECTS: create a new dinner tab with a controller and meal
    public DinnerTab(CalorieCalculatorGUI controller, String meal) {
        super(controller, meal);
    }
}

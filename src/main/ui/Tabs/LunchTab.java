package ui.tabs;

import ui.CalorieCalculatorGUI;

// the tab that displays all food added to lunch and allow addition and removel of a food from lunch
public class LunchTab extends MealTab {

    // REQUIRES: CalorieCalculatorGUI controller that holds this tab
    // EFFECTS: create a new lunch tab with a controller and meal
    public LunchTab(CalorieCalculatorGUI controller, String meal) {
        super(controller, meal);
    }
}
